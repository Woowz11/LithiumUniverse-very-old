package woowz.lithiumuniverse.lu.check;

import com.google.common.collect.Iterables;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.animal.SnowGolem;
import net.minecraft.world.entity.animal.allay.Allay;
import net.minecraft.world.entity.animal.horse.SkeletonHorse;
import net.minecraft.world.entity.animal.horse.ZombieHorse;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.*;
import net.minecraft.world.entity.monster.breeze.Breeze;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public class MobInformation {
    /* Получить кол-во предметов у сущности */
    public static int GetItemsCountInInventory(LivingEntity entity , Item item){
        Iterable<net.minecraft.world.item.ItemStack> slots = entity.getAllSlots();
        if(entity instanceof Player){
            slots = Iterables.concat(slots,((Player) entity).getInventory().items);
        }
        int result = 0;
        for(ItemStack slotitem : slots){
            if(slotitem.is(item)){
                result += slotitem.getCount();
            }
        }
        return result;
    }

    /* Сущности нужен кислород? */
    public static boolean NeedOxygen(LivingEntity entity){
        boolean result = true;

        if(entity instanceof Slime){
            result = false;
        }
        if(entity instanceof Skeleton){
            result = false;
        }
        if(entity instanceof WitherSkeleton){
            result = false;
        }
        if(entity instanceof SkeletonHorse){
            result = false;
        }
        if(entity instanceof IronGolem){
            result = false;
        }
        if(entity instanceof SnowGolem){
            result = false;
        }
        if(entity instanceof Allay){
            result = false;
        }
        if(entity instanceof Breeze){
            result = false;
        }
        if(entity instanceof Stray){
            result = false;
        }
        if(entity instanceof Vex){
            result = false;
        }
        if(entity instanceof Warden){
            result = false;
        }
        if(entity instanceof Endermite){
            result = false;
        }
        if(entity instanceof EnderMan){
            result = false;
        }
        if(entity instanceof EnderDragon){
            result = false;
        }
        if(entity instanceof WitherBoss){
            result = false;
        }
        if(entity instanceof Shulker){
            result = false;
        }
        if(entity instanceof Bogged){
            result = false;
        }
        if(entity instanceof Zombie){
            result = false;
        }
        if(entity instanceof ZombifiedPiglin){
            result = false;
        }
        if(entity instanceof ZombieHorse){
            result = false;
        }
        if(entity instanceof ZombieVillager){
            result = false;
        }
        if(entity instanceof Husk){
            result = false;
        }
        if(entity instanceof Drowned){
            result = false;
        }
        if(entity instanceof Giant){
            result = false;
        }

        return result;
    }
}
