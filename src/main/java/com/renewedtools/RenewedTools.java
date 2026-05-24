package com.renewedtools;

import com.renewedtools.screen.CompactingMoldingMachineScreen;
import com.renewedtools.registry.ModBlocks;
import com.renewedtools.registry.ModItems;
import com.renewedtools.registry.ModMenuTypes;
import com.renewedtools.registry.ModTabs;
import com.renewedtools.registry.ModBlockEntities;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.fml.common.Mod;

@Mod(RenewedTools.MODID)
public class RenewedTools {
    public static final String MODID = "renewed_tools";

    public RenewedTools(IEventBus modEventBus) {
        ModBlocks.register(modEventBus);
        ModItems.register(modEventBus);
        ModTabs.register(modEventBus);
        ModMenuTypes.register(modEventBus);
        ModBlockEntities.register(modEventBus);


        // メニュースクリーン登録イベントをリッスン
        modEventBus.addListener(this::onRegisterMenuScreens);
    }

    private void onRegisterMenuScreens(RegisterMenuScreensEvent event) {
        event.register(
                ModMenuTypes.COMPACTING_MOLDING_MACHINE.get(),
                CompactingMoldingMachineScreen::new
        );
    }
}
