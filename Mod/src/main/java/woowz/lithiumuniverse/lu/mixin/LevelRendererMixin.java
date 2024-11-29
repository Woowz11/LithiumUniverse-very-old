package woowz.lithiumuniverse.lu.mixin;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Camera;
import net.minecraft.client.CloudStatus;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.material.FogType;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import woowz.lithiumuniverse.lu.S;
import woowz.lithiumuniverse.lu.hack.Private;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {
    /*==============================================================*/

    private static final ResourceLocation PLANET_SUN = ResourceLocation.withDefaultNamespace("textures/environment/sun.png");
    private static final ResourceLocation PLANET_EARTH = ResourceLocation.fromNamespaceAndPath(S.ModID,"textures/environment/planets/earth.png");
    private static final ResourceLocation PLANET_MOON = ResourceLocation.withDefaultNamespace("textures/environment/moon_phases.png");

    private static final ResourceLocation SKYBOX_END = ResourceLocation.withDefaultNamespace("textures/environment/end_sky.png");

    /*==============================================================*/



    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/renderer/LevelRenderer;renderSky(Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FLnet/minecraft/client/Camera;ZLjava/lang/Runnable;)V")
    private void renderSky(Matrix4f pFrustumMatrix, Matrix4f pProjectionMatrix, float pPartialTick, Camera pCamera, boolean pIsFoggy, Runnable pSkyFogSetup, CallbackInfo info) {
        info.cancel();
        LevelRenderer LR = (LevelRenderer)((Object)this);

        ClientLevel level = Private.Get(LR,"level", ClientLevel.class);
        int ticks = Private.Get(LR,"ticks",Integer.class);
        Minecraft minecraft = Minecraft.getInstance();
        VertexBuffer skyBuffer = Private.Get(LR,"skyBuffer",VertexBuffer.class);
        VertexBuffer starBuffer = Private.Get(LR,"starBuffer",VertexBuffer.class);
        VertexBuffer darkBuffer = Private.Get(LR,"darkBuffer",VertexBuffer.class);

        String dimension = minecraft.level.dimension().location().toString();

        ResourceLocation SUN = PLANET_SUN;
        ResourceLocation MOON = PLANET_MOON;
        boolean IGNORE_FOG = false;

        if(dimension.equals(S.ModID+":moon")){
            SUN = PLANET_EARTH;
            MOON = null;
            IGNORE_FOG = true;
        }

        if (!level.effects().renderSky(level, ticks, pPartialTick, pCamera, pFrustumMatrix, pIsFoggy, pSkyFogSetup)) {
            pSkyFogSetup.run();
            if (!pIsFoggy) {
                FogType fogtype = pCamera.getFluidInCamera();
                if (fogtype != FogType.POWDER_SNOW && fogtype != FogType.LAVA && !this.doesMobEffectBlockSky(pCamera)) {
                    PoseStack posestack = new PoseStack();
                    posestack.mulPose(pFrustumMatrix);
                    if (minecraft.level.effects().skyType() == DimensionSpecialEffects.SkyType.END) {
                        this.renderEndSky(posestack);
                    } else if (minecraft.level.effects().skyType() == DimensionSpecialEffects.SkyType.NORMAL) {

                        Vec3 skycolor = level.getSkyColor(minecraft.gameRenderer.getMainCamera().getPosition(), pPartialTick);
                        float r = (float)skycolor.x;
                        float g = (float)skycolor.y;
                        float b = (float)skycolor.z;

                        float spaceheight = 1-Math.max(((float)minecraft.player.getEyePosition(pPartialTick).y - 1000) / 1000,0);
                        r *= spaceheight;
                        g *= spaceheight;
                        b *= spaceheight;

                        FogRenderer.levelFogColor();
                        Tesselator tesselator = Tesselator.getInstance();
                        RenderSystem.depthMask(false);
                        RenderSystem.setShaderColor(r, g, b, 1.0F);
                        ShaderInstance shaderinstance = RenderSystem.getShader();
                        skyBuffer.bind();
                        skyBuffer.drawWithShader(posestack.last().pose(), pProjectionMatrix, shaderinstance);
                        VertexBuffer.unbind();
                        RenderSystem.enableBlend();
                        float[] afloat = level.effects().getSunriseColor(level.getTimeOfDay(pPartialTick), pPartialTick);
                        float f11;
                        float f12;
                        float f7;
                        float f8;
                        float f9;

                        if (afloat != null) {
                            RenderSystem.setShader(GameRenderer::getPositionColorShader);
                            RenderSystem.setShaderColor(1.0F * spaceheight, 1.0F * spaceheight, 1.0F * spaceheight, 1.0F);
                            posestack.pushPose();
                            posestack.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
                            f11 = Mth.sin(level.getSunAngle(pPartialTick)) < 0.0F ? 180.0F : 0.0F;
                            posestack.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(f11));
                            posestack.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(90.0F));
                            float f4 = afloat[0];
                            f12 = afloat[1];
                            float f6 = afloat[2];
                            Matrix4f matrix4f = posestack.last().pose();
                            BufferBuilder bufferbuilder = tesselator.begin(VertexFormat.Mode.TRIANGLE_FAN, DefaultVertexFormat.POSITION_COLOR);
                            bufferbuilder.addVertex(matrix4f, 0.0F, 100.0F, 0.0F).setColor(f4, f12, f6, afloat[3]);
                            int i = 1;

                            for(int j = 0; j <= 16; ++j) {
                                f7 = (float)j * 6.2831855F / 16.0F;
                                f8 = Mth.sin(f7);
                                f9 = Mth.cos(f7);
                                bufferbuilder.addVertex(matrix4f, f8 * 120.0F, f9 * 120.0F, -f9 * 40.0F * afloat[3]).setColor(afloat[0], afloat[1], afloat[2], 0.0F);
                            }

                            BufferUploader.drawWithShader(bufferbuilder.buildOrThrow());
                            posestack.popPose();
                        }

                        RenderSystem.blendFuncSeparate(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
                        posestack.pushPose();
                        f11 = 1.0F - level.getRainLevel(pPartialTick);
                        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, f11);
                        posestack.mulPose(com.mojang.math.Axis.YP.rotationDegrees(-90.0F));
                        posestack.mulPose(com.mojang.math.Axis.XP.rotationDegrees(level.getTimeOfDay(pPartialTick) * 360.0F));
                        Matrix4f matrix4f1 = posestack.last().pose();

                        BufferBuilder bufferbuilder1 = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
                        RenderSystem.setShader(GameRenderer::getPositionTexShader);

                        if(SUN!=null) {
                            f12 = 30.0F;
                            RenderSystem.setShaderTexture(0, SUN);
                            bufferbuilder1.addVertex(matrix4f1, -f12, 100.0F, -f12).setUv(0.0F, 0.0F);
                            bufferbuilder1.addVertex(matrix4f1, f12, 100.0F, -f12).setUv(1.0F, 0.0F);
                            bufferbuilder1.addVertex(matrix4f1, f12, 100.0F, f12).setUv(1.0F, 1.0F);
                            bufferbuilder1.addVertex(matrix4f1, -f12, 100.0F, f12).setUv(0.0F, 1.0F);
                            BufferUploader.drawWithShader(bufferbuilder1.buildOrThrow());
                        }

                        if(MOON!=null) {
                            f12 = 20.0F;
                            RenderSystem.setShaderTexture(0, MOON);
                            int k = level.getMoonPhase();
                            int l = k % 4;
                            int i1 = k / 4 % 2;
                            float f13 = (float) (l + 0) / 4.0F;
                            f7 = (float) (i1 + 0) / 2.0F;
                            f8 = (float) (l + 1) / 4.0F;
                            f9 = (float) (i1 + 1) / 2.0F;
                            bufferbuilder1 = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
                            bufferbuilder1.addVertex(matrix4f1, -f12, -100.0F, f12).setUv(f8, f9);
                            bufferbuilder1.addVertex(matrix4f1, f12, -100.0F, f12).setUv(f13, f9);
                            bufferbuilder1.addVertex(matrix4f1, f12, -100.0F, -f12).setUv(f13, f7);
                            bufferbuilder1.addVertex(matrix4f1, -f12, -100.0F, -f12).setUv(f8, f7);
                            BufferUploader.drawWithShader(bufferbuilder1.buildOrThrow());
                        }

                        float f10 = level.getStarBrightness(pPartialTick) * f11;
                        if (f10 > 0.0F) {
                            RenderSystem.setShaderColor(f10, f10, f10, f10);
                            FogRenderer.setupNoFog();
                            starBuffer.bind();
                            starBuffer.drawWithShader(posestack.last().pose(), pProjectionMatrix, GameRenderer.getPositionShader());
                            VertexBuffer.unbind();
                            pSkyFogSetup.run();
                        }

                        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderSystem.disableBlend();
                        RenderSystem.defaultBlendFunc();
                        posestack.popPose();
                        double minheight = minecraft.player.getEyePosition(pPartialTick).y - level.getLevelData().getHorizonHeight(level);
                        RenderSystem.setShaderColor(0.0F, 0.0F, 0.0F, 1);
                        if (minheight < 0.0) {
                            posestack.pushPose();
                            posestack.translate(0.0F, 12.0F, 0.0F);
                            darkBuffer.bind();
                            darkBuffer.drawWithShader(posestack.last().pose(), pProjectionMatrix, shaderinstance);
                            VertexBuffer.unbind();
                            posestack.popPose();
                        }

                        RenderSystem.setShaderColor(1.0F, 1.0F, 1.0F, 1.0F);
                        RenderSystem.depthMask(true);
                    }
                }
            }

        }
    }

    @Inject(at = @At(value = "HEAD"), cancellable = true, method = "Lnet/minecraft/client/renderer/LevelRenderer;renderClouds(Lcom/mojang/blaze3d/vertex/PoseStack;Lorg/joml/Matrix4f;Lorg/joml/Matrix4f;FDDD)V")
    private void renderClouds(PoseStack pPoseStack, Matrix4f pFrustumMatrix, Matrix4f pProjectionMatrix, float pPartialTick, double pCamX, double pCamY, double pCamZ, CallbackInfo info) {
        info.cancel();

        LevelRenderer LR = (LevelRenderer)((Object)this);

        ClientLevel level = Private.Get(LR,"level", ClientLevel.class);
        int ticks = Private.Get(LR,"ticks",Integer.class);
        Minecraft minecraft = Minecraft.getInstance();

        int prevCloudX = Private.Get(LR,"prevCloudX",Integer.class);
        int prevCloudY = Private.Get(LR,"prevCloudY",Integer.class);
        int prevCloudZ = Private.Get(LR,"prevCloudZ",Integer.class);
        CloudStatus prevCloudsType = Private.Get(LR,"prevCloudsType",CloudStatus.class);
        Vec3 prevCloudColor = Private.Get(LR,"prevCloudColor",Vec3.class);

        if (!level.effects().renderClouds(level, ticks, pPartialTick, pPoseStack, pCamX, pCamY, pCamZ, pFrustumMatrix)) {

            String dimension = minecraft.level.dimension().location().toString();

            boolean RENDER_CLOUDS = (!dimension.equals(S.ModID+":moon"));

                float f = level.effects().getCloudHeight();
                if (!Float.isNaN(f)) {
                    float f1 = 12.0F;
                    float f2 = 4.0F;
                    double d0 = 2.0E-4;
                    double d1 = (double) (((float) ticks + pPartialTick) * 0.03F);
                    double d2 = (pCamX + d1) / 12.0;
                    double d3 = (double) (f - (float) pCamY + 0.33F);
                    double d4 = pCamZ / 12.0 + 0.33000001311302185;
                    d2 -= (double) (Mth.floor(d2 / 2048.0) * 2048);
                    d4 -= (double) (Mth.floor(d4 / 2048.0) * 2048);
                    float f3 = (float) (d2 - (double) Mth.floor(d2));
                    float f4 = (float) (d3 / 4.0 - (double) Mth.floor(d3 / 4.0)) * 4.0F;
                    float f5 = (float) (d4 - (double) Mth.floor(d4));
                    Vec3 cloudColor = level.getCloudColor(pPartialTick);
                    int x = (int) Math.floor(d2);
                    int y = (int) Math.floor(d3 / 4.0);
                    int z = (int) Math.floor(d4);
                    if (x != prevCloudX || y != prevCloudY || z != prevCloudZ || minecraft.options.getCloudsType() != prevCloudsType || prevCloudColor.distanceToSqr(cloudColor) > 2.0E-4) {
                        Private.Set(LR, "prevCloudX", x);
                        prevCloudX = x;
                        Private.Set(LR, "prevCloudY", y);
                        prevCloudY = y;
                        Private.Set(LR, "prevCloudZ", z);
                        prevCloudZ = z;
                        Private.Set(LR, "prevCloudColor", cloudColor);
                        prevCloudColor = cloudColor;
                        Private.Set(LR, "prevCloudsType", minecraft.options.getCloudsType());
                        prevCloudsType = minecraft.options.getCloudsType();
                        Private.Set(LR, "generateClouds", true);
                    }

                    if (Private.Get(LR,"generateClouds",Boolean.class)) {
                        Private.Set(LR, "generateClouds", false);
                        if (Private.Get(LR,"cloudBuffer",VertexBuffer.class) != null) {
                            Private.Get(LR,"cloudBuffer",VertexBuffer.class).close();
                        }

                        Private.Set(LR, "cloudBuffer", new VertexBuffer(VertexBuffer.Usage.STATIC));
                        Private.Get(LR,"cloudBuffer",VertexBuffer.class).bind();
                        Private.Get(LR,"cloudBuffer",VertexBuffer.class).upload(this.buildClouds(Tesselator.getInstance(), d2, d3, d4, cloudColor, LR));
                        VertexBuffer.unbind();
                    }

                    FogRenderer.levelFogColor();
                    pPoseStack.pushPose();
                    pPoseStack.mulPose(pFrustumMatrix);
                    pPoseStack.scale(12.0F, 1.0F, 12.0F);
                    pPoseStack.translate(-f3, f4, -f5);
                    if (Private.Get(LR,"cloudBuffer",VertexBuffer.class) != null) {
                        Private.Get(LR,"cloudBuffer",VertexBuffer.class).bind();
                        int bumpclouds = prevCloudsType == CloudStatus.FANCY ? 0 : 1;

                        if(RENDER_CLOUDS) {
                            for (int i1 = bumpclouds; i1 < 2; ++i1) {
                                RenderType rendertype = i1 == 0 ? RenderType.cloudsDepthOnly() : RenderType.clouds();
                                rendertype.setupRenderState();
                                ShaderInstance shaderinstance = RenderSystem.getShader();
                                Private.Get(LR,"cloudBuffer",VertexBuffer.class).drawWithShader(pPoseStack.last().pose(), pProjectionMatrix, shaderinstance);
                                rendertype.clearRenderState();
                            }
                        }

                        VertexBuffer.unbind();
                    }

                    pPoseStack.popPose();
                }

        }
    }

    private MeshData buildClouds(Tesselator pTesselator, double pX, double pY, double pZ, Vec3 pCloudColor, LevelRenderer LR) {
        float f = 4.0F;
        float f1 = 0.00390625F;
        int i = 1;
        int j = 1;
        float f2 = 9.765625E-4F;
        float f3 = (float)Mth.floor(pX) * 0.00390625F;
        float f4 = (float)Mth.floor(pZ) * 0.00390625F;
        float f5 = (float)pCloudColor.x;
        float f6 = (float)pCloudColor.y;
        float f7 = (float)pCloudColor.z;
        float f8 = f5 * 0.9F;
        float f9 = f6 * 0.9F;
        float f10 = f7 * 0.9F;
        float f11 = f5 * 0.7F;
        float f12 = f6 * 0.7F;
        float f13 = f7 * 0.7F;
        float f14 = f5 * 0.8F;
        float f15 = f6 * 0.8F;
        float f16 = f7 * 0.8F;
        BufferBuilder bufferbuilder = pTesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR_NORMAL);
        float f17 = (float)Math.floor(pY / 4.0) * 4.0F;
        if (Private.Get(LR,"prevCloudsType",CloudStatus.class) == CloudStatus.FANCY) {
            for(int k = -3; k <= 4; ++k) {
                for(int l = -3; l <= 4; ++l) {
                    float f18 = (float)(k * 8);
                    float f19 = (float)(l * 8);
                    if (f17 > -5.0F) {
                        bufferbuilder.addVertex(f18 + 0.0F, f17 + 0.0F, f19 + 8.0F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f11, f12, f13, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                        bufferbuilder.addVertex(f18 + 8.0F, f17 + 0.0F, f19 + 8.0F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f11, f12, f13, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                        bufferbuilder.addVertex(f18 + 8.0F, f17 + 0.0F, f19 + 0.0F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f11, f12, f13, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                        bufferbuilder.addVertex(f18 + 0.0F, f17 + 0.0F, f19 + 0.0F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f11, f12, f13, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                    }

                    if (f17 <= 5.0F) {
                        bufferbuilder.addVertex(f18 + 0.0F, f17 + 4.0F - 9.765625E-4F, f19 + 8.0F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, 1.0F, 0.0F);
                        bufferbuilder.addVertex(f18 + 8.0F, f17 + 4.0F - 9.765625E-4F, f19 + 8.0F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, 1.0F, 0.0F);
                        bufferbuilder.addVertex(f18 + 8.0F, f17 + 4.0F - 9.765625E-4F, f19 + 0.0F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, 1.0F, 0.0F);
                        bufferbuilder.addVertex(f18 + 0.0F, f17 + 4.0F - 9.765625E-4F, f19 + 0.0F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, 1.0F, 0.0F);
                    }

                    int l2;
                    if (k > -1) {
                        for(l2 = 0; l2 < 8; ++l2) {
                            bufferbuilder.addVertex(f18 + (float)l2 + 0.0F, f17 + 0.0F, f19 + 8.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(-1.0F, 0.0F, 0.0F);
                            bufferbuilder.addVertex(f18 + (float)l2 + 0.0F, f17 + 4.0F, f19 + 8.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(-1.0F, 0.0F, 0.0F);
                            bufferbuilder.addVertex(f18 + (float)l2 + 0.0F, f17 + 4.0F, f19 + 0.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(-1.0F, 0.0F, 0.0F);
                            bufferbuilder.addVertex(f18 + (float)l2 + 0.0F, f17 + 0.0F, f19 + 0.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(-1.0F, 0.0F, 0.0F);
                        }
                    }

                    if (k <= 1) {
                        for(l2 = 0; l2 < 8; ++l2) {
                            bufferbuilder.addVertex(f18 + (float)l2 + 1.0F - 9.765625E-4F, f17 + 0.0F, f19 + 8.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(1.0F, 0.0F, 0.0F);
                            bufferbuilder.addVertex(f18 + (float)l2 + 1.0F - 9.765625E-4F, f17 + 4.0F, f19 + 8.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 8.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(1.0F, 0.0F, 0.0F);
                            bufferbuilder.addVertex(f18 + (float)l2 + 1.0F - 9.765625E-4F, f17 + 4.0F, f19 + 0.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(1.0F, 0.0F, 0.0F);
                            bufferbuilder.addVertex(f18 + (float)l2 + 1.0F - 9.765625E-4F, f17 + 0.0F, f19 + 0.0F).setUv((f18 + (float)l2 + 0.5F) * 0.00390625F + f3, (f19 + 0.0F) * 0.00390625F + f4).setColor(f8, f9, f10, 0.8F).setNormal(1.0F, 0.0F, 0.0F);
                        }
                    }

                    if (l > -1) {
                        for(l2 = 0; l2 < 8; ++l2) {
                            bufferbuilder.addVertex(f18 + 0.0F, f17 + 4.0F, f19 + (float)l2 + 0.0F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, -1.0F);
                            bufferbuilder.addVertex(f18 + 8.0F, f17 + 4.0F, f19 + (float)l2 + 0.0F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, -1.0F);
                            bufferbuilder.addVertex(f18 + 8.0F, f17 + 0.0F, f19 + (float)l2 + 0.0F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, -1.0F);
                            bufferbuilder.addVertex(f18 + 0.0F, f17 + 0.0F, f19 + (float)l2 + 0.0F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, -1.0F);
                        }
                    }

                    if (l <= 1) {
                        for(l2 = 0; l2 < 8; ++l2) {
                            bufferbuilder.addVertex(f18 + 0.0F, f17 + 4.0F, f19 + (float)l2 + 1.0F - 9.765625E-4F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, 1.0F);
                            bufferbuilder.addVertex(f18 + 8.0F, f17 + 4.0F, f19 + (float)l2 + 1.0F - 9.765625E-4F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, 1.0F);
                            bufferbuilder.addVertex(f18 + 8.0F, f17 + 0.0F, f19 + (float)l2 + 1.0F - 9.765625E-4F).setUv((f18 + 8.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, 1.0F);
                            bufferbuilder.addVertex(f18 + 0.0F, f17 + 0.0F, f19 + (float)l2 + 1.0F - 9.765625E-4F).setUv((f18 + 0.0F) * 0.00390625F + f3, (f19 + (float)l2 + 0.5F) * 0.00390625F + f4).setColor(f14, f15, f16, 0.8F).setNormal(0.0F, 0.0F, 1.0F);
                        }
                    }
                }
            }
        } else {
            int j1 = 1;
            int k1 = 1;

            for(int l1 = -32; l1 < 32; l1 += 32) {
                for(int i2 = -32; i2 < 32; i2 += 32) {
                    bufferbuilder.addVertex((float)(l1 + 0), f17, (float)(i2 + 32)).setUv((float)(l1 + 0) * 0.00390625F + f3, (float)(i2 + 32) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                    bufferbuilder.addVertex((float)(l1 + 32), f17, (float)(i2 + 32)).setUv((float)(l1 + 32) * 0.00390625F + f3, (float)(i2 + 32) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                    bufferbuilder.addVertex((float)(l1 + 32), f17, (float)(i2 + 0)).setUv((float)(l1 + 32) * 0.00390625F + f3, (float)(i2 + 0) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                    bufferbuilder.addVertex((float)(l1 + 0), f17, (float)(i2 + 0)).setUv((float)(l1 + 0) * 0.00390625F + f3, (float)(i2 + 0) * 0.00390625F + f4).setColor(f5, f6, f7, 0.8F).setNormal(0.0F, -1.0F, 0.0F);
                }
            }
        }

        return bufferbuilder.buildOrThrow();
    }

    private void renderEndSky(PoseStack pPoseStack) {
        RenderSystem.enableBlend();
        RenderSystem.depthMask(false);
        RenderSystem.setShader(GameRenderer::getPositionTexColorShader);
        RenderSystem.setShaderTexture(0, SKYBOX_END);
        Tesselator tesselator = Tesselator.getInstance();

        for(int i = 0; i < 6; ++i) {
            pPoseStack.pushPose();
            if (i == 1) {
                pPoseStack.mulPose(com.mojang.math.Axis.XP.rotationDegrees(90.0F));
            }

            if (i == 2) {
                pPoseStack.mulPose(com.mojang.math.Axis.XP.rotationDegrees(-90.0F));
            }

            if (i == 3) {
                pPoseStack.mulPose(com.mojang.math.Axis.XP.rotationDegrees(180.0F));
            }

            if (i == 4) {
                pPoseStack.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(90.0F));
            }

            if (i == 5) {
                pPoseStack.mulPose(com.mojang.math.Axis.ZP.rotationDegrees(-90.0F));
            }

            Matrix4f matrix4f = pPoseStack.last().pose();
            BufferBuilder bufferbuilder = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX_COLOR);
            bufferbuilder.addVertex(matrix4f, -100.0F, -100.0F, -100.0F).setUv(0.0F, 0.0F).setColor(-14145496);
            bufferbuilder.addVertex(matrix4f, -100.0F, -100.0F, 100.0F).setUv(0.0F, 16.0F).setColor(-14145496);
            bufferbuilder.addVertex(matrix4f, 100.0F, -100.0F, 100.0F).setUv(16.0F, 16.0F).setColor(-14145496);
            bufferbuilder.addVertex(matrix4f, 100.0F, -100.0F, -100.0F).setUv(16.0F, 0.0F).setColor(-14145496);
            BufferUploader.drawWithShader(bufferbuilder.buildOrThrow());
            pPoseStack.popPose();
        }

        RenderSystem.depthMask(true);
        RenderSystem.disableBlend();
    }

    private boolean doesMobEffectBlockSky(Camera pCamera) {
        Entity var3 = pCamera.getEntity();
        boolean var10000;
        if (var3 instanceof LivingEntity livingentity) {
            var10000 = livingentity.hasEffect(MobEffects.BLINDNESS) || livingentity.hasEffect(MobEffects.DARKNESS);
        } else {
            var10000 = false;
        }

        return var10000;
    }
}
