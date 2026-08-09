package com.desh.powercards.recipe;

import com.desh.powercards.ModRecipes;
import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.*;
import net.minecraft.world.level.Level;

public class CardDupeRecipe extends CustomRecipe {
    private final Ingredient catalyst;
    private final Ingredient card;
    private final int resultCount;

    public CardDupeRecipe(CraftingBookCategory category, Ingredient catalyst, Ingredient card, int resultCount) {
        super(category);
        this.catalyst = catalyst;
        this.card = card;
        this.resultCount = resultCount;
    }

    //GETTERS
    public Ingredient getCard() {return card;}
    public Ingredient getCatalyst() {return catalyst;}
    public int getResultCount() {return resultCount;}

    @Override
    public boolean canCraftInDimensions(int x, int y) {
        return x == 3 && y == 3;
    }

    @Override
    public NonNullList<Ingredient> getIngredients() {
        NonNullList<Ingredient> list = NonNullList.create();
        list.add(catalyst);
        list.add(card);
        return list;
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        int catalystsUsed = 0;
        int cardsUsed = 0;

        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);

            if (stack.isEmpty()) {continue;}
            if (catalyst.test(stack)) {catalystsUsed++;}
            if (card.test(stack)) {cardsUsed++;}
        }

        return (catalystsUsed == 8 && cardsUsed == 1);
    }

    @Override
    public ItemStack assemble(CraftingInput input, HolderLookup.Provider registries) {
        for (int i = 0; i < input.size(); i++) {
            ItemStack stack = input.getItem(i);

            if (stack.isEmpty()) {continue;}
            if (card.test(stack)) {return stack.copyWithCount(2);}
        }

        return ItemStack.EMPTY;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return ModRecipes.CARD_DUPLICATION_SERIALIZER.get();
    }

    public static class Serializer implements RecipeSerializer<CardDupeRecipe> {

        private static final MapCodec<CardDupeRecipe> CODEC = RecordCodecBuilder.mapCodec(inst -> inst.group(
                CraftingBookCategory.CODEC.optionalFieldOf("category", CraftingBookCategory.MISC).forGetter(CraftingRecipe::category),
                Ingredient.CODEC.fieldOf("catalyst").forGetter(CardDupeRecipe::getCatalyst),
                Ingredient.CODEC.fieldOf("card").forGetter(CardDupeRecipe::getCard),
                Codec.INT.optionalFieldOf("result_count", 2).forGetter(CardDupeRecipe::getResultCount)
        ).apply(inst, CardDupeRecipe::new));

        private static final StreamCodec<RegistryFriendlyByteBuf, CardDupeRecipe> STREAM_CODEC = StreamCodec.composite(
                CraftingBookCategory.STREAM_CODEC, CraftingRecipe::category,
                Ingredient.CONTENTS_STREAM_CODEC, CardDupeRecipe::getCatalyst,
                Ingredient.CONTENTS_STREAM_CODEC, CardDupeRecipe::getCard,
                ByteBufCodecs.VAR_INT, CardDupeRecipe::getResultCount,
                CardDupeRecipe::new
        );

        @Override
        public MapCodec<CardDupeRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, CardDupeRecipe> streamCodec() {
            return STREAM_CODEC;
        }
    }
}
