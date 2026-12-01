
package net.hydra.jojomod.block;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.block.grower.TreeGrower;
import java.util.Optional;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;

import javax.annotation.Nullable;

public class GinkgoTreeGrower  {

    private static ResourceKey<ConfiguredFeature<?, ?>> key(String name) {
        return ResourceKey.create(
                Registries.CONFIGURED_FEATURE,
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("roundabout", name)
        );
    }

    public static final ResourceKey<ConfiguredFeature<?, ?>> SMALL =
            key("ginkgo_small");

    public static final ResourceKey<ConfiguredFeature<?, ?>> MEDIUM =
            key("ginkgo_medium");

    public static final ResourceKey<ConfiguredFeature<?, ?>> LARGE =
            key("ginkgo_large");

    public static final TreeGrower INSTANCE = new TreeGrower("roundabout:ginkgo", Optional.empty(), Optional.of(SMALL), Optional.empty());
}
