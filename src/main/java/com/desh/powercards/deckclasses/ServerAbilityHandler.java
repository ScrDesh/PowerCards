package com.desh.powercards.deckclasses;

import com.desh.powercards.CardItem;
import com.desh.powercards.PowerCards;
import com.desh.powercards.abilities.Ability;
import com.desh.powercards.packets.CastCardPacket;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = PowerCards.MODID)
public class ServerAbilityHandler {

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1");

        registrar.playToServer(
                CastCardPacket.TYPE,
                CastCardPacket.STREAM_CODEC,
                ServerAbilityHandler::handleCastCard
        );
    }

    private static void handleCastCard(CastCardPacket packet, IPayloadContext ctx) {
        ServerPlayer player = (ServerPlayer) ctx.player();

        if (!(packet.card() instanceof CardItem card)
                || player.getCooldowns().isOnCooldown(card)
                || card.getDefinition().getAbilities() == null)
        {return;}

        int stacks = player.getData(DeckAttachment.DECK_DATA).getDeckInventory().getCopies(card.getDefinition().getDisplayName());

        player.getCooldowns().addCooldown(card, card.getDefinition().getCooldownTicks());

        for (Ability ability : card.getDefinition().getAbilities()) {
            ability.cast(player, stacks);
        }
    }
}
