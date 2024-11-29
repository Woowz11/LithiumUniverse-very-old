package woowz.lithiumuniverse.lu.biomes;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import woowz.lithiumuniverse.lu.S;

public class Moon_Plains {
    public static final String NAME = "moon_plains";

    public static final ResourceKey<Biome> KEY = ResourceKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(S.ModID,NAME));

    public static void bootstrapBiome(BootstrapContext<Biome> context) {
        Biome.BiomeBuilder Result = new Biome.BiomeBuilder();
        context.register(KEY,Result.build());
    }
}
