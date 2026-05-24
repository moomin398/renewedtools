package com.renewedtools.client;

import com.renewedtools.screen.RenewedToolsGuideScreen;
import net.minecraft.client.Minecraft;

public class RenewedToolsGuideClient {
    public static void openGuideScreen() {
        Minecraft.getInstance().setScreen(new RenewedToolsGuideScreen());
    }
}