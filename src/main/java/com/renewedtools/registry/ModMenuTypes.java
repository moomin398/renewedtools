package com.renewedtools.registry;

import com.renewedtools.RenewedTools;
import com.renewedtools.menu.CompactingMoldingMachineMenu;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModMenuTypes {

    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(Registries.MENU, RenewedTools.MODID);

    public static final DeferredHolder<MenuType<?>, MenuType<CompactingMoldingMachineMenu>>
            COMPACTING_MOLDING_MACHINE =
            MENUS.register("compacting_molding_machine",
                    () -> new MenuType<>(CompactingMoldingMachineMenu::new, FeatureFlags.VANILLA_SET)
            );

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }
}
