package woowz.lithiumuniverse.lu.mixin;

import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.dimension.DimensionType;
import org.joml.Vector3f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz.lithiumuniverse.lu.S;
import woowz.lithiumuniverse.lu.hack.Private;

@Mixin(LightTexture.class)
public class LightTextureMixin {
    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/renderer/LightTexture;updateLightTexture(F)V")
    private void updateLightTexture(float pPartialTicks, CallbackInfo info) {
        info.cancel();
        
        LightTexture LT = (LightTexture)((Object)this);
        
        Minecraft minecraft = Minecraft.getInstance();
        GameRenderer renderer = minecraft.gameRenderer;

        String dimension = minecraft.level.dimension().location().toString();

        boolean Grayscale = false;

        if(dimension.equals(S.ModID+":moon")){
            Grayscale = true;
        }
        
        if (Private.Get(LT,"updateLightTexture",Boolean.class)) {
            Private.Set(LT,"updateLightTexture",false);
            minecraft.getProfiler().push("lightTex");
            ClientLevel clientlevel = minecraft.level;
            if (clientlevel != null) {
                float darken = clientlevel.getSkyDarken(1.0F);
                float flash;
                if (clientlevel.getSkyFlashTime() > 0) {
                    flash = 1.0F;
                } else {
                    flash = darken * 0.95F + 0.05F;
                }

                float darkess_effect_scale = ((Double)minecraft.options.darknessEffectScale().get()).floatValue();
                float darkess_gamma = this.getDarknessGamma(pPartialTicks) * darkess_effect_scale;
                float darkess = this.calculateDarknessScale(minecraft.player, darkess_gamma, pPartialTicks) * darkess_effect_scale;
                float watervision = minecraft.player.getWaterVision();
                float additionlight;
                if (minecraft.player.hasEffect(MobEffects.NIGHT_VISION)) {
                    additionlight = GameRenderer.getNightVisionScale(minecraft.player, pPartialTicks);
                } else if (watervision > 0.0F && minecraft.player.hasEffect(MobEffects.CONDUIT_POWER)) {
                    additionlight = watervision;
                } else {
                    additionlight = 0.0F;
                }

                Vector3f vector3f = (new Vector3f(darken, darken, 1.0F)).lerp(new Vector3f(1.0F, 1.0F, 1.0F), 0.35F);
                float flicker = Private.Get(LT,"blockLightRedFlicker",Float.class) + 1.5F;
                Vector3f result = new Vector3f();

                for(int x = 0; x < 16; x++) {
                    for(int y = 0; y < 16; y++) {
                        float dimensionbrigtness_flash = LT.getBrightness(clientlevel.dimensionType(), x) * flash;
                        float dimensionbrigtness_flicker = LT.getBrightness(clientlevel.dimensionType(), y) * flicker;
                        float f10 = dimensionbrigtness_flicker * ((dimensionbrigtness_flicker * 0.6F + 0.4F) * 0.6F + 0.4F);
                        float f11 = dimensionbrigtness_flicker * (dimensionbrigtness_flicker * dimensionbrigtness_flicker * 0.6F + 0.4F);
                        result.set(dimensionbrigtness_flicker, f10, f11);
                        boolean flag = clientlevel.effects().forceBrightLightmap();
                        float f15;
                        Vector3f vector3f5;
                        if (flag) {
                            result.lerp(new Vector3f(0.99F, 1.12F, 1.0F), 0.25F);
                            clampColor(result);
                        } else {
                            Vector3f vector3f2 = (new Vector3f(vector3f)).mul(dimensionbrigtness_flash);
                            result.add(vector3f2);
                            result.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                            if (renderer.getDarkenWorldAmount(pPartialTicks) > 0.0F) {
                                f15 = renderer.getDarkenWorldAmount(pPartialTicks);
                                vector3f5 = (new Vector3f(result)).mul(0.7F, 0.6F, 0.6F);
                                result.lerp(vector3f5, f15);
                            }
                        }

                        clientlevel.effects().adjustLightmapColors(clientlevel, pPartialTicks, darken, flicker, dimensionbrigtness_flash, y, x, result);
                        float gamma;
                        if (additionlight > 0.0F) {
                            gamma = Math.max(result.x(), Math.max(result.y(), result.z()));
                            if (gamma < 1.0F) {
                                f15 = 1.0F / gamma;
                                vector3f5 = (new Vector3f(result)).mul(f15);
                                result.lerp(vector3f5, additionlight);
                            }
                        }

                        if (!flag) {
                            if (darkess > 0.0F) {
                                result.add(-darkess, -darkess, -darkess);
                            }

                            clampColor(result);
                        }

                        gamma = ((Double)minecraft.options.gamma().get()).floatValue();
                        Vector3f vector3f4 = new Vector3f(this.notGamma(result.x), this.notGamma(result.y), this.notGamma(result.z));
                        result.lerp(vector3f4, Math.max(0.0F, gamma - darkess_gamma));
                        result.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                        clampColor(result);
                        result.mul(255.0F);
                        int r = (int)result.x();
                        int g = (int)result.y();
                        int b = (int)result.z();
                        if(Grayscale){
                           g = r;
                           b = r;
                        }
                        Private.Get(LT,"lightPixels", NativeImage.class).setPixelRGBA(y, x, -16777216 | b << 16 | g << 8 | r);
                    }
                }

                Private.Get(LT,"lightTexture", DynamicTexture.class).upload();
                minecraft.getProfiler().pop();
            }
        }
    }

    private float getDarknessGamma(float pPartialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        MobEffectInstance mobeffectinstance = minecraft.player.getEffect(MobEffects.DARKNESS);
        return mobeffectinstance != null ? mobeffectinstance.getBlendFactor(minecraft.player, pPartialTick) : 0.0F;
    }

    private float calculateDarknessScale(LivingEntity pEntity, float pGamma, float pPartialTick) {
        float darken = 0.45F * pGamma;
        return Math.max(0.0F, Mth.cos(((float)pEntity.tickCount - pPartialTick) * 3.1415927F * 0.025F) * darken);
    }
    
    private static void clampColor(Vector3f pColor) {
        pColor.set(Mth.clamp(pColor.x, 0.0F, 1.0F), Mth.clamp(pColor.y, 0.0F, 1.0F), Mth.clamp(pColor.z, 0.0F, 1.0F));
    }

    private float notGamma(float pValue) {
        float darken = 1.0F - pValue;
        return 1.0F - darken * darken * darken * darken;
    }
}
