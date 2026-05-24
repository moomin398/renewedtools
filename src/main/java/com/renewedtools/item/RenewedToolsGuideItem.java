package com.renewedtools.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;

import java.util.List;

public class RenewedToolsGuideItem extends Item {
    public RenewedToolsGuideItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            try {
                Class<?> clientClass = Class.forName("com.renewedtools.client.RenewedToolsGuideClient");
                clientClass.getMethod("openGuideScreen").invoke(null);
            } catch (ReflectiveOperationException e) {
                throw new RuntimeException("Failed to open Renewed Tools Guide screen", e);
            }
        }

        return InteractionResult.SUCCESS;
    }


    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.literal("Renewed Toolsで追加される鉱石の説明が読めるガイドブック").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.literal("右クリックで鉱石の説明を表示します").withStyle(ChatFormatting.DARK_AQUA));
    }
}
