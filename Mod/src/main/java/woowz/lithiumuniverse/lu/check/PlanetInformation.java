package woowz.lithiumuniverse.lu.check;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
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

    /* Сила гравитации на планете */
    public static double GetGravityMultiply(Entity entity){
        double result = 1;
        String dimension = entity.level().dimension().location().toString();

        if(dimension.equals(S.ModID +":moon")){
            result = 0.16;
        }

        return result * Math.max(0,1-((Math.max(entity.getEyeY(),3000)-3000)/1000));
    }
}
