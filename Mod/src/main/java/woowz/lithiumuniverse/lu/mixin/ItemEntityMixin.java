package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lithiumuniverse.lu.check.PlanetInformation;

@Mixin(ItemEntity.class)
public class ItemEntityMixin {
    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/entity/item/ItemEntity;getDefaultGravity()D")
    private void getDefaultGravity(CallbackInfoReturnable<Double> info) {
        info.cancel();
        info.setReturnValue(0.04 * PlanetInformation.GetGravityMultiply((ItemEntity)((Object)this)));
    }
}
