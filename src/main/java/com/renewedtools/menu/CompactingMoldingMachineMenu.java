package com.renewedtools.menu;

import com.renewedtools.blockentity.CompactingMoldingMachineBlockEntity;
import com.renewedtools.registry.ModBlocks;
import com.renewedtools.registry.ModMenuTypes;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.SimpleContainerData;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class CompactingMoldingMachineMenu extends AbstractContainerMenu {

    /** 0-8: 3x3 / 9: fuel / 10: result */
    public static final int SLOT_GRID_START = 0; // 0-8
    public static final int SLOT_GRID_END   = 8;
    public static final int SLOT_FUEL       = 9;
    public static final int SLOT_RESULT     = 10;

    private final Container container;
    private final ContainerData data;
    private final ContainerLevelAccess access;

    /**
     * クライアント側用（OpenScreenPacket には buf が無いので、絶対に buf 前提にしない）
     * → data はサーバから同期されて set される
     */
    public CompactingMoldingMachineMenu(int id, Inventory playerInv) {
        this(
                id,
                playerInv,
                new SimpleContainer(CompactingMoldingMachineBlockEntity.CONTAINER_SIZE),
                new SimpleContainerData(4),
                ContainerLevelAccess.NULL
        );
    }

    /**
     * サーバ側（BlockEntity#createMenu など）用
     */
    public CompactingMoldingMachineMenu(int id,
                                        Inventory playerInv,
                                        Container container,
                                        ContainerData data,
                                        ContainerLevelAccess access) {
        super(ModMenuTypes.COMPACTING_MOLDING_MACHINE.get(), id);

        checkContainerSize(container, CompactingMoldingMachineBlockEntity.CONTAINER_SIZE);
        checkContainerDataCount(data, 4);

        this.container = container;
        this.data = data;
        this.access = access;

        // ===== マシンスロット =====
        int baseX = 30 - 18;
        int baseY = 17;

        // 3x3
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 3; ++col) {
                int index = col + row * 3;
                this.addSlot(new Slot(container, index, baseX + col * 18, baseY + row * 18));
            }
        }

        // Fuel
        this.addSlot(new Slot(container, SLOT_FUEL, 82, 15) {
            @Override
            public boolean mayPlace(ItemStack stack) {
                return playerInv.player.level().fuelValues().burnDuration(stack) > 0;
            }
        });

        // Result
        this.addSlot(new Slot(container, SLOT_RESULT, 124, 35) {
            @Override public boolean mayPlace(ItemStack stack) { return false; }
        });

        // ===== プレイヤーインベントリ =====
        for (int row = 0; row < 3; ++row) {
            for (int col = 0; col < 9; ++col) {
                this.addSlot(new Slot(playerInv, col + row * 9 + 9, 8 + col * 18, 84 + row * 18));
            }
        }
        for (int slot = 0; slot < 9; ++slot) {
            this.addSlot(new Slot(playerInv, slot, 8 + slot * 18, 142));
        }

        // ★ これがないと進捗データがクライアントへ同期されない
        this.addDataSlots(data);

        // 開閉通知（BEでもSimpleContainerでもOK）
        container.startOpen(playerInv.player);
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        this.container.stopOpen(player);
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.COMPACTING_MOLDING_MACHINE.get());
    }

    /**
     * data:
     * 0: burnTime(残り)
     * 1: burnTimeTotal(最大)
     * 2: cookTime(進捗)
     * 3: cookTimeTotal(最大)
     */
    public int getProgressScaled(int pixels) {
        int prog = data.get(2);
        int max  = data.get(3);
        if (max <= 0 || prog <= 0) return 0;
        return prog * pixels / max;
    }

    public int getBurnLeftScaled(int pixels) {
        int burn = data.get(0);
        int max  = data.get(1);
        if (max <= 0 || burn <= 0) return 0;
        return burn * pixels / max;
    }


    public boolean isLit() {
        return data.get(0) > 0;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem()) return ItemStack.EMPTY;

        ItemStack stack = slot.getItem();
        ItemStack ret = stack.copy();

        int machineSlots = CompactingMoldingMachineBlockEntity.CONTAINER_SIZE; // 11
        int invStart = machineSlots;          // 11
        int invEnd = invStart + 36;           // 47 (exclusive)

        if (index == SLOT_RESULT) {
            // 結果 -> プレイヤー
            if (!this.moveItemStackTo(stack, invStart, invEnd, true)) return ItemStack.EMPTY;
            slot.onQuickCraft(stack, ret);

        } else if (index >= invStart) {
            // プレイヤー -> マシン
            boolean isFuel = player.level().fuelValues().burnDuration(stack) > 0;

            if (isFuel) {
                if (!this.moveItemStackTo(stack, SLOT_FUEL, SLOT_FUEL + 1, false)) return ItemStack.EMPTY;
            } else {
                if (!this.moveItemStackTo(stack, SLOT_GRID_START, SLOT_GRID_END + 1, false)) return ItemStack.EMPTY;
            }

        } else {
            // マシン -> プレイヤー
            if (!this.moveItemStackTo(stack, invStart, invEnd, false)) return ItemStack.EMPTY;
        }

        if (stack.isEmpty()) slot.set(ItemStack.EMPTY);
        else slot.setChanged();

        if (stack.getCount() == ret.getCount()) return ItemStack.EMPTY;
        slot.onTake(player, stack);

        return ret;
    }
}
