package com.renewedtools.registry;

import com.renewedtools.RenewedTools;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

public final class ModTags {
    private ModTags() {}

    public static final class Items {
        private Items() {}

        // 既存（あなたの ModArmorMaterials / ModToolMaterials が参照）
        public static final TagKey<Item> INGOTS_RUSTIA = itemTag("ingots/rustia");
        public static final TagKey<Item> INGOTS_CHROMESTEEL = itemTag("ingots/chromesteel");
        public static final TagKey<Item> INGOTS_LUMINITE = itemTag("ingots/luminite");

        // ★追加：garnite は shard
        public static final TagKey<Item> SHARDS_GARNITE = itemTag("shards/garnite");

        // ★追加：endhite は crystal
        public static final TagKey<Item> CRYSTALS_ENDHITE = itemTag("crystals/endhite");

        private static TagKey<Item> itemTag(String path) {
            return TagKey.create(
                    Registries.ITEM,
                    ResourceLocation.fromNamespaceAndPath(RenewedTools.MODID, path)
            );
        }
    }
}
