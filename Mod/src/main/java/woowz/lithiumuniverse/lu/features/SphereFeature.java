package woowz.lithiumuniverse.lu.features;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

public class SphereFeature extends Feature<SphereConfiguration> {
    public SphereFeature(Codec<SphereConfiguration> pCodec){
        super(pCodec);
    }

    public boolean place(FeaturePlaceContext<SphereConfiguration> context){
        SphereConfiguration config = context.config();
        WorldGenLevel level = context.level();
        RandomSource random = context.random();
        BlockPos center = context.origin();
        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();

        int height = config.Height().sample(random);
        int width = config.Width().sample(random);
        double rough = (double)config.Roughness()/100;

        for (int x = -width; x <= width; x++){
            for(int y = -height; y <= height; y++){
                for(int z = -width; z <= width; z++){
                    double insphere = Math.sqrt(x * x + y * y + z * z);
                    boolean place = false;
                    if(insphere < width && insphere < height){
                        place = true;
                    }else{
                        if(random.nextDouble()<rough){
                            if(insphere <= width && insphere <= height){
                                place = true;
                            }
                        }
                    }
                    if(place){
                        PlaceBlock(config,level,random,pos.set(center.getX()+x,center.getY()+y,center.getZ()+z));
                    }
                }
            }
        }

        return true;
    }

    private static void PlaceBlock(SphereConfiguration config, WorldGenLevel level, RandomSource random, BlockPos.MutableBlockPos pos){
        level.setBlock(pos,config.state().getState(level, random, pos), 2);
    }
}
