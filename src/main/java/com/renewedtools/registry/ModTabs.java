package com.renewedtools.registry;

import com.renewedtools.RenewedTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModTabs {

    // CreativeTab の DeferredRegister
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, RenewedTools.MODID);

    // メインのクリエイティブタブ
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> RENEWEDTOOLS_TAB =
            TABS.register("renewedtools_tab", () ->
                    CreativeModeTab.builder()
                            .title(Component.translatable("creative_tab.renewed_tools.main"))
                            .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                            // アイコン：新要素も増えたので endhite_crystal を優先（無ければ rustia_ingot）
                            .icon(() -> {
                                try {
                                    return new ItemStack(ModItems.ENDHITE_CRYSTAL.get());
                                } catch (Throwable ignored) {
                                    return new ItemStack(ModItems.RUSTIA_INGOT.get());
                                }
                            })
                            .displayItems((params, output) -> {

                                output.accept(ModItems.RENEWED_TOOLS_GUIDE.get());

                                // =====================================================
                                // Block Items
                                // =====================================================
                                output.accept(ModItems.RUSTIA_ORE_ITEM.get());
                                output.accept(ModItems.DEEPSLATE_RUSTIA_ORE_ITEM.get());

                                output.accept(ModItems.CHROMESTEEL_ORE_ITEM.get());
                                output.accept(ModItems.DEEPSLATE_CHROMESTEEL_ORE_ITEM.get());

                                output.accept(ModItems.LUMINITE_ORE_ITEM.get());
                                output.accept(ModItems.DEEPSLATE_LUMINITE_ORE_ITEM.get());

                                output.accept(ModItems.ZENITH_ORE_ITEM.get());

                                // ★追加：End系 ore
                                output.accept(ModItems.GARNITE_ORE_ITEM.get());
                                output.accept(ModItems.ENDHITE_ORE_ITEM.get());

                                output.accept(ModItems.COMPACTING_MOLDING_MACHINE_ITEM.get());

                                // =====================================================
                                // Materials / Drops (raw, ingot, gem, shard, crystal)
                                // =====================================================
                                output.accept(ModItems.RAW_RUSTIA.get());
                                output.accept(ModItems.RAW_CHROMESTEEL.get());
                                output.accept(ModItems.RAW_LUMINITE.get());
                                output.accept(ModItems.RAW_ZENITH.get());

                                output.accept(ModItems.RUSTIA_INGOT.get());
                                output.accept(ModItems.CHROMESTEEL_INGOT.get());
                                output.accept(ModItems.LUMINITE_INGOT.get());
                                output.accept(ModItems.GEM_ZENITH.get());

                                // ★追加：garnite shard / endhite shard & crystal
                                output.accept(ModItems.GARNITE_SHARD.get());
                                output.accept(ModItems.GARNITE_CRYSTAL);
                                output.accept(ModItems.ENDHITE_SHARD.get());
                                output.accept(ModItems.ENDHITE_CRYSTAL.get());

                                output.accept(ModItems.ZENITH_CORE);

                                // =====================================================
                                // Tools
                                // =====================================================
                                // --- Rustia ---
                                output.accept(ModItems.RUSTIA_SWORD.get());
                                output.accept(ModItems.RUSTIA_PICKAXE.get());
                                output.accept(ModItems.RUSTIA_AXE.get());
                                output.accept(ModItems.RUSTIA_SHOVEL.get());
                                output.accept(ModItems.RUSTIA_HOE.get());

                                // --- Chromesteel ---
                                output.accept(ModItems.CHROMESTEEL_SWORD.get());
                                output.accept(ModItems.CHROMESTEEL_PICKAXE.get());
                                output.accept(ModItems.CHROMESTEEL_AXE.get());
                                output.accept(ModItems.CHROMESTEEL_SHOVEL.get());
                                output.accept(ModItems.CHROMESTEEL_HOE.get());

                                // --- Luminite ---
                                output.accept(ModItems.LUMINITE_SWORD.get());
                                output.accept(ModItems.LUMINITE_PICKAXE.get());
                                output.accept(ModItems.LUMINITE_AXE.get());
                                output.accept(ModItems.LUMINITE_SHOVEL.get());
                                output.accept(ModItems.LUMINITE_HOE.get());

                                // ★追加：Garnite tools
                                output.accept(ModItems.GARNITE_SWORD.get());
                                output.accept(ModItems.GARNITE_PICKAXE.get());
                                output.accept(ModItems.GARNITE_AXE.get());
                                output.accept(ModItems.GARNITE_SHOVEL.get());
                                output.accept(ModItems.GARNITE_HOE.get());

                                // ★追加：Endhite tools
                                output.accept(ModItems.ENDHITE_SWORD.get());
                                output.accept(ModItems.ENDHITE_PICKAXE.get());
                                output.accept(ModItems.ENDHITE_AXE.get());
                                output.accept(ModItems.ENDHITE_SHOVEL.get());
                                output.accept(ModItems.ENDHITE_HOE.get());

                                // =====================================================
                                // Armor
                                // =====================================================
                                // --- Rustia ---
                                output.accept(ModItems.RUSTIA_HELMET.get());
                                output.accept(ModItems.RUSTIA_CHESTPLATE.get());
                                output.accept(ModItems.RUSTIA_LEGGINGS.get());
                                output.accept(ModItems.RUSTIA_BOOTS.get());

                                // --- Chromesteel ---
                                output.accept(ModItems.CHROMESTEEL_HELMET.get());
                                output.accept(ModItems.CHROMESTEEL_CHESTPLATE.get());
                                output.accept(ModItems.CHROMESTEEL_LEGGINGS.get());
                                output.accept(ModItems.CHROMESTEEL_BOOTS.get());

                                // --- Luminite ---
                                output.accept(ModItems.LUMINITE_HELMET.get());
                                output.accept(ModItems.LUMINITE_CHESTPLATE.get());
                                output.accept(ModItems.LUMINITE_LEGGINGS.get());
                                output.accept(ModItems.LUMINITE_BOOTS.get());

                                // ★追加：Garnite armor
                                output.accept(ModItems.GARNITE_HELMET.get());
                                output.accept(ModItems.GARNITE_CHESTPLATE.get());
                                output.accept(ModItems.GARNITE_LEGGINGS.get());
                                output.accept(ModItems.GARNITE_BOOTS.get());

                                // ★追加：Endhite armor
                                output.accept(ModItems.ENDHITE_HELMET.get());
                                output.accept(ModItems.ENDHITE_CHESTPLATE.get());
                                output.accept(ModItems.ENDHITE_LEGGINGS.get());
                                output.accept(ModItems.ENDHITE_BOOTS.get());
                            })
                            .build()
            );

    // RenewedTools から呼ぶ登録メソッド
    public static void register(IEventBus bus) {
        TABS.register(bus);
    }
}
