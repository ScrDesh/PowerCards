package com.desh.powercards.packets;

import com.desh.powercards.CardItem;
import com.desh.powercards.PowerCards;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;

public record CastCardPacket(Item card) implements CustomPacketPayload {
    public static final Type<CastCardPacket> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(PowerCards.MODID, "card_cast"));

    public static final StreamCodec<RegistryFriendlyByteBuf, CastCardPacket> STREAM_CODEC =
            ByteBufCodecs.registry(Registries.ITEM)
                    .map(CastCardPacket::new, CastCardPacket::card);

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}