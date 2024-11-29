package woowz.lithiumuniverse.lu.dimensions;

import com.ibm.icu.impl.Pair;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.biome.*;
import net.minecraft.world.level.dimension.BuiltinDimensionTypes;
import net.minecraft.world.level.dimension.DimensionType;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraft.world.level.levelgen.NoiseBasedChunkGenerator;
import net.minecraft.world.level.levelgen.NoiseGeneratorSettings;
import woowz.lithiumuniverse.lu.S;
import woowz.lithiumuniverse.lu.biomes.Moon_Plains;

import java.util.OptionalLong;

public class Moon {
    public static final String NAME = "moon";

    public static final ResourceKey<LevelStem> KEY = ResourceKey.create(Registries.LEVEL_STEM,ResourceLocation.fromNamespaceAndPath(S.ModID,NAME));
    public static final ResourceKey<DimensionType> TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,ResourceLocation.fromNamespaceAndPath(S.ModID,NAME+"_type"));

    public static void bootstrapStem(BootstrapContext<LevelStem> context){
        HolderGetter<Biome> bReg = context.lookup(Registries.BIOME);
        HolderGetter<DimensionType> dTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<NoiseGeneratorSettings> ngs = context.lookup(Registries.NOISE_SETTINGS);
        LevelStem Result = new LevelStem(dTypes.getOrThrow(TYPE), new NoiseBasedChunkGenerator(new FixedBiomeSource(bReg.getOrThrow(Moon_Plains.KEY)), ngs.getOrThrow(NoiseGeneratorSettings.AMPLIFIED)));
        context.register(KEY,Result);
    }
}
