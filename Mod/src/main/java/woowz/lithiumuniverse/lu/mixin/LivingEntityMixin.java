package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lithiumuniverse.lu.check.PlanetInformation;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/LivingEntity;getDefaultGravity()D")
    private void getDefaultGravity(CallbackInfoReturnable<Double> info) {
        info.cancel();

        LivingEntity LE = (LivingEntity)((Object)this);

        info.setReturnValue(LE.getAttributeValue(Attributes.GRAVITY) * PlanetInformation.GetGravityMultiply(LE));
    }
}
