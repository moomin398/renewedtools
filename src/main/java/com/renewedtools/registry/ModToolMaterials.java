package com.renewedtools.registry;

import net.minecraft.world.item.ToolMaterial;

/**
 * 1.21.10 の新しい ToolMaterial を使う前提。
 * 採掘レベル(=incorrectBlocksForDrops)はバニラ基準。
 * それ以外は基本 0.8 倍。
 *
 * rustia は COPPER 相当。ただし採掘速度だけ STONE * 1.7 を切り捨て。
 *
 * garnite = DIAMOND 相当 / endhite = NETHERITE 相当
 * ただし耐久値は両方 1.1 倍（SCALE をかけない）
 *
 * ★訂正：
 *  - garnite 修理素材 = SHARDS_GARNITE
 *  - endhite 修理素材 = CRYSTALS_ENDHITE
 */
public final class ModToolMaterials {
    private ModToolMaterials() {}

    private static final float SCALE = 0.8f;

    private static int sIntRound(int v) {
        return Math.max(1, Math.round(v * SCALE));
    }

    private static float sFloat(float v) {
        return Math.round(v * SCALE * 10.0f) / 10.0f;
    }

    private static float rustiaSpeed() {
        float v = ToolMaterial.STONE.speed() * 1.7f;
        return (float) Math.floor(v);
    }

    private static int boostedDurability(ToolMaterial base, float mul) {
        return Math.max(1, Math.round(base.durability() * mul));
    }

    public static final ToolMaterial RUSTIA = new ToolMaterial(
            ToolMaterial.COPPER.incorrectBlocksForDrops(),
            sIntRound(ToolMaterial.COPPER.durability()),
            rustiaSpeed(),
            sFloat(ToolMaterial.COPPER.attackDamageBonus()),
            sIntRound(ToolMaterial.COPPER.enchantmentValue()),
            ModTags.Items.INGOTS_RUSTIA
    );

    public static final ToolMaterial CHROMESTEEL = new ToolMaterial(
            ToolMaterial.IRON.incorrectBlocksForDrops(),
            sIntRound(ToolMaterial.IRON.durability()),
            sFloat(ToolMaterial.IRON.speed()),
            sFloat(ToolMaterial.IRON.attackDamageBonus()),
            sIntRound(ToolMaterial.IRON.enchantmentValue()),
            ModTags.Items.INGOTS_CHROMESTEEL
    );

    public static final ToolMaterial LUMINITE = new ToolMaterial(
            ToolMaterial.DIAMOND.incorrectBlocksForDrops(),
            sIntRound(ToolMaterial.DIAMOND.durability()),
            sFloat(ToolMaterial.DIAMOND.speed()),
            sFloat(ToolMaterial.DIAMOND.attackDamageBonus()),
            sIntRound(ToolMaterial.DIAMOND.enchantmentValue()),
            ModTags.Items.INGOTS_LUMINITE
    );

    // garnite = diamond 相当（耐久だけ 1.1倍）
    public static final ToolMaterial GARNITE = new ToolMaterial(
            ToolMaterial.DIAMOND.incorrectBlocksForDrops(),
            boostedDurability(ToolMaterial.DIAMOND, 1.1f),
            sFloat(ToolMaterial.DIAMOND.speed()),
            sFloat(ToolMaterial.DIAMOND.attackDamageBonus()),
            sIntRound(ToolMaterial.DIAMOND.enchantmentValue()),
            ModTags.Items.SHARDS_GARNITE
    );

    // endhite = netherite 相当（耐久だけ 1.1倍）
    public static final ToolMaterial ENDHITE = new ToolMaterial(
            ToolMaterial.NETHERITE.incorrectBlocksForDrops(),
            boostedDurability(ToolMaterial.NETHERITE, 1.1f),
            sFloat(ToolMaterial.NETHERITE.speed()),
            sFloat(ToolMaterial.NETHERITE.attackDamageBonus()),
            sIntRound(ToolMaterial.NETHERITE.enchantmentValue()),
            ModTags.Items.CRYSTALS_ENDHITE
    );
}
