package net.hydra.jojomod.networking;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public final class ClientboundD4CCloneOpenPacket implements CustomPacketPayload {
    public static final Type<ClientboundD4CCloneOpenPacket> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath("roundabout", "d4c_clone_open"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ClientboundD4CCloneOpenPacket> STREAM_CODEC =
            new StreamCodec<>() {
                @Override
                public ClientboundD4CCloneOpenPacket decode(RegistryFriendlyByteBuf buffer) {
                    return new ClientboundD4CCloneOpenPacket(buffer.readUnsignedByte(), buffer.readInt());
                }
                @Override
                public void encode(RegistryFriendlyByteBuf buffer, ClientboundD4CCloneOpenPacket packet) {
                    buffer.writeByte(packet.containerId);
                    buffer.writeInt(packet.entityId);
                }
            };
    protected final int containerId;
    protected final int entityId;

    public ClientboundD4CCloneOpenPacket(int containerId, int entityId) {
        this.containerId = containerId;
        this.entityId = entityId;
    }

    @Override
    public Type<ClientboundD4CCloneOpenPacket> type() { return TYPE; }
}
