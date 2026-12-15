package com.desh.powercards.deckclasses;

import com.desh.powercards.PowerCards;
import com.desh.powercards.packets.CastCardPacket;
import com.desh.powercards.ui.CardCooldownHudLayer;
import com.desh.powercards.ui.SelectCardHudLayer;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.VanillaGuiLayers;
import net.neoforged.neoforge.network.PacketDistributor;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = PowerCards.MODID, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void onRegisterScreens(RegisterMenuScreensEvent event) {
        event.register(ModMenus.DECK_MENU.get(), DeckScreen::new);
    }

    public static final KeyMapping OPEN_DECK = new KeyMapping(
            "key.powercards.deck_inventory",
            GLFW.GLFW_KEY_R,
            "key.desh.powercards"
    );

    public static final KeyMapping SCROLL_MODIFIER = new KeyMapping(
            "key.powercards.scroll_modifier",
            GLFW.GLFW_KEY_LEFT_ALT,
            "key.desh.powercards"
    );

    public static final KeyMapping ACTIVATE_CARD = new KeyMapping(
            "key.powercards.activate_card",
            GLFW.GLFW_KEY_G,
            "key.desh.powercards"
    );

    @SubscribeEvent
    public static void onRegisterBindings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_DECK);
        event.register(SCROLL_MODIFIER);
        event.register(ACTIVATE_CARD);
    }

    @SubscribeEvent
    public static void registerGuiLayers(RegisterGuiLayersEvent event) {
        event.registerAbove(VanillaGuiLayers.HOTBAR,
                ResourceLocation.fromNamespaceAndPath("powercards", "card_cooldowns"),
                new CardCooldownHudLayer()
        );
        event.registerAbove(VanillaGuiLayers.HOTBAR,
                ResourceLocation.fromNamespaceAndPath("powercards", "card_abilities"),
                new SelectCardHudLayer()
        );
    }

    @SubscribeEvent
    public static void onScroll(InputEvent.MouseScrollingEvent event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) {return;}
        if (!SCROLL_MODIFIER.isDown()) {return;}

        int abilityCount = ClientAbilityHandler.getNumberOfAbilities();
        if (abilityCount == 0) {return;}

        int dir = event.getScrollDeltaY() > 0 ? -1 : 1;
        ClientAbilityHandler.modifySelected(dir);
        event.setCanceled(true);
        mc.player.sendSystemMessage(Component.literal("ability switched to " )
                .append(Component.translatable(ClientAbilityHandler.getSelectedCard().getDescriptionId())));
    }

    @SubscribeEvent
    public static void onTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        while (ACTIVATE_CARD.consumeClick()) {
            PacketDistributor.sendToServer(new CastCardPacket(ClientAbilityHandler.getAbilitiesInDeck().get(ClientAbilityHandler.getSelected())));
        }
    }
}
