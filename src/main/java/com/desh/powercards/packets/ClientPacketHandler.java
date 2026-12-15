package com.desh.powercards.packets;

import com.desh.powercards.CardItem;
import com.desh.powercards.ModCards;
import com.desh.powercards.deckclasses.ClientAbilityHandler;
import net.minecraft.nbt.CompoundTag;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.ArrayList;

public class ClientPacketHandler {

    // client-side cache of the player's deck data
    private static int clientTotalBP = 0;
    private static boolean clientDeckValid = true;
    private static CompoundTag deckList = new CompoundTag();
    private static ArrayList<CardItem> cardTypesInDeck = new ArrayList<>();

    public static void handleSyncDeckData(SyncDeckDataPacket packet, IPayloadContext context) {
        // context.enqueueWork ensures this runs on the main game thread i think idk
        context.enqueueWork(() -> {
            clientTotalBP  = packet.totalBP();
            clientDeckValid = packet.deckValid();
            deckList = packet.cardList();
            updateCardTypes();
        });
    }

    // getters for the GUI and HUD to read later
    public static int getClientTotalBP()    { return clientTotalBP;}
    public static boolean isClientDeckValid() { return clientDeckValid;}
    public static CompoundTag getClientDeckList() {return deckList;}
    public static ArrayList<CardItem> getClientCardTypesInDeck() {return cardTypesInDeck;}

    private static void updateCardTypes() {
        ArrayList<CardItem> cardTypes = new ArrayList<>();
        ArrayList<CardItem> abilityTypes = new ArrayList<>();
        if (deckList.getAllKeys().isEmpty()) {cardTypesInDeck.removeIf(s -> true); return;}
        for (String s : deckList.getAllKeys()) {
            if (s.isBlank()) {continue;}
            ArrayList<CardItem> quickMafs = ModCards.getAllCardItems();
            quickMafs.removeIf(card -> !s.equals(card.getDescriptionId()));
            cardTypes.add(quickMafs.getFirst());
            if (quickMafs.getFirst().getDefinition().isAbilityCard()) {abilityTypes.add(quickMafs.getFirst());}
        }
        cardTypesInDeck = cardTypes;
        ClientAbilityHandler.setAbilitiesInDeck(abilityTypes);
    }
}