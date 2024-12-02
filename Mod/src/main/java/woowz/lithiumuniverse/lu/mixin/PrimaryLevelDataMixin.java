package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.world.level.storage.PrimaryLevelData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PrimaryLevelData.class)
public class PrimaryLevelDataMixin {
    @Inject(at = @At(value = "HEAD"), cancellable = true, remap = false, method = "hasConfirmedExperimentalWarning")
    private void hasConfirmedExperimentalWarning(CallbackInfoReturnable<Boolean> info) {
        info.cancel();
        info.setReturnValue(true);
    }
}
