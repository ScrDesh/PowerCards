package com.desh.powercards.ui;

import com.desh.powercards.CardItem;
import com.desh.powercards.deckclasses.ClientAbilityHandler;
import com.desh.powercards.deckclasses.ClientModEvents;
import com.desh.powercards.packets.ClientPacketHandler;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import java.util.ArrayList;

public class SelectCardHudLayer implements LayeredDraw.Layer {

    private static float HUD_TIMER = 0;

    @Override
    public void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        Minecraft mc = Minecraft.getInstance();
        LocalPlayer player = mc.player;
        ArrayList<CardItem> cardItems = ClientAbilityHandler.getAbilitiesInDeck();

        if (player == null || mc.options.hideGui || cardItems.isEmpty()) return;


        if (ClientModEvents.SCROLL_MODIFIER.isDown()) {HUD_TIMER = Math.min(HUD_TIMER+5, 40);}
        else if (HUD_TIMER <= 0) {return;}
        HUD_TIMER -= deltaTracker.getGameTimeDeltaTicks();

        RenderSystem.enableBlend();

        float alpha = Math.clamp(HUD_TIMER / 20f, 0f, 1f);

        int x = -((cardItems.size()*16)/2);

        RenderSystem.enableBlend();

        guiGraphics.pose().pushPose();
        guiGraphics.pose().translate(guiGraphics.guiWidth() / 2f, guiGraphics.guiHeight() * 0.7f, 0);
        guiGraphics.pose().scale(2f, 2f, 1f);

        for (CardItem item : cardItems) {
            float target = (ClientAbilityHandler.getSelectedCard() == item) ? 1f : 0.5f;
            float opacity = 0.1f + (target - 0.1f) * alpha; // there is a stupid alpha cutoff for some reason it piss me off RAGH

            boolean isOnCooldown = (player.getCooldowns().isOnCooldown(item));
            float cooldownDarken = (isOnCooldown) ? 0.25f : 1f;

            RenderSystem.setShaderColor(cooldownDarken, cooldownDarken, cooldownDarken, opacity);

            guiGraphics.renderItem(new ItemStack(item), x, 0);
            if (target == 1f) guiGraphics.drawCenteredString(
                    Minecraft.getInstance().font,
                    Component.translatable(item.getDefinition().getDisplayName()),
                    0,
                    -15,
                    item.getDefinition().getColour());
            guiGraphics.flush();

            x += 16;
        }

        guiGraphics.pose().popPose();
        RenderSystem.setShaderColor(1f, 1f, 1f, 1f);
        RenderSystem.disableBlend();
    }
}