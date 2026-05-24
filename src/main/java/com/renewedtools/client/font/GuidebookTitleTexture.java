package com.renewedtools.client.font;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;

import java.awt.*;
import java.awt.image.BufferedImage;

public final class GuidebookTitleTexture {
    private static ResourceLocation textureLocation;
    private static int textureWidth;
    private static int textureHeight;
    private static String cachedText = "";

    private GuidebookTitleTexture() {
    }

    public static void draw(GuiGraphics guiGraphics, String text, int centerX, int y) {
        if (textureLocation == null || !cachedText.equals(text)) {
            createTexture(text);
        }

        int x = centerX - textureWidth / 2;

        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                textureLocation,
                x,
                y,
                0.0F,
                0.0F,
                textureWidth,
                textureHeight,
                textureWidth,
                textureHeight
        );
    }

    private static void createTexture(String text) {
        cachedText = text;

        BufferedImage bufferedImage = createTitleImage(text);
        textureWidth = bufferedImage.getWidth();
        textureHeight = bufferedImage.getHeight();

        NativeImage nativeImage = new NativeImage(textureWidth, textureHeight, false);

        for (int y = 0; y < textureHeight; y++) {
            for (int x = 0; x < textureWidth; x++) {
                int argb = bufferedImage.getRGB(x, y);

                int alpha = (argb >> 24) & 0xFF;
                int red = (argb >> 16) & 0xFF;
                int green = (argb >> 8) & 0xFF;
                int blue = argb & 0xFF;

                int abgr = (alpha << 24) | (blue << 16) | (green << 8) | red;
                nativeImage.setPixel(x, y, abgr);
            }
        }

        DynamicTexture dynamicTexture = new DynamicTexture(() -> "Renewed Tools Guidebook Title", nativeImage);

        textureLocation = ResourceLocation.fromNamespaceAndPath(
                "renewed_tools",
                "dynamic/guidebook_title"
        );

        Minecraft.getInstance().getTextureManager().register(textureLocation, dynamicTexture);
    }

    private static BufferedImage createTitleImage(String text) {
        int width = 180;
        int height = 38;

        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = image.createGraphics();

        graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        Font font = new Font("Serif", Font.BOLD, 25);
        graphics.setFont(font);

        FontMetrics metrics = graphics.getFontMetrics();
        int textWidth = metrics.stringWidth(text);
        int x = (width - textWidth) / 2;
        int y = 27;

        // 濃い影
        graphics.setColor(new Color(58, 34, 8, 230));
        graphics.drawString(text, x + 2, y + 2);

        // 外側っぽい縁取り
        graphics.setColor(new Color(97, 61, 12, 255));
        graphics.drawString(text, x - 1, y);
        graphics.drawString(text, x + 1, y);
        graphics.drawString(text, x, y - 1);
        graphics.drawString(text, x, y + 1);

        // 金色本体
        graphics.setColor(new Color(255, 210, 78, 255));
        graphics.drawString(text, x, y);

        // 上側ハイライト
        graphics.setColor(new Color(255, 245, 170, 230));
        graphics.drawString(text, x, y - 1);

        graphics.dispose();
        return image;
    }
}