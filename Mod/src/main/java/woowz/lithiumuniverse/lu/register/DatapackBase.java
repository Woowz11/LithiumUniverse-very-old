package woowz.lithiumuniverse.lu.register;

import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import woowz.lithiumuniverse.lu.S;
import woowz.lithiumuniverse.lu.features.SphereConfiguration;
import woowz.lithiumuniverse.lu.features.SphereFeature;

import java.util.function.Supplier;

public class DatapackBase {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, S.ModID);

    public static <C extends FeatureConfiguration, F extends Feature<C>> void RegisterFeature(String ID, Supplier<F> feature) {
        RegistryObject<Feature<?>> Result = FEATURES.register(ID,feature);
    }

    public static void register(IEventBus bus){
        RegisterFeature("sphere",() -> new SphereFeature(SphereConfiguration.CODEC));

        FEATURES.register(bus);
    }
}
