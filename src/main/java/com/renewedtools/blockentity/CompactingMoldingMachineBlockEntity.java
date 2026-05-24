package com.renewedtools.blockentity;

import com.renewedtools.menu.CompactingMoldingMachineMenu;
import com.renewedtools.registry.ModBlockEntities;
import com.renewedtools.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;
import java.util.Optional;
import java.util.function.Supplier;

public class CompactingMoldingMachineBlockEntity extends RandomizableContainerBlockEntity {

    /** 0-8: 3x3 / 9: fuel / 10: result */
    public static final int CONTAINER_SIZE = 11;
    public static final int SLOT_FUEL = 9;
    public static final int SLOT_RESULT = 10;

    /** 燃料消費倍率：かまどの16倍消費（= 燃焼時間を 1/16 にする） */
    private static final int BURN_DRAIN_MULTIPLIER = 16;

    /** 矢印進捗用（バニラ寄せ：200） */
    private static final int COOK_TIME_TOTAL_DEFAULT = 200;

    private NonNullList<ItemStack> items = NonNullList.withSize(CONTAINER_SIZE, ItemStack.EMPTY);

    private int burnTime;       // 残り燃焼
    private int burnTimeTotal;  // 今回の燃料の最大燃焼
    private int cookTime;       // 進捗
    private int cookTimeTotal = COOK_TIME_TOTAL_DEFAULT;

    /** Menu / Screen 同期用（0..3） */
    private final ContainerData data = new ContainerData() {
        @Override public int get(int index) {
            return switch (index) {
                case 0 -> burnTime;
                case 1 -> burnTimeTotal;
                case 2 -> cookTime;
                case 3 -> cookTimeTotal;
                default -> 0;
            };
        }
        @Override public void set(int index, int value) {
            switch (index) {
                case 0 -> burnTime = value;
                case 1 -> burnTimeTotal = value;
                case 2 -> cookTime = value;
                case 3 -> cookTimeTotal = value;
            }
        }
        @Override public int getCount() { return 4; }
    };

    // ========= 新レシピ（十字） =========
    private record CrossRecipe(
            Supplier<Item> cross,   // 上下左右（4個）
            Supplier<Item> center,  // 中心（1個）
            Supplier<Item> result,
            boolean invert          // true の場合：中心と上下左右を逆転
    ) {}

    private static final List<CrossRecipe> RECIPES = List.of(
            // rustiax4 + copperx1 = rustiaingot（中心=copper、上下左右=raw_rustia）
            new CrossRecipe(
                    () -> ModItems.RAW_RUSTIA.get(),
                    () -> Items.RAW_COPPER,
                    () -> ModItems.RUSTIA_INGOT.get(),
                    false
            ),

            // chromesteelx4 + ironx1 = chromesteelingot
            new CrossRecipe(
                    () -> ModItems.RAW_CHROMESTEEL.get(),
                    () -> Items.RAW_IRON,
                    () -> ModItems.CHROMESTEEL_INGOT.get(),
                    false
            ),

            // luminitex4 + goldx1 = luminiteingot
            new CrossRecipe(
                    () -> ModItems.RAW_LUMINITE.get(),
                    () -> Items.RAW_GOLD,
                    () -> ModItems.LUMINITE_INGOT.get(),
                    false
            ),

            // diamondx4 + zenithx1 = gem_zenith（zenithのみ逆転）
            // 通常は「上下左右=diamond、中心=zenith」だが、invert=true で反転させて
            // 「上下左右=zenith、中心=diamond」にする
            new CrossRecipe(
                    () -> Items.DIAMOND,
                    () -> ModItems.RAW_ZENITH.get(),
                    () -> ModItems.GEM_ZENITH.get(),
                    false
            )
    );

    public CompactingMoldingMachineBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.COMPACTING_MOLDING_MACHINE.get(), pos, state);
    }

    // ========= Tick =========
    public static void serverTick(Level level, BlockPos pos, BlockState state, CompactingMoldingMachineBlockEntity be) {
        if (level.isClientSide()) return;

        boolean changed = false;

        // 燃焼中なら 1tickに1 減らす
        if (be.isLit()) {
            be.burnTime--;
            changed = true;
        }

        boolean canCraft = be.hasRecipeAndRoom();

        // 作れるのに燃料が無いなら燃料を消費して燃焼開始
        if (canCraft && !be.isLit()) {
            changed |= be.tryConsumeFuel(level);
        }

        // 燃焼中かつ作れるなら進捗
        if (be.isLit() && canCraft) {
            be.cookTime++;
            changed = true;

            if (be.cookTime >= be.cookTimeTotal) {
                be.cookTime = 0;
                changed |= be.craftOnce();
            }
        } else {
            // 作れないなら進捗リセット
            if (!canCraft && be.cookTime != 0) {
                be.cookTime = 0;
                changed = true;
            }
        }

        if (changed) {
            be.setChanged();
        }
    }

    private boolean isLit() {
        return this.burnTime > 0;
    }

    /**
     * 燃料スロットから1個だけ消費して燃焼開始
     * 「16倍消費」は、燃焼時間を 1/16 にして表現（減らすのは1/tick）
     */
    private boolean tryConsumeFuel(Level level) {
        ItemStack fuel = this.items.get(SLOT_FUEL);
        if (fuel.isEmpty()) return false;

        int dur = level.fuelValues().burnDuration(fuel);
        if (dur <= 0) return false;

        int scaled = Math.max(1, dur / BURN_DRAIN_MULTIPLIER);

        this.burnTimeTotal = scaled;
        this.burnTime = scaled;

        fuel.shrink(1);
        if (fuel.isEmpty()) this.items.set(SLOT_FUEL, ItemStack.EMPTY);
        return true;
    }

    // ========= レシピ判定（十字） =========

    private Optional<CrossRecipe> findRecipe() {
        // 角は空
        if (!items.get(0).isEmpty()) return Optional.empty();
        if (!items.get(2).isEmpty()) return Optional.empty();
        if (!items.get(6).isEmpty()) return Optional.empty();
        if (!items.get(8).isEmpty()) return Optional.empty();

        ItemStack centerStack = items.get(4);
        if (centerStack.isEmpty()) return Optional.empty();

        for (CrossRecipe r : RECIPES) {
            Item expectedCenter = r.invert ? r.cross.get() : r.center.get();
            Item expectedCross  = r.invert ? r.center.get() : r.cross.get();

            if (!centerStack.is(expectedCenter)) continue;

            if (!items.get(1).is(expectedCross)) continue;
            if (!items.get(3).is(expectedCross)) continue;
            if (!items.get(5).is(expectedCross)) continue;
            if (!items.get(7).is(expectedCross)) continue;

            return Optional.of(r);
        }
        return Optional.empty();
    }

    private boolean isZenithCoreRecipe() {
        return items.get(0).is(ModItems.GARNITE_CRYSTAL.get())
                && items.get(1).is(ModItems.ENDHITE_CRYSTAL.get())
                && items.get(2).is(ModItems.GARNITE_CRYSTAL.get())

                && items.get(3).is(ModItems.ENDHITE_CRYSTAL.get())
                && items.get(4).is(ModItems.GEM_ZENITH.get())
                && items.get(5).is(ModItems.ENDHITE_CRYSTAL.get())

                && items.get(6).is(ModItems.GARNITE_CRYSTAL.get())
                && items.get(7).is(ModItems.ENDHITE_CRYSTAL.get())
                && items.get(8).is(ModItems.GARNITE_CRYSTAL.get());
    }

    private static final int OUTPUT_COUNT = 2;

    private ItemStack getRecipeResult() {
        // ゼニスコア専用レシピ
        if (isZenithCoreRecipe()) {
            return new ItemStack(ModItems.ZENITH_CORE.get(), 1);
        }

        // 既存の十字レシピ
        return findRecipe()
                .map(r -> new ItemStack(r.result.get(), OUTPUT_COUNT))
                .orElse(ItemStack.EMPTY);
    }

    private boolean hasRecipeAndRoom() {
        ItemStack result = getRecipeResult();
        if (result.isEmpty()) return false;

        ItemStack out = items.get(SLOT_RESULT);

        if (out.isEmpty()) return true;
        if (!ItemStack.isSameItemSameComponents(out, result)) return false;

        int max = Math.min(out.getMaxStackSize(), this.getMaxStackSize());
        return out.getCount() + result.getCount() <= max;
    }

    private boolean craftOnce() {
        ItemStack result = getRecipeResult();
        if (result.isEmpty()) return false;
        if (!hasRecipeAndRoom()) return false;

        // ゼニスコア専用レシピの場合：3x3全スロットを1個ずつ消費
        if (isZenithCoreRecipe()) {
            for (int slot = 0; slot <= 8; slot++) {
                items.get(slot).shrink(1);
                cleanupEmpty(slot);
            }
        } else {
            // 既存の十字レシピ：中心1、上下左右1ずつ消費
            items.get(4).shrink(1);
            items.get(1).shrink(1);
            items.get(3).shrink(1);
            items.get(5).shrink(1);
            items.get(7).shrink(1);

            cleanupEmpty(1);
            cleanupEmpty(3);
            cleanupEmpty(4);
            cleanupEmpty(5);
            cleanupEmpty(7);
        }

        // 出力
        ItemStack out = items.get(SLOT_RESULT);
        if (out.isEmpty()) {
            items.set(SLOT_RESULT, result.copy());
        } else {
            out.grow(result.getCount());
        }

        return true;
    }

    private void cleanupEmpty(int slot) {
        if (items.get(slot).isEmpty()) items.set(slot, ItemStack.EMPTY);
    }

    // ========= Container / Menu =========

    @Override
    protected Component getDefaultName() {
        return Component.translatable("container.renewed_tools.compacting_molding_machine");
    }

    @Override
    protected AbstractContainerMenu createMenu(int id, Inventory playerInv) {
        return new CompactingMoldingMachineMenu(
                id,
                playerInv,
                this,
                this.data,
                ContainerLevelAccess.create(this.level, this.worldPosition)
        );
    }

    @Override
    public int getContainerSize() {
        return CONTAINER_SIZE;
    }

    @Override
    protected NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    protected void setItems(NonNullList<ItemStack> items) {
        this.items = items;
    }

    @Override
    public boolean canPlaceItem(int slot, ItemStack stack) {
        if (slot == SLOT_RESULT) return false;
        if (slot == SLOT_FUEL) {
            if (this.level == null) return true;
            return this.level.fuelValues().burnDuration(stack) > 0;
        }
        return true;
    }

    @Override
    public void clearContent() {
        this.items.clear();
    }

    public ContainerData getData() {
        return data;
    }

    public static final int SIZE = CONTAINER_SIZE;
}
