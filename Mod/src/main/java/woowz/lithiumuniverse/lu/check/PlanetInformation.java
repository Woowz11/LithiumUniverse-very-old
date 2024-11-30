package woowz.lithiumuniverse.lu.check;

import com.mojang.logging.LogUtils;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.dimension.DimensionType;
import woowz.lithiumuniverse.lu.S;

public class PlanetInformation {
    /* На планете есть кислород? */
    public static boolean HasOxygen(Level level){
        boolean result = true;
        String dimension = level.dimension().location().toString();

        if(dimension.equals(S.ModID +":moon")){
            result = false;
        }

        return result;
    }

    /* Мир пустой под бедроком */
    public static boolean EmptyWorldBelowBedrock(String dimension){
        return dimension.equals("minecraft:overworld")||dimension.equals("minecraft:the_end")||dimension.equals("minecraft:the_nether");
    }
    public static boolean EmptyWorldBelowBedrock(Level level){
        return EmptyWorldBelowBedrock(level.dimension().location().toString());
    }

    /* Сила гравитации на планете */
    public static double GetGravityMultiply(Entity entity){
        double result = 1;
        String dimension = entity.level().dimension().location().toString();

        if(dimension.equals(S.ModID +":moon")){
            result = 0.16;
        }

        if(!PlanetInformation.EmptyWorldBelowBedrock(entity.level())){
            if(entity.getY()<entity.level().getMinBuildHeight()){
                entity.setPos(entity.getX(),entity.level().getMinBuildHeight()+1.01,entity.getZ());
            }
        }
        return result * Math.max(0,1-((Math.max(entity.getEyeY(),3000)-3000)/1000));
    }
}
