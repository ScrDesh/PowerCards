package com.desh.powercards;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;


public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.IntValue STARTING_BP = BUILDER
            .comment("The BP a player starts with")
            .defineInRange("starting_bp", 5, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue MAX_BP = BUILDER
            .comment("The maximum natural BP reachable with Power Cards (excluding Additional BP and enchantment effects)")
            .defineInRange("max_bp", 27, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue COMBAT_TIME = BUILDER
            .comment("The time (in ticks) that you are considered 'in combat' from the last time you dealt/recieved damage")
            .defineInRange("combat_time", 160, 0, Integer.MAX_VALUE);

    public static final ModConfigSpec.IntValue MAX_STACK_SIZE = BUILDER
            .comment("""
                    Global Maximum Stack limit.
                    While some cards have predefined maximum stacks, many will just use this value.
                    30 is essentially infinite and will not display on cards since there is only 30 card slots in a deck.
                    """)
            .defineInRange("max_stack_size", 5, 1, 30);

    static final ModConfigSpec SPEC = BUILDER.build();

    private static boolean validateItemName(final Object obj) {
        return obj instanceof String itemName && BuiltInRegistries.ITEM.containsKey(ResourceLocation.parse(itemName));
    }
}