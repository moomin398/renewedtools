package com.renewedtools.registry;

import com.renewedtools.RenewedTools;
import com.renewedtools.block.CompactingMoldingMachineBlock;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModBlocks {

    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(RenewedTools.MODID);

    // =========================
    // STONES
    // =========================
    public static final DeferredBlock<Block> ASPHALT_PLAIN =
            simple("asphalt_plain", metalLike(1.5f, 2.0f));

    // =========================
    // ORES (Overworld)
    // =========================
    public static final DeferredBlock<DropExperienceBlock> RUSTIA_ORE =
            ore("rustia_ore", stoneLike(3.0f, 3.0f), 0, 2);

    public static final DeferredBlock<DropExperienceBlock> CHROMESTEEL_ORE =
            ore("chromesteel_ore", stoneLike(3.0f, 3.0f), 1, 3);

    public static final DeferredBlock<DropExperienceBlock> LUMINITE_ORE =
            ore("luminite_ore", stoneLike(3.0f, 3.0f), 2, 5);

    public static final DeferredBlock<DropExperienceBlock> ZENITH_ORE =
            ore("zenith_ore", deepslateLike(4.5f, 4.5f), 3, 6);

    public static final DeferredBlock<DropExperienceBlock> DORMIRE_ORE =
            ore("dormire_ore", stoneLike(5.0f, 5.0f), 4, 7);

    // =========================
    // ORES (Deepslate)
    // =========================
    public static final DeferredBlock<DropExperienceBlock> DEEPSLATE_RUSTIA_ORE =
            ore("deepslate_rustia_ore", deepslateLike(4.5f, 3.0f), 0, 2);

    public static final DeferredBlock<DropExperienceBlock> DEEPSLATE_CHROMESTEEL_ORE =
            ore("deepslate_chromesteel_ore", deepslateLike(4.5f, 3.0f), 1, 3);

    public static final DeferredBlock<DropExperienceBlock> DEEPSLATE_LUMINITE_ORE =
            ore("deepslate_luminite_ore", deepslateLike(4.5f, 3.0f), 2, 5);

    public static final DeferredBlock<DropExperienceBlock> DEEPSLATE_DORMIRE_ORE =
            ore("deepslate_dormire_ore", deepslateLike(6.5f, 5.0f), 4, 7);

    // =========================
    // ORES (Nether / End)
    // =========================
    public static final DeferredBlock<DropExperienceBlock> ABYSSIUM_ORE =
            ore("abyssium_ore", netherrackLike(4.0f, 4.0f), 3, 7);

    public static final DeferredBlock<DropExperienceBlock> ENDFORGED_ORE =
            ore("endforged_ore", endstoneLike(5.0f, 6.0f), 4, 8);

    // =========================
    // NEW ORES (End) : names fixed
    // =========================
    // ★ブロックIDは必ずこの2つ：
    //   renewed_tools:garnite_ore
    //   renewed_tools:endhite_ore
    public static final DeferredBlock<DropExperienceBlock> GARNITE_ORE =
            ore("garnite_ore", endstoneLike(5.0f, 6.0f), 3, 8);

    public static final DeferredBlock<DropExperienceBlock> ENDHITE_ORE =
            ore("endhite_ore", endstoneLike(5.5f, 6.5f), 4, 9);

    // =========================
    // RAW STORAGE BLOCKS
    // =========================
    public static final DeferredBlock<Block> RAW_RUSTIA_BLOCK =
            simple("raw_rustia_block", metalLike(5.0f, 6.0f));
    public static final DeferredBlock<Block> RAW_CHROMESTEEL_BLOCK =
            simple("raw_chromesteel_block", metalLike(5.5f, 6.5f));
    public static final DeferredBlock<Block> RAW_LUMINITE_BLOCK =
            simple("raw_luminite_block", metalLike(6.0f, 7.0f));
    public static final DeferredBlock<Block> RAW_ZENITH_BLOCK =
            simple("raw_zenith_block", metalLike(6.5f, 7.5f));
    public static final DeferredBlock<Block> RAW_DORMIRE_BLOCK =
            simple("raw_dormire_block", metalLike(7.0f, 8.0f));

    // =========================
    // INGOT / MATERIAL BLOCKS
    // =========================
    public static final DeferredBlock<Block> RUSTIA_BLOCK =
            simple("rustia_block", metalLike(5.0f, 6.0f));
    public static final DeferredBlock<Block> CHROMESTEEL_BLOCK =
            simple("chromesteel_block", metalLike(5.5f, 6.5f));
    public static final DeferredBlock<Block> LUMINITE_BLOCK =
            simple("luminite_block", metalLike(6.0f, 7.0f));
    public static final DeferredBlock<Block> ZENITH_BLOCK =
            simple("zenith_block", metalLike(6.5f, 7.5f));
    public static final DeferredBlock<Block> DORMIRE_BLOCK =
            simple("dormire_block", metalLike(7.0f, 8.0f));
    public static final DeferredBlock<Block> ABYSSIUM_BLOCK =
            simple("abyssium_block", metalLike(7.5f, 9.0f));
    public static final DeferredBlock<Block> ENDFORGED_BLOCK =
            simple("endforged_block", metalLike(8.0f, 10.0f));

    // =========================
    // MACHINE
    // =========================
    public static final DeferredBlock<CompactingMoldingMachineBlock> COMPACTING_MOLDING_MACHINE =
            BLOCKS.registerBlock(
                    "compacting_molding_machine",
                    CompactingMoldingMachineBlock::new,
                    machineLike()
            );

    // =========================
    // REGISTER
    // =========================
    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }

    // =========================
    // HELPERS (register)
    // =========================
    private static DeferredBlock<DropExperienceBlock> ore(String name, BlockBehaviour.Properties props, int xpMin, int xpMax) {
        return BLOCKS.registerBlock(
                name,
                p -> new DropExperienceBlock(UniformInt.of(xpMin, xpMax), p),
                props
        );
    }

    private static DeferredBlock<Block> simple(String name, BlockBehaviour.Properties props) {
        return BLOCKS.registerBlock(name, Block::new, props);
    }

    // =========================
    // HELPERS (properties)
    // =========================
    private static BlockBehaviour.Properties stoneLike(float strength, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.STONE)
                .strength(strength, resistance)
                .requiresCorrectToolForDrops()
                .sound(SoundType.STONE);
    }

    private static BlockBehaviour.Properties deepslateLike(float strength, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.DEEPSLATE)
                .strength(strength, resistance)
                .requiresCorrectToolForDrops()
                .sound(SoundType.DEEPSLATE);
    }

    private static BlockBehaviour.Properties netherrackLike(float strength, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.NETHER)
                .strength(strength, resistance)
                .requiresCorrectToolForDrops()
                .sound(SoundType.NETHERRACK);
    }

    private static BlockBehaviour.Properties endstoneLike(float strength, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.SAND)
                .strength(strength, resistance)
                .requiresCorrectToolForDrops()
                .sound(SoundType.STONE);
    }

    private static BlockBehaviour.Properties metalLike(float strength, float resistance) {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(strength, resistance)
                .requiresCorrectToolForDrops()
                .sound(SoundType.METAL);
    }

    private static BlockBehaviour.Properties machineLike() {
        return BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .strength(4.0f, 6.0f)
                .requiresCorrectToolForDrops()
                .sound(SoundType.METAL);
    }
}
