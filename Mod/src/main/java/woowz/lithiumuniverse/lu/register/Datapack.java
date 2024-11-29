package woowz.lithiumuniverse.lu.register;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import woowz.lithiumuniverse.lu.S;
import woowz.lithiumuniverse.lu.biomes.Moon_Plains;
import woowz.lithiumuniverse.lu.dimensions.Moon;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class Datapack extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.BIOME, Moon_Plains::bootstrapBiome)
            .add(Registries.LEVEL_STEM, Moon::bootstrapStem);

    public Datapack(PackOutput output, CompletableFuture<HolderLookup.Provider> reg){
        super(output,reg,BUILDER, Set.of(S.ModID));
    }
}
