package net.hydra.jojomod.particles;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.hydra.jojomod.event.ModParticles;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;

public record GESkinCrackParticleOptions(byte skin) implements ParticleOptions {
    public static final MapCodec<GESkinCrackParticleOptions> CODEC = Codec.BYTE.fieldOf("skin")
            .xmap(GESkinCrackParticleOptions::new, GESkinCrackParticleOptions::skin);
    public static final StreamCodec<RegistryFriendlyByteBuf, GESkinCrackParticleOptions> STREAM_CODEC = new StreamCodec<>() {
        @Override public GESkinCrackParticleOptions decode(RegistryFriendlyByteBuf buffer) {
            return new GESkinCrackParticleOptions(buffer.readByte());
        }
        @Override public void encode(RegistryFriendlyByteBuf buffer, GESkinCrackParticleOptions value) {
            buffer.writeByte(value.skin());
        }
    };
    @Override public ParticleType<?> getType() { return ModParticles.GE_SKIN_CRACK; }
}
