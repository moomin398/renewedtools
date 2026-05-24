package com.renewedtools.registry;

import com.renewedtools.RenewedTools;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

import java.util.EnumMap;
import java.util.Map;

public final class ModArmorMaterials {
    private ModArmorMaterials() {}

    private static final float SCALE = 0.8f;

    private static int sIntRound(int v) {
        return Math.max(1, Math.round(v * SCALE));
    }

    private static float sFloat(float v) {
        return Math.round(v * SCALE * 10.0f) / 10.0f;
    }

    // ★耐久だけ倍率（SCALEはかけない）
    private static int boostedDurability(ArmorMaterial base, float mul) {
        return Math.max(1, Math.round(base.durability() * mul));
    }

    private static ResourceKey<EquipmentAsset> asset(String name) {
        return ResourceKey.create(
                EquipmentAssets.ROOT_ID,
                ResourceLocation.fromNamespaceAndPath(RenewedTools.MODID, name)
        );
    }

    private static Map<ArmorType, Integer> scaledDefense(ArmorMaterial base) {
        EnumMap<ArmorType, Integer> out = new EnumMap<>(ArmorType.class);
        for (ArmorType t : ArmorType.values()) {
            Integer v = base.defense().get(t);
            if (v != null) out.put(t, sIntRound(v));
        }
        return out;
    }

    private static ArmorMaterial scaled(String name, ArmorMaterial base) {
        return new ArmorMaterial(
                sIntRound(base.durability()),
                scaledDefense(base),
                sIntRound(base.enchantmentValue()),
                base.equipSound(),
                sFloat(base.toughness()),
                sFloat(base.knockbackResistance()),
                // 修理素材タグ（自前で作る）
                switch (name) {
                    case "rustia" -> ModTags.Items.INGOTS_RUSTIA;
                    case "chromesteel" -> ModTags.Items.INGOTS_CHROMESTEEL;
                    case "luminite" -> ModTags.Items.INGOTS_LUMINITE;

                    // ★あなたの設定：garnite=shard / endhite=crystal
                    case "garnite" -> ModTags.Items.SHARDS_GARNITE;
                    case "endhite" -> ModTags.Items.CRYSTALS_ENDHITE;

                    default -> base.repairIngredient();
                },
                asset(name)
        );
    }

    /**
     * ★garnite / endhite 用：
     * 防御・エンチャ・タフネス等は「バニラと同じ」、
     * 耐久だけ 1.1 倍
     *
     * ※ repair素材とasset名だけは自前に差し替え
     */
    private static ArmorMaterial vanillaSameButDurabilityUp(String name, ArmorMaterial base, float durabilityMul) {
        return new ArmorMaterial(
                boostedDurability(base, durabilityMul),
                base.defense(),                 // バニラと同じ
                base.enchantmentValue(),        // バニラと同じ
                base.equipSound(),              // バニラと同じ
                base.toughness(),               // バニラと同じ
                base.knockbackResistance(),     // バニラと同じ
                switch (name) {
                    case "garnite" -> ModTags.Items.SHARDS_GARNITE;
                    case "endhite" -> ModTags.Items.CRYSTALS_ENDHITE;
                    default -> base.repairIngredient();
                },
                asset(name) // equipment JSON のキーは "garnite" / "endhite"
        );
    }

    // 既存（0.8倍スケール）
    public static final ArmorMaterial RUSTIA = scaled("rustia", ArmorMaterials.COPPER);
    public static final ArmorMaterial CHROMESTEEL = scaled("chromesteel", ArmorMaterials.IRON);
    public static final ArmorMaterial LUMINITE = scaled("luminite", ArmorMaterials.DIAMOND);

    // ★追加：garnite=DIAMOND同等 / endhite=NETHERITE同等、耐久だけ1.1倍
    public static final ArmorMaterial GARNITE =
            vanillaSameButDurabilityUp("garnite", ArmorMaterials.DIAMOND, 1.1f);

    public static final ArmorMaterial ENDHITE =
            vanillaSameButDurabilityUp("endhite", ArmorMaterials.NETHERITE, 1.1f);
}
