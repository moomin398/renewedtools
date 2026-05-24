package com.renewedtools.registry;

import com.renewedtools.RenewedTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import com.renewedtools.item.RenewedToolsGuideItem;

public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(RenewedTools.MODID);

    // ======== ResourceKey を正しい方法で作成 ========
    private static Item.Properties withId(String name) {
        ResourceLocation id = ResourceLocation.fromNamespaceAndPath(RenewedTools.MODID, name);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        return new Item.Properties().setId(key);
    }

    // BlockItem 登録ヘルパー
    private static DeferredItem<Item> blockItem(String name, DeferredHolder<Block, ? extends Block> block) {
        return ITEMS.register(name, () -> new BlockItem(block.get(), withId(name)));
    }

    // 通常アイテム登録ヘルパー
    private static DeferredItem<Item> simpleItem(String name) {
        return ITEMS.register(name, () -> new Item(withId(name)));
    }

    // ======== Block Items ========
    public static final DeferredItem<Item> RUSTIA_ORE_ITEM =
            blockItem("rustia_ore", ModBlocks.RUSTIA_ORE);
    public static final DeferredItem<Item> DEEPSLATE_RUSTIA_ORE_ITEM =
            blockItem("deepslate_rustia_ore", ModBlocks.DEEPSLATE_RUSTIA_ORE);

    public static final DeferredItem<Item> CHROMESTEEL_ORE_ITEM =
            blockItem("chromesteel_ore", ModBlocks.CHROMESTEEL_ORE);
    public static final DeferredItem<Item> DEEPSLATE_CHROMESTEEL_ORE_ITEM =
            blockItem("deepslate_chromesteel_ore", ModBlocks.DEEPSLATE_CHROMESTEEL_ORE);

    public static final DeferredItem<Item> LUMINITE_ORE_ITEM =
            blockItem("luminite_ore", ModBlocks.LUMINITE_ORE);
    public static final DeferredItem<Item> DEEPSLATE_LUMINITE_ORE_ITEM =
            blockItem("deepslate_luminite_ore", ModBlocks.DEEPSLATE_LUMINITE_ORE);

    public static final DeferredItem<Item> ZENITH_ORE_ITEM =
            blockItem("zenith_ore", ModBlocks.ZENITH_ORE);

    // ★ New Ores
    public static final DeferredItem<Item> ENDHITE_ORE_ITEM =
            blockItem("endhite_ore", ModBlocks.ENDHITE_ORE);
    public static final DeferredItem<Item> GARNITE_ORE_ITEM =
            blockItem("garnite_ore", ModBlocks.GARNITE_ORE);

    public static final DeferredItem<Item> COMPACTING_MOLDING_MACHINE_ITEM =
            blockItem("compacting_molding_machine", ModBlocks.COMPACTING_MOLDING_MACHINE);

    //==========guidebook========
    public static final DeferredItem<RenewedToolsGuideItem> RENEWED_TOOLS_GUIDE =
            ITEMS.registerItem("renewed_tools_guide", RenewedToolsGuideItem::new);

    // ======== Raw / Ingot items ========
    public static final DeferredItem<Item> RAW_RUSTIA = simpleItem("raw_rustia");
    public static final DeferredItem<Item> RAW_CHROMESTEEL = simpleItem("raw_chromesteel");
    public static final DeferredItem<Item> RAW_LUMINITE = simpleItem("raw_luminite");
    public static final DeferredItem<Item> RAW_ZENITH = simpleItem("raw_zenith");

    public static final DeferredItem<Item> RUSTIA_INGOT = simpleItem("rustia_ingot");
    public static final DeferredItem<Item> CHROMESTEEL_INGOT = simpleItem("chromesteel_ingot");
    public static final DeferredItem<Item> LUMINITE_INGOT = simpleItem("luminite_ingot");
    public static final DeferredItem<Item> GEM_ZENITH = simpleItem("gem_zenith");

    // ★訂正：garnite は raw ではなく shard
    public static final DeferredItem<Item> GARNITE_SHARD = simpleItem("garnite_shard");
    public static final DeferredItem<Item> GARNITE_CRYSTAL = simpleItem("garnite_crystal");

    // ★訂正：endhite は raw ではなく shard、ingot ではなく crystal
    public static final DeferredItem<Item> ENDHITE_SHARD = simpleItem("endhite_shard");
    public static final DeferredItem<Item> ENDHITE_CRYSTAL = simpleItem("endhite_crystal");

    public static final DeferredItem<Item> ZENITH_CORE = simpleItem("zenith_core");

    // ======== Tools (rustia / chromesteel / luminite / endhite / garnite) ========

    // --- Rustia ---
    public static final DeferredItem<Item> RUSTIA_SWORD =
            ITEMS.register("rustia_sword", () ->
                    new Item(withId("rustia_sword").sword(ModToolMaterials.RUSTIA, 3.0f, -2.4f))
            );
    public static final DeferredItem<Item> RUSTIA_PICKAXE =
            ITEMS.register("rustia_pickaxe", () ->
                    new Item(withId("rustia_pickaxe").pickaxe(ModToolMaterials.RUSTIA, 1.0f, -2.8f))
            );
    public static final DeferredItem<Item> RUSTIA_AXE =
            ITEMS.register("rustia_axe", () ->
                    new Item(withId("rustia_axe").axe(ModToolMaterials.RUSTIA, 5.0f, -3.0f))
            );
    public static final DeferredItem<Item> RUSTIA_SHOVEL =
            ITEMS.register("rustia_shovel", () ->
                    new Item(withId("rustia_shovel").shovel(ModToolMaterials.RUSTIA, 1.5f, -3.0f))
            );
    public static final DeferredItem<Item> RUSTIA_HOE =
            ITEMS.register("rustia_hoe", () ->
                    new Item(withId("rustia_hoe").hoe(ModToolMaterials.RUSTIA, -2.0f, -1.0f))
            );

    // --- Chromesteel ---
    public static final DeferredItem<Item> CHROMESTEEL_SWORD =
            ITEMS.register("chromesteel_sword", () ->
                    new Item(withId("chromesteel_sword").sword(ModToolMaterials.CHROMESTEEL, 3.0f, -2.4f))
            );
    public static final DeferredItem<Item> CHROMESTEEL_PICKAXE =
            ITEMS.register("chromesteel_pickaxe", () ->
                    new Item(withId("chromesteel_pickaxe").pickaxe(ModToolMaterials.CHROMESTEEL, 1.0f, -2.8f))
            );
    public static final DeferredItem<Item> CHROMESTEEL_AXE =
            ITEMS.register("chromesteel_axe", () ->
                    new Item(withId("chromesteel_axe").axe(ModToolMaterials.CHROMESTEEL, 5.0f, -3.0f))
            );
    public static final DeferredItem<Item> CHROMESTEEL_SHOVEL =
            ITEMS.register("chromesteel_shovel", () ->
                    new Item(withId("chromesteel_shovel").shovel(ModToolMaterials.CHROMESTEEL, 1.5f, -3.0f))
            );
    public static final DeferredItem<Item> CHROMESTEEL_HOE =
            ITEMS.register("chromesteel_hoe", () ->
                    new Item(withId("chromesteel_hoe").hoe(ModToolMaterials.CHROMESTEEL, -2.0f, -1.0f))
            );

    // --- Luminite ---
    public static final DeferredItem<Item> LUMINITE_SWORD =
            ITEMS.register("luminite_sword", () ->
                    new Item(withId("luminite_sword").sword(ModToolMaterials.LUMINITE, 3.0f, -2.4f))
            );
    public static final DeferredItem<Item> LUMINITE_PICKAXE =
            ITEMS.register("luminite_pickaxe", () ->
                    new Item(withId("luminite_pickaxe").pickaxe(ModToolMaterials.LUMINITE, 1.0f, -2.8f))
            );
    public static final DeferredItem<Item> LUMINITE_AXE =
            ITEMS.register("luminite_axe", () ->
                    new Item(withId("luminite_axe").axe(ModToolMaterials.LUMINITE, 5.0f, -3.0f))
            );
    public static final DeferredItem<Item> LUMINITE_SHOVEL =
            ITEMS.register("luminite_shovel", () ->
                    new Item(withId("luminite_shovel").shovel(ModToolMaterials.LUMINITE, 1.5f, -3.0f))
            );
    public static final DeferredItem<Item> LUMINITE_HOE =
            ITEMS.register("luminite_hoe", () ->
                    new Item(withId("luminite_hoe").hoe(ModToolMaterials.LUMINITE, -2.0f, -1.0f))
            );

    // --- Endhite ---
    public static final DeferredItem<Item> ENDHITE_SWORD =
            ITEMS.register("endhite_sword", () ->
                    new Item(withId("endhite_sword").sword(ModToolMaterials.ENDHITE, 3.0f, -2.4f))
            );
    public static final DeferredItem<Item> ENDHITE_PICKAXE =
            ITEMS.register("endhite_pickaxe", () ->
                    new Item(withId("endhite_pickaxe").pickaxe(ModToolMaterials.ENDHITE, 1.0f, -2.8f))
            );
    public static final DeferredItem<Item> ENDHITE_AXE =
            ITEMS.register("endhite_axe", () ->
                    new Item(withId("endhite_axe").axe(ModToolMaterials.ENDHITE, 5.0f, -3.0f))
            );
    public static final DeferredItem<Item> ENDHITE_SHOVEL =
            ITEMS.register("endhite_shovel", () ->
                    new Item(withId("endhite_shovel").shovel(ModToolMaterials.ENDHITE, 1.5f, -3.0f))
            );
    public static final DeferredItem<Item> ENDHITE_HOE =
            ITEMS.register("endhite_hoe", () ->
                    new Item(withId("endhite_hoe").hoe(ModToolMaterials.ENDHITE, -2.0f, -1.0f))
            );

    // --- Garnite ---
    public static final DeferredItem<Item> GARNITE_SWORD =
            ITEMS.register("garnite_sword", () ->
                    new Item(withId("garnite_sword").sword(ModToolMaterials.GARNITE, 3.0f, -2.4f))
            );
    public static final DeferredItem<Item> GARNITE_PICKAXE =
            ITEMS.register("garnite_pickaxe", () ->
                    new Item(withId("garnite_pickaxe").pickaxe(ModToolMaterials.GARNITE, 1.0f, -2.8f))
            );
    public static final DeferredItem<Item> GARNITE_AXE =
            ITEMS.register("garnite_axe", () ->
                    new Item(withId("garnite_axe").axe(ModToolMaterials.GARNITE, 5.0f, -3.0f))
            );
    public static final DeferredItem<Item> GARNITE_SHOVEL =
            ITEMS.register("garnite_shovel", () ->
                    new Item(withId("garnite_shovel").shovel(ModToolMaterials.GARNITE, 1.5f, -3.0f))
            );
    public static final DeferredItem<Item> GARNITE_HOE =
            ITEMS.register("garnite_hoe", () ->
                    new Item(withId("garnite_hoe").hoe(ModToolMaterials.GARNITE, -2.0f, -1.0f))
            );

    // ======== Armor (rustia / chromesteel / luminite / endhite / garnite) ========

    // --- Rustia ---
    public static final DeferredItem<Item> RUSTIA_HELMET =
            ITEMS.register("rustia_helmet", () ->
                    new Item(withId("rustia_helmet").humanoidArmor(ModArmorMaterials.RUSTIA, ArmorType.HELMET))
            );
    public static final DeferredItem<Item> RUSTIA_CHESTPLATE =
            ITEMS.register("rustia_chestplate", () ->
                    new Item(withId("rustia_chestplate").humanoidArmor(ModArmorMaterials.RUSTIA, ArmorType.CHESTPLATE))
            );
    public static final DeferredItem<Item> RUSTIA_LEGGINGS =
            ITEMS.register("rustia_leggings", () ->
                    new Item(withId("rustia_leggings").humanoidArmor(ModArmorMaterials.RUSTIA, ArmorType.LEGGINGS))
            );
    public static final DeferredItem<Item> RUSTIA_BOOTS =
            ITEMS.register("rustia_boots", () ->
                    new Item(withId("rustia_boots").humanoidArmor(ModArmorMaterials.RUSTIA, ArmorType.BOOTS))
            );

    // --- Chromesteel ---
    public static final DeferredItem<Item> CHROMESTEEL_HELMET =
            ITEMS.register("chromesteel_helmet", () ->
                    new Item(withId("chromesteel_helmet").humanoidArmor(ModArmorMaterials.CHROMESTEEL, ArmorType.HELMET))
            );
    public static final DeferredItem<Item> CHROMESTEEL_CHESTPLATE =
            ITEMS.register("chromesteel_chestplate", () ->
                    new Item(withId("chromesteel_chestplate").humanoidArmor(ModArmorMaterials.CHROMESTEEL, ArmorType.CHESTPLATE))
            );
    public static final DeferredItem<Item> CHROMESTEEL_LEGGINGS =
            ITEMS.register("chromesteel_leggings", () ->
                    new Item(withId("chromesteel_leggings").humanoidArmor(ModArmorMaterials.CHROMESTEEL, ArmorType.LEGGINGS))
            );
    public static final DeferredItem<Item> CHROMESTEEL_BOOTS =
            ITEMS.register("chromesteel_boots", () ->
                    new Item(withId("chromesteel_boots").humanoidArmor(ModArmorMaterials.CHROMESTEEL, ArmorType.BOOTS))
            );

    // --- Luminite ---
    public static final DeferredItem<Item> LUMINITE_HELMET =
            ITEMS.register("luminite_helmet", () ->
                    new Item(withId("luminite_helmet").humanoidArmor(ModArmorMaterials.LUMINITE, ArmorType.HELMET))
            );
    public static final DeferredItem<Item> LUMINITE_CHESTPLATE =
            ITEMS.register("luminite_chestplate", () ->
                    new Item(withId("luminite_chestplate").humanoidArmor(ModArmorMaterials.LUMINITE, ArmorType.CHESTPLATE))
            );
    public static final DeferredItem<Item> LUMINITE_LEGGINGS =
            ITEMS.register("luminite_leggings", () ->
                    new Item(withId("luminite_leggings").humanoidArmor(ModArmorMaterials.LUMINITE, ArmorType.LEGGINGS))
            );
    public static final DeferredItem<Item> LUMINITE_BOOTS =
            ITEMS.register("luminite_boots", () ->
                    new Item(withId("luminite_boots").humanoidArmor(ModArmorMaterials.LUMINITE, ArmorType.BOOTS))
            );

    // --- Endhite ---
    public static final DeferredItem<Item> ENDHITE_HELMET =
            ITEMS.register("endhite_helmet", () ->
                    new Item(withId("endhite_helmet").humanoidArmor(ModArmorMaterials.ENDHITE, ArmorType.HELMET))
            );
    public static final DeferredItem<Item> ENDHITE_CHESTPLATE =
            ITEMS.register("endhite_chestplate", () ->
                    new Item(withId("endhite_chestplate").humanoidArmor(ModArmorMaterials.ENDHITE, ArmorType.CHESTPLATE))
            );
    public static final DeferredItem<Item> ENDHITE_LEGGINGS =
            ITEMS.register("endhite_leggings", () ->
                    new Item(withId("endhite_leggings").humanoidArmor(ModArmorMaterials.ENDHITE, ArmorType.LEGGINGS))
            );
    public static final DeferredItem<Item> ENDHITE_BOOTS =
            ITEMS.register("endhite_boots", () ->
                    new Item(withId("endhite_boots").humanoidArmor(ModArmorMaterials.ENDHITE, ArmorType.BOOTS))
            );

    // --- Garnite ---
    public static final DeferredItem<Item> GARNITE_HELMET =
            ITEMS.register("garnite_helmet", () ->
                    new Item(withId("garnite_helmet").humanoidArmor(ModArmorMaterials.GARNITE, ArmorType.HELMET))
            );
    public static final DeferredItem<Item> GARNITE_CHESTPLATE =
            ITEMS.register("garnite_chestplate", () ->
                    new Item(withId("garnite_chestplate").humanoidArmor(ModArmorMaterials.GARNITE, ArmorType.CHESTPLATE))
            );
    public static final DeferredItem<Item> GARNITE_LEGGINGS =
            ITEMS.register("garnite_leggings", () ->
                    new Item(withId("garnite_leggings").humanoidArmor(ModArmorMaterials.GARNITE, ArmorType.LEGGINGS))
            );
    public static final DeferredItem<Item> GARNITE_BOOTS =
            ITEMS.register("garnite_boots", () ->
                    new Item(withId("garnite_boots").humanoidArmor(ModArmorMaterials.GARNITE, ArmorType.BOOTS))
            );

    // ======== 登録メソッド ========
    public static void register(IEventBus bus) {
        ITEMS.register(bus);
    }
}
