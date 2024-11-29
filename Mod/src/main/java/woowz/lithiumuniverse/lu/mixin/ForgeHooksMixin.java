package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ForgeHooks;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.living.LivingBreatheEvent;
import net.minecraftforge.event.entity.living.LivingDrownEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz.lithiumuniverse.lu.check.MobInformation;
import woowz.lithiumuniverse.lu.check.PlanetInformation;

@Mixin(ForgeHooks.class)
public class ForgeHooksMixin {

    @Inject(at = @At(value = "HEAD"), cancellable = true, remap = false, method = "Lnet/minecraftforge/common/ForgeHooks;onLivingBreathe(Lnet/minecraft/world/entity/LivingEntity;II)V")
    private static void onLivingBreathe(LivingEntity entity, int consumeAirAmount, int refillAirAmount, CallbackInfo info) {
        info.cancel();

        boolean inVacuum = (entity.getEyeY() > 1500 || !PlanetInformation.HasOxygen(entity.level()));
        if(!MobInformation.NeedOxygen(entity)){
            inVacuum = false;
        }

        boolean isAir;
        boolean var10000;
        label90: {
            isAir = entity.getEyeInFluidType().isAir() || entity.level().getBlockState(BlockPos.containing(entity.getX(), entity.getEyeY(), entity.getZ())).is(Blocks.BUBBLE_COLUMN);
            if (entity.canDrownInFluidType(entity.getEyeInFluidType()) && !MobEffectUtil.hasWaterBreathing(entity)) {
                label87: {
                    if (entity instanceof Player) {
                        Player player = (Player)entity;
                        if (player.getAbilities().invulnerable) {
                            break label87;
                        }
                    }

                    var10000 = false;
                    break label90;
                }
            }

            var10000 = true;
        }

        boolean canBreathe = var10000;
        LivingBreatheEvent breatheEvent = ForgeEventFactory.onLivingBreathe(entity, isAir || canBreathe, consumeAirAmount, refillAirAmount, isAir);
        if (breatheEvent.canBreathe() && !inVacuum) {
            if (breatheEvent.canRefillAir()) {
                entity.setAirSupply(Math.min(entity.getAirSupply() + breatheEvent.getRefillAirAmount(), entity.getMaxAirSupply()));
            }
        } else {
            entity.setAirSupply(entity.getAirSupply() - breatheEvent.getConsumeAirAmount());
        }

        if (entity.getAirSupply() <= -20) {
            LivingDrownEvent drownEvent = ForgeEventFactory.onLivingDrown(entity, entity.getAirSupply() <= -20, 2.0F, 8);
            if (!drownEvent.isCanceled() && drownEvent.isDrowning()) {
                entity.setAirSupply(0);
                Vec3 vec3 = entity.getDeltaMovement();

                if(!inVacuum) {
                    for (int i = 0; i < drownEvent.getBubbleCount(); ++i) {
                        double d2 = entity.getRandom().nextDouble() - entity.getRandom().nextDouble();
                        double d3 = entity.getRandom().nextDouble() - entity.getRandom().nextDouble();
                        double d4 = entity.getRandom().nextDouble() - entity.getRandom().nextDouble();
                        entity.level().addParticle(ParticleTypes.BUBBLE, entity.getX() + d2, entity.getY() + d3, entity.getZ() + d4, vec3.x, vec3.y, vec3.z);
                    }
                }

                if (drownEvent.getDamageAmount() > 0.0F) {
                    entity.hurt(entity.damageSources().drown(), drownEvent.getDamageAmount());
                }
            }
        }

        if (!isAir && !entity.level().isClientSide && entity.isPassenger() && entity.getVehicle() != null && !entity.getVehicle().canBeRiddenUnderFluidType(entity.getEyeInFluidType(), entity)) {
            entity.stopRiding();
        }

    }
}
