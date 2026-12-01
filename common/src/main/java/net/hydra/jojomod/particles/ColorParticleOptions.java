package net.hydra.jojomod.particles;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.core.registries.BuiltInRegistries;

public class ColorParticleOptions implements ParticleOptions {
    private final ParticleType<ColorParticleOptions> type;
    private final float r, g, b;

    public ColorParticleOptions(ParticleType<ColorParticleOptions> type, float r, float g, float b) {
        this.type = type;
        this.r = r;
        this.g = g;
        this.b = b;
    }

    public static ColorParticleOptions fromPackedColor(ParticleType<ColorParticleOptions> type, int color) {
        return new ColorParticleOptions(
                type,
                ((color >> 16) & 0xFF) / 255.0F,
                ((color >> 8) & 0xFF) / 255.0F,
                (color & 0xFF) / 255.0F
        );
    }

    public float getR() { return r; }
    public float getG() { return g; }
    public float getB() { return b; }

    public static com.mojang.serialization.MapCodec<ColorParticleOptions> codec(ParticleType<ColorParticleOptions> type) {
        return RecordCodecBuilder.mapCodec(instance -> instance.group(
                Codec.FLOAT.fieldOf("r").forGetter(o -> o.r),
                Codec.FLOAT.fieldOf("g").forGetter(o -> o.g),
                Codec.FLOAT.fieldOf("b").forGetter(o -> o.b)
        ).apply(instance, (r, g, b) -> new ColorParticleOptions(type, r, g, b)));
    }

    public static net.minecraft.network.codec.StreamCodec<net.minecraft.network.RegistryFriendlyByteBuf, ColorParticleOptions> streamCodec(ParticleType<ColorParticleOptions> type) {
        return new net.minecraft.network.codec.StreamCodec<>() {
            @Override public ColorParticleOptions decode(net.minecraft.network.RegistryFriendlyByteBuf buffer) {
                return new ColorParticleOptions(type, buffer.readFloat(), buffer.readFloat(), buffer.readFloat());
            }
            @Override public void encode(net.minecraft.network.RegistryFriendlyByteBuf buffer, ColorParticleOptions value) {
                buffer.writeFloat(value.r);
                buffer.writeFloat(value.g);
                buffer.writeFloat(value.b);
            }
        };
    }

    @Override
    public ParticleType<?> getType() {
        return type;
    }

}
