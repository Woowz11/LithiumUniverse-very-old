package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.world.entity.item.FallingBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lithiumuniverse.lu.check.PlanetInformation;

@Mixin(FallingBlockEntity.class)
public class FallingBlockEntityMixin {
    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/item/FallingBlockEntity;getDefaultGravity()D")
    private void getDefaultGravity(CallbackInfoReturnable<Double> info) {
        info.cancel();

        FallingBlockEntity FBE = (FallingBlockEntity)((Object)this);

        info.setReturnValue(0.04 * PlanetInformation.GetGravityMultiply(FBE));
    }
}
