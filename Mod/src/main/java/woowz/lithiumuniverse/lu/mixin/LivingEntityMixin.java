package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.EntityTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lithiumuniverse.lu.check.PlanetInformation;
import woowz.lithiumuniverse.lu.hack.Private;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity {
    public LivingEntityMixin(EntityType<?> pEntityType, Level pLevel) {
        super(pEntityType,pLevel);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/LivingEntity;getDefaultGravity()D")
    private void getDefaultGravity(CallbackInfoReturnable<Double> info) {
        info.cancel();

        LivingEntity LE = (LivingEntity)((Object)this);

        info.setReturnValue(LE.getAttributeValue(Attributes.GRAVITY) * PlanetInformation.GetGravityMultiply(LE));
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/LivingEntity;causeFallDamage(FFLnet/minecraft/world/damagesource/DamageSource;)Z")
    private void causeFallDamage(float pFallDistance, float pMultiplier, DamageSource pSource, CallbackInfoReturnable<Boolean> info) {
        info.cancel();
        boolean result = false;
        LivingEntity LE = (LivingEntity)((Object)this);

        LivingFallEvent event = ForgeEventFactory.onLivingFall(LE, pFallDistance, pMultiplier);
        if (!event.isCanceled()) {
            pFallDistance = event.getDistance() * (float)PlanetInformation.GetGravityMultiply(LE);
            pMultiplier = event.getDamageMultiplier();
            boolean flag = super.causeFallDamage(pFallDistance, pMultiplier, pSource);
            int i = calculateFallDamage(pFallDistance, pMultiplier);
            if (i > 0) {
                this.playSound(getFallDamageSound(i), 1.0F, 1.0F);
                playBlockFallSound();
                this.hurt(pSource, (float)i);
                result = true;
            } else {
                result = flag;
            }
        }
        info.setReturnValue(result);
    }

    @Shadow
    int calculateFallDamage(float pFallDistance, float pDamageMultiplier) {
        return 0;
    }

    @Shadow
    private SoundEvent getFallDamageSound(int pHeight) {
        return null;
    }

    @Shadow
    void playBlockFallSound() {}
}
