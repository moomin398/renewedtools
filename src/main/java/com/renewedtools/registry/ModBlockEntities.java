package com.renewedtools.registry;

import com.renewedtools.RenewedTools;
import com.renewedtools.blockentity.CompactingMoldingMachineBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Set;

public class ModBlockEntities {

    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, RenewedTools.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CompactingMoldingMachineBlockEntity>>
            COMPACTING_MOLDING_MACHINE =
            BLOCK_ENTITIES.register("compacting_molding_machine", () ->
                    new BlockEntityType<CompactingMoldingMachineBlockEntity>(
                            (pos, state) -> new CompactingMoldingMachineBlockEntity(pos, state),
                            Set.<Block>of(ModBlocks.COMPACTING_MOLDING_MACHINE.get()),
                            false
                    )
            );

    public static void register(IEventBus bus) {
        BLOCK_ENTITIES.register(bus);
    }
}
