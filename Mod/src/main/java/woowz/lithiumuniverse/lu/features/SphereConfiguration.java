package woowz.lithiumuniverse.lu.features;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.util.valueproviders.IntProvider;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;
import net.minecraft.world.level.levelgen.feature.stateproviders.RuleBasedBlockStateProvider;

public record SphereConfiguration(RuleBasedBlockStateProvider state, IntProvider Height, IntProvider Width, int Roughness) implements FeatureConfiguration {
        public static final Codec<SphereConfiguration> CODEC = RecordCodecBuilder.create((builder) -> {
            return builder.group(RuleBasedBlockStateProvider.CODEC.fieldOf("state").forGetter(SphereConfiguration::state),
                    IntProvider.codec(1,128).fieldOf("height").forGetter(SphereConfiguration::Height),
                    IntProvider.codec(1,128).fieldOf("width").forGetter(SphereConfiguration::Width),
                    Codec.intRange(0,100).fieldOf("roughness").forGetter(SphereConfiguration::Roughness)).apply(builder,SphereConfiguration::new);
        });

        public SphereConfiguration(RuleBasedBlockStateProvider state, IntProvider Height, IntProvider Width, int Roughness){
            this.state = state;
            this.Height = Height;
            this.Width = Width;
            this.Roughness = Roughness;
        }

        public RuleBasedBlockStateProvider state() {
            return this.state;
        }

        public IntProvider Height(){
            return this.Height;
        }

        public IntProvider Width(){
            return this.Width;
        }

        public int Roughness(){
            return this.Roughness;
        }
}
