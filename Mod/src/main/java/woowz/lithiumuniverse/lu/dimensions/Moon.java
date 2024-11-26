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

import java.util.List;
import java.util.OptionalLong;
import java.util.Set;

public class Moon {
    public static final String NAME = "moon";

    public static final ResourceKey<LevelStem> KEY = ResourceKey.create(Registries.LEVEL_STEM,ResourceLocation.fromNamespaceAndPath(S.ModID,NAME));
    public static final ResourceKey<Level> LEVEL_KEY = ResourceKey.create(Registries.DIMENSION,ResourceLocation.fromNamespaceAndPath(S.ModID,NAME));
    public static final ResourceKey<DimensionType> TYPE = ResourceKey.create(Registries.DIMENSION_TYPE,ResourceLocation.fromNamespaceAndPath(S.ModID,NAME+"_type"));

    public static void bootstrapType(BootstrapContext<DimensionType> context){
        context.register(TYPE,new DimensionType(
                OptionalLong.of(12000), // fixedtime? ?
                false, // Есть небо? ?
                false, // Есть потолок из бедрока? ?
                false, // Очень жаркое? (как в аду испоряется вода?) ?
                false, // Натуральный? ?
                1.0, // Маштаб по координатам
                true, // Кровати работают? ?
                false, // Работают якори респавна? ?
                0, // Минимальная высота? ?
                256, // Высота? ?
                256, // Локальная высота? ?
                BlockTags.INFINIBURN_OVERWORLD, // Горение? ?
                BuiltinDimensionTypes.OVERWORLD_EFFECTS, // Эффекты мира? ?
                1.0f, // Глобальное освещение
                new DimensionType.MonsterSettings(false,false, ConstantInt.of(0),0) //Спавн монстров?
        ));
    }

    public static void bootstrapStem(BootstrapContext<LevelStem> context){
        HolderGetter<Biome> bReg = context.lookup(Registries.BIOME);
        HolderGetter<DimensionType> dTypes = context.lookup(Registries.DIMENSION_TYPE);
        HolderGetter<NoiseGeneratorSettings> ngs = context.lookup(Registries.NOISE_SETTINGS);
        LevelStem stem = new LevelStem(dTypes.getOrThrow(TYPE), new NoiseBasedChunkGenerator(new FixedBiomeSource(bReg.getOrThrow(Biomes.FOREST)), ngs.getOrThrow(NoiseGeneratorSettings.AMPLIFIED)));
        context.register(KEY,stem);
    }

}
