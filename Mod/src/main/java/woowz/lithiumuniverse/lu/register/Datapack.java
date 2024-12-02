package woowz.lithiumuniverse.lu.register;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.dimension.LevelStem;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import woowz.lithiumuniverse.lu.S;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class Datapack extends DatapackBuiltinEntriesProvider {
    public static void RegisterBiome(BootstrapContext<Biome> context,String ID){
        context.register(ResourceKey.create(Registries.BIOME,     ResourceLocation.fromNamespaceAndPath(S.ModID,ID)),new Biome.BiomeBuilder().build());
    }
    public static void RegisterLevelStem(BootstrapContext<LevelStem> context,String ID){
        context.register(ResourceKey.create(Registries.LEVEL_STEM,ResourceLocation.fromNamespaceAndPath(S.ModID,ID)), new LevelStem(context.lookup(Registries.DIMENSION_TYPE).getOrThrow(ResourceKey.create(Registries.DIMENSION_TYPE,ResourceLocation.fromNamespaceAndPath(S.ModID,ID+"_type"))),null));
    }

    /*=================================================================*/
    
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.BIOME, (context) -> {
                RegisterBiome(context,"moon_plains");
            })
            .add(Registries.LEVEL_STEM, (context) -> {
                RegisterLevelStem(context,"moon");
            });

    /*=================================================================*/

    public Datapack(PackOutput output, CompletableFuture<HolderLookup.Provider> reg){
        super(output,reg,BUILDER, Set.of(S.ModID));
    }

}
