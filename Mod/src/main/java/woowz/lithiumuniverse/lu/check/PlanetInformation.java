package woowz.lithiumuniverse.lu.check;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import woowz.lithiumuniverse.lu.S;
import woowz.lithiumuniverse.lu.register.MODItems;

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

        double MOON_GRAVITY = 0.16;

        if(dimension.equals(S.ModID +":moon")){
            result = MOON_GRAVITY;
        }

        if(entity instanceof LivingEntity) {
            double tothatgravity = 1;
            if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_MOON.get())>=1) {
                result = MOON_GRAVITY;
                tothatgravity = MOON_GRAVITY;
            } else if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE.get())>=1){
                result = 1;

            } else if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_EXTRA.get())>=1) {
                result = org.joml.Math.lerp(result,1,0.75);
            } else if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_MEDIUM.get())>=1) {
                result = org.joml.Math.lerp(result,1,0.5);
            } else if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_LITE.get())>=1) {
                result = org.joml.Math.lerp(result,1,0.25);
            }

            result *= MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_UP.get())+1;
            result /= MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_DOWN.get())+1;

            if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_EXTRA.get())>=1) {
                result = org.joml.Math.lerp(result,tothatgravity,0.25);
            } else if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_MEDIUM.get())>=1) {
                result = org.joml.Math.lerp(result,tothatgravity,0.075);
            } else if (MobInformation.GetItemsCountInInventory((LivingEntity)entity, MODItems.GRAVITY_MODULE_LITE.get())>=1) {
                result = org.joml.Math.lerp(result,tothatgravity,0.005);
            }
        }

        if(!PlanetInformation.EmptyWorldBelowBedrock(entity.level())){
            if(entity.getY()<entity.level().getMinBuildHeight()){
                entity.setPos(entity.getX(),entity.level().getMinBuildHeight()+1.01,entity.getZ());
            }
        }
        return result * Math.max(0,1-((Math.max(entity.getEyeY(),3000)-3000)/1000));
    }
}
