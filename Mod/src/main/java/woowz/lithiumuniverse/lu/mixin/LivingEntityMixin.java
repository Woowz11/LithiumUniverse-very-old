package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lithiumuniverse.lu.check.PlanetInformation;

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
}
