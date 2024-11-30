package woowz.lithiumuniverse.lu.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraftforge.common.util.BlockSnapshot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import woowz.lithiumuniverse.lu.check.PlanetInformation;

@Mixin(Level.class)
public class LevelMixin {
    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/world/level/Level;setBlock(Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/state/BlockState;II)Z")
    private void setBlock(BlockPos pPos, BlockState pState, int pFlags, int pRecursionLeft, CallbackInfoReturnable<Boolean> info) {
        info.cancel();

        Level L = (Level)((Object)this);

        boolean result = false;

        boolean EmptyWorldBelowBedrock = PlanetInformation.EmptyWorldBelowBedrock(L);
        boolean Change = true;
        if(!EmptyWorldBelowBedrock){
            if(pPos.getY()<=L.getMinBuildHeight()){
                Change = false;
            }
        }

        if(Change) {
            if (L.isOutsideBuildHeight(pPos)) {
                result = false;
            } else if (!L.isClientSide && L.isDebug()) {
                result = false;
            } else {
                LevelChunk levelchunk = L.getChunkAt(pPos);
                Block block = pState.getBlock();
                pPos = pPos.immutable();
                BlockSnapshot blockSnapshot = null;
                if (L.captureBlockSnapshots && !L.isClientSide) {
                    blockSnapshot = BlockSnapshot.create(L.dimension(), L, pPos, pFlags);
                    L.capturedBlockSnapshots.add(blockSnapshot);
                }

                BlockState old = L.getBlockState(pPos);
                old.getLightEmission(L, pPos);
                old.getLightBlock(L, pPos);
                BlockState blockstate = levelchunk.setBlockState(pPos, pState, (pFlags & 64) != 0);
                if (blockstate == null) {
                    if (blockSnapshot != null) {
                        L.capturedBlockSnapshots.remove(blockSnapshot);
                    }

                    result = false;
                } else {
                    L.getBlockState(pPos);
                    if (blockSnapshot == null) {
                        L.markAndNotifyBlock(pPos, levelchunk, blockstate, pState, pFlags, pRecursionLeft);
                    }

                    result = true;
                }
            }
        }else{
            result = false;
        }

        info.setReturnValue(result);
    }
}
