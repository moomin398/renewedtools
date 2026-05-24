package com.renewedtools.screen;

import com.renewedtools.RenewedTools;
import com.renewedtools.menu.CompactingMoldingMachineMenu;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;


public class CompactingMoldingMachineScreen extends AbstractContainerScreen<CompactingMoldingMachineMenu> {

    private static final ResourceLocation TEXTURE =
            ResourceLocation.fromNamespaceAndPath(RenewedTools.MODID, "textures/gui/compacting_molding_machine.png");

    // =========================
    // GUI上の描画先座標（左上基準）
    // =========================
    private static final int ARROW_X = 74;
    private static final int ARROW_Y = 37;

    // 燃料ゲージ（矢印の下）の“中身”を描く位置（枠の内側）
    private static final int FLAME_X = 84;
    private static final int FLAME_Y = 55;

    // =========================
    // テクスチャ上のスプライト切り出し（UV）
    // ※あなたのPNGから読み取った値
    // =========================
    private static final int ARROW_U = 189;
    private static final int ARROW_V = 39;
    private static final int ARROW_W = 40;
    private static final int ARROW_H = 17;

    private static final int FLAME_U = 204;
    private static final int FLAME_V = 88;
    private static final int FLAME_W = 11;
    private static final int FLAME_H = 20;

    public CompactingMoldingMachineScreen(CompactingMoldingMachineMenu menu, Inventory inv, Component title) {
        super(menu, inv, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void renderBg(GuiGraphics g, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        // 背景
        g.blit(RenderPipelines.GUI_TEXTURED, TEXTURE,
                x, y,
                0.0F, 0.0F,
                this.imageWidth, this.imageHeight,
                256, 256);

        // 矢印（進捗）
        int w = this.menu.getProgressScaled(ARROW_W);
        if (w > 0) {
            g.blit(RenderPipelines.GUI_TEXTURED, TEXTURE,
                    x + ARROW_X, y + 35,          // 描画先
                    (float) ARROW_U, (float) ARROW_V,  // UV（右側の矢印スプライト）
                    w, ARROW_H,
                    256, 256);
        }

        // 燃料ゲージ（かまど式：下から伸びる）
        int h = this.menu.getBurnLeftScaled(FLAME_H);
        if (h > 0) {
            int yOff = FLAME_H - h; // 下から伸ばすためのオフセット
            g.blit(RenderPipelines.GUI_TEXTURED, TEXTURE,
                    x + FLAME_X, y + FLAME_Y + yOff,                 // 描画先
                    (float) FLAME_U, (float) (FLAME_V + yOff),       // UV
                    FLAME_W, h,
                    256, 256);
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(g, mouseX, mouseY, partialTick);
        super.render(g, mouseX, mouseY, partialTick);
        this.renderTooltip(g, mouseX, mouseY);
    }

    @Override
    protected void renderLabels(GuiGraphics g, int mouseX, int mouseY) {
        g.drawString(this.font, this.title, 8, 6, 4210752);
        g.drawString(this.font, this.playerInventoryTitle, 8, this.imageHeight - 96 + 2, 4210752);
    }
}
