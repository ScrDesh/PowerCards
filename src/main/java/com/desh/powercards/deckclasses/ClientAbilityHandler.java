package com.desh.powercards.deckclasses;

import com.desh.powercards.CardItem;

import java.util.ArrayList;

public class ClientAbilityHandler {
    private static ArrayList<CardItem> abilitiesInDeck = new ArrayList<CardItem>();
    private static int selected = 0;

    private static void anchor() {selected = Math.min(selected, abilitiesInDeck.size()-1);}

    public static void setAbilitiesInDeck(ArrayList<CardItem> abilityCards) {abilitiesInDeck = abilityCards;}
    public static void modifySelected(int jump) {
        anchor();
        selected = Math.floorMod(getSelected()+jump, abilitiesInDeck.size());
    }

    public static ArrayList<CardItem> getAbilitiesInDeck() {return abilitiesInDeck;}
    public static int getSelected() {anchor(); return selected;}
    public static int getNumberOfAbilities() {return abilitiesInDeck.size();}
    public static CardItem getSelectedCard() {return abilitiesInDeck.get(getSelected());}
}
