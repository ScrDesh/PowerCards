package com.desh.powercards;

import com.desh.powercards.recipe.CardDupeRecipe;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModRecipes {



    public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIALIZERS =
            DeferredRegister.create(Registries.RECIPE_SERIALIZER, PowerCards.MODID);

    public static final Supplier<RecipeSerializer<CardDupeRecipe>> CARD_DUPLICATION_SERIALIZER =
            RECIPE_SERIALIZERS.register("card_duplication", CardDupeRecipe.Serializer::new);

    public static void register(IEventBus eventBus) {
        RECIPE_SERIALIZERS.register(eventBus);
    }
}