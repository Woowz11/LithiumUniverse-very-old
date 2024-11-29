package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseFireBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.portal.PortalShape;
import net.minecraftforge.event.ForgeEventFactory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz.lithiumuniverse.lu.check.PlanetInformation;

import java.util.Optional;

@Mixin(BaseFireBlock.class)
public class BaseFireBlockMixin extends Block {
    public BaseFireBlockMixin(Properties p_49795_) {
        super(p_49795_);
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/level/block/BaseFireBlock;onPlace(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;Z)V")
    private void onPlace(BlockState pState, Level pLevel, BlockPos pPos, BlockState pOldState, boolean pIsMoving, CallbackInfo info) {
        info.cancel();

        if (!pOldState.is(pState.getBlock())) {
            if (inPortalDimension(pLevel)) {
                Optional<PortalShape> optional = PortalShape.findEmptyPortalShape(pLevel, pPos, Direction.Axis.X);
                optional = ForgeEventFactory.onTrySpawnPortal(pLevel, pPos, optional);
                if (optional.isPresent()) {
                    ((PortalShape)optional.get()).createPortalBlocks();
                    return;
                }
            }

            if (!pState.canSurvive(pLevel, pPos) || !PlanetInformation.HasOxygen(pLevel)) {
                pLevel.removeBlock(pPos, false);
            }
        }

    }

    private static boolean inPortalDimension(Level pLevel) {
        return pLevel.dimension() == Level.OVERWORLD || pLevel.dimension() == Level.NETHER;
    }
}
