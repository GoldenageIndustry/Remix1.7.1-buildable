package me.remix.util;


import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import java.awt.Color;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.MathHelper;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.Vec3;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.Display;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.GLU;

public final class RenderUtils {
   private static final Minecraft MC = Minecraft.getMinecraft();
   private static final Random RANDOM = new Random();
   private static final FloatBuffer colorBuffer = BufferUtils.createFloatBuffer(3);
   private static final IntBuffer intBuffer = BufferUtils.createIntBuffer(16);
   private static final FloatBuffer modelViewBuffer = BufferUtils.createFloatBuffer(16);
   private static final FloatBuffer projectionBuffer = BufferUtils.createFloatBuffer(16);
   private static final Map<String, ResourceLocation> textureCache = new HashMap<>();

   public static int getTeamColor(EntityLivingBase iC) {
      int var2 = 16777215;
      ScorePlayerTeam var3 = (ScorePlayerTeam)iC.getTeam();
      String var1;
      if (var3 != null && (var1 = FontRenderer.getFormatFromString(var3.getColorPrefix())).length() >= 2) {
         var2 = MC.fontRendererObj.getColorCode(var1.charAt(1));
      }

      return var2;
   }

   public static void drawCross(double double1, double double2, int integer) {
      pushRenderState();
      setColorRGBA(integer);
      enableLineSmoothing();
      GL11.glLineWidth(2.0F);
      GL11.glBegin(3);
      GL11.glVertex2d(double1 + 1.0, double2 + 1.0);
      GL11.glVertex2d(double1 + 6.5, double2 + 6.5);
      GL11.glEnd();
      GL11.glLineWidth(2.0F);
      GL11.glBegin(3);
      GL11.glVertex2d(double1 + 6.5, double2 + 1.0);
      GL11.glVertex2d(double1 + 1.0, double2 + 6.5);
      GL11.glEnd();
      disableLineSmoothing();
      popRenderState();
   }

   public static void drawRoundedRect(float float1, float float2, float float3, float float4, float float5, int integer) {
      byte var7 = 18;
      Stopwatch.getHistory();
      float var8 = 90.0F / var7;
      float var9 = (integer >> 24 & 0xFF) / 255.0F;
      float var10 = (integer >> 16 & 0xFF) / 255.0F;
      float var11 = (integer >> 8 & 0xFF) / 255.0F;
      float var12 = (integer & 0xFF) / 255.0F;
      GL11.glDisable(2884);
      GL11.glDisable(3553);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      OpenGlHelper.glBlendFunc(770, 771, 1, 0);
      GlStateManager.color(var10, var11, var12, var9);
      GL11.glBegin(5);
      GL11.glVertex2f(float1 + float5, float4);
      GL11.glVertex2f(float1 + float5, float4 - float5);
      GL11.glVertex2f(float3 - float5, float4);
      GL11.glVertex2f(float3 - float5, float4 - float5);
      GL11.glEnd();
      GL11.glBegin(5);
      GL11.glVertex2f(float1, float4 - float5);
      GL11.glVertex2f(float1, float2);
      GL11.glVertex2f(float3, float4 - float5);
      GL11.glVertex2f(float3, float2);
      GL11.glEnd();
      float var13 = float1 + float5;
      float var14 = float4 - float5;
      GL11.glBegin(6);
      GL11.glVertex2f(var13, var14);

      for (int var15 = 0; var15 <= var7; var15++) {
         float var16 = var15 * var8;
         GL11.glVertex2f((float)(var13 - float5 * Math.cos(Math.toRadians(var16))), (float)(var14 + float5 * Math.sin(Math.toRadians(var16))));
      }

      GL11.glEnd();
      GL11.glBegin(6);
      var13 = float3 - float5;
      var14 = float4 - float5;
      GL11.glVertex2f(var13, var14);

      for (int var19 = 0; var19 <= var7; var19++) {
         float var20 = var19 * var8;
         GL11.glVertex2f((float)(var13 + float5 * Math.cos(Math.toRadians(var20))), (float)(var14 + float5 * Math.sin(Math.toRadians(var20))));
      }

      GL11.glEnd();
      GlStateManager.enableCull();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
      Gui.drawRect(0.0, 0.0, 0.0, 0.0, 0);
   }

   public static void drawScaledTexture(ResourceLocation vv, float float2, float float3, float float4, float float5) {
      drawScaledTexture(vv, float2, float3, float4, float5, 1.0F);
   }

   public static void pushRenderState() {
      GL11.glPushMatrix();
      GL11.glDisable(2929);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
   }

   public static void drawRoundedRectFilled(double double1, double double2, double double3, double double4, double double5, int integer) {
      Gui.drawRect(double1 + double5, double2, double3 - double5, double2 + double5, integer);
      Gui.drawRect(double1, double2, double1 + double5, double4, integer);
      Gui.drawRect(double3 - double5, double2, double3, double4, integer);
      Gui.drawRect(double1 + double5, double4 - double5, double3 - double5, double4, integer);
   }

   public static void drawRoundedRectWithSegments(double double1, double double2, double double3, double double4, double double5, int integer6, int integer7) {
      Gui.drawRect(double1 + double5, double2 + double5, double3 - double5, double4 - double5, integer6);
      drawRoundedRectFilled(double1, double2, double3, double4, double5, integer7);
   }

   public static void drawRoundedRect2D(double double1, double double2, double double3, double double4, double double5, int integer) {
      Stopwatch.getHistory();
      float var12 = (integer >> 24 & 0xFF) / 255.0F;
      float var13 = (integer >> 16 & 0xFF) / 255.0F;
      float var14 = (integer >> 8 & 0xFF) / 255.0F;
      float var15 = (integer & 0xFF) / 255.0F;
      GL11.glPushAttrib(0);
      GL11.glDisable(3553);
      GL11.glColor4f(var13, var14, var15, var12);
      GL11.glEnable(2848);
      GL11.glBegin(9);

      for (int var16 = 0; var16 <= 90; var16 += 3) {
         GL11.glVertex2d(
            double1 + double5 + MathHelper.sin((float)(var16 * 3.141592653589793 / 180.0)) * (double5 * -1.0),
            double2 + double5 + MathHelper.cos((float)(var16 * 3.141592653589793 / 180.0)) * (double5 * -1.0)
         );
      }

      for (int var17 = 90; var17 <= 180; var17 += 3) {
         GL11.glVertex2d(
            double1 + double5 + MathHelper.sin((float)(var17 * 3.141592653589793 / 180.0)) * (double5 * -1.0),
            double4 - double5 + MathHelper.cos((float)(var17 * 3.141592653589793 / 180.0)) * (double5 * -1.0)
         );
      }

      for (int var18 = 0; var18 <= 90; var18 += 3) {
         GL11.glVertex2d(
            double3 - double5 + MathHelper.sin((float)(var18 * 3.141592653589793 / 180.0)) * double5,
            double4 - double5 + MathHelper.cos((float)(var18 * 3.141592653589793 / 180.0)) * double5
         );
      }

      for (int var19 = 90; var19 <= 180; var19 += 3) {
         GL11.glVertex2d(
            double3 - double5 + Math.sin(var19 * 3.141592653589793 / 180.0) * double5,
            double2 + double5 + Math.cos(var19 * 3.141592653589793 / 180.0) * double5
         );
      }

      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glPopAttrib();
      GL11.glColor4f(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public static void enableLightmap() {
      GlStateManager.depthMask(true);
      GlStateManager.enableDepth();
      GlStateManager.enableTexture2D();
      MC.entityRenderer.enableLightmap();
      GlStateManager.popMatrix();
   }

   public static void drawArc(float float1, float float2, float float3, float float4, float float5, int integer) {
      Stopwatch.getHistory();
      GlStateManager.color(0.0F, 0.0F, 0.0F);
      GL11.glColor4f(0.0F, 0.0F, 0.0F, 0.0F);
      if (float3 > float4) {
         float var7 = float4;
         float4 = float3;
         float3 = var7;
      }

      float var8 = (integer >> 24 & 0xFF) / 255.0F;
      float var9 = (integer >> 16 & 0xFF) / 255.0F;
      float var10 = (integer >> 8 & 0xFF) / 255.0F;
      float var11 = (integer & 0xFF) / 255.0F;
      Tessellator var12 = Tessellator.getInstance();
      WorldRenderer var13 = var12.getWorldRenderer();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(var9, var10, var11, var8);
      if (var8 > 0.5F) {
         GL11.glEnable(2848);
         GL11.glLineWidth(2.0F);
         GL11.glBegin(3);

         for (float var14 = float4; var14 >= float3; var14 -= 4.0F) {
            float var15 = (float)Math.cos(var14 * 3.141592653589793 / 180.0) * float5;
            float var16 = (float)Math.sin(var14 * 3.141592653589793 / 180.0) * float5;
            GL11.glVertex2f(float1 + var15, float2 + var16);
         }

         GL11.glEnd();
         GL11.glDisable(2848);
      }

      GL11.glBegin(6);

      for (float var17 = float4; var17 >= float3; var17 -= 4.0F) {
         float var18 = (float)Math.cos(var17 * 3.141592653589793 / 180.0) * float5;
         float var19 = (float)Math.sin(var17 * 3.141592653589793 / 180.0) * float5;
         GL11.glVertex2f(float1 + var18, float2 + var19);
      }

      GL11.glEnd();
      GlStateManager.enableTexture2D();
      GlStateManager.disableBlend();
   }

   public static void drawCircleF(float float1, float float2, float float3, int integer) {
      drawArc(float1, float2, 0.0F, 360.0F, float3, integer);
   }

   public static void drawTexturedQuad(ResourceLocation vv, double double2, double double3, float float4, float float5, int[] arr) {
      GL11.glPushMatrix();
      MC.getTextureManager().bindTexture(vv);
      GlStateManager.color(arr[0] / 255.0F, arr[1] / 255.0F, arr[2] / 255.0F, arr[3] / 255.0F);
      GlStateManager.enableBlend();
      GlStateManager.enableAlpha();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.blendFunc(770, 771);
      GL11.glEnable(3042);
      drawTexturedQuadVertices(double2, double3, 0.0F, 0.0F, float4 / 2.0F, float5 / 2.0F, float4 / 2.0F, float5 / 2.0F, float4 / 2.0F, float5 / 2.0F);
      GlStateManager.disableRescaleNormal();
      GL11.glPopMatrix();
   }

   public static void drawRoundedRectOutline(float float1, float float2, float float3, float float4, float float5, int integer) {
      byte var7 = 18;
      float var8 = 90.0F / var7;
      float var9 = (integer >> 24 & 0xFF) / 255.0F;
      float var10 = (integer >> 16 & 0xFF) / 255.0F;
      float var11 = (integer >> 8 & 0xFF) / 255.0F;
      float var12 = (integer & 0xFF) / 255.0F;
      GL11.glDisable(2884);
      GL11.glDisable(3553);
      Stopwatch.getHistory();
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      OpenGlHelper.glBlendFunc(770, 771, 1, 0);
      GlStateManager.color(var10, var11, var12, var9);
      GL11.glBegin(5);
      GL11.glVertex2f(float1 + float5, float2);
      GL11.glVertex2f(float1 + float5, float2 + float5);
      GL11.glVertex2f(float3 - float5, float2);
      GL11.glVertex2f(float3 - float5, float2 + float5);
      GL11.glEnd();
      GL11.glBegin(5);
      GL11.glVertex2f(float1, float2 + float5);
      GL11.glVertex2f(float1, float4);
      GL11.glVertex2f(float3, float2 + float5);
      GL11.glVertex2f(float3, float4);
      GL11.glEnd();
      GL11.glBegin(6);
      float var13 = float3 - float5;
      float var14 = float2 + float5;
      GL11.glVertex2f(var13, var14);

      for (int var15 = 0; var15 <= var7; var15++) {
         float var16 = var15 * var8;
         GL11.glVertex2f((float)(var13 + float5 * Math.cos(Math.toRadians(var16))), (float)(var14 - float5 * Math.sin(Math.toRadians(var16))));
      }

      GL11.glEnd();
      GL11.glBegin(6);
      var13 = float1 + float5;
      var14 = float2 + float5;
      GL11.glVertex2f(var13, var14);

      for (int var19 = 0; var19 <= var7; var19++) {
         float var20 = var19 * var8;
         GL11.glVertex2f((float)(var13 - float5 * Math.cos(Math.toRadians(var20))), (float)(var14 - float5 * Math.sin(Math.toRadians(var20))));
      }

      GL11.glEnd();
      Gui.drawRect(0.0, 0.0, 0.0, 0.0, 0);
   }

   public static float[] colorToFloats(int integer) {
      float var1 = (integer >> 24 & 0xFF) / 255.0F;
      float var2 = (integer >> 16 & 0xFF) / 255.0F;
      float var3 = (integer >> 8 & 0xFF) / 255.0F;
      float var4 = (integer & 0xFF) / 255.0F;
      return new float[]{var2, var3, var4, var1};
   }

   public static void drawLineStrip(double[] arr1, double[] arr2, int integer) {
      float var4 = (integer >> 16 & 0xFF) / 255.0F;
      float var5 = (integer >> 8 & 0xFF) / 255.0F;
      float var6 = (integer & 0xFF) / 255.0F;
      float var7 = (integer >> 24 & 0xFF) / 255.0F;
      Tessellator var8 = Tessellator.getInstance();
      WorldRenderer var9 = var8.getWorldRenderer();
      GlStateManager.enableBlend();
      Stopwatch.getHistory();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(var4, var5, var6, var7);
      GL11.glLineWidth(1.0F);
      var9.begin(6, DefaultVertexFormats.POSITION);

      for (int var10 = arr1.length - 1; var10 >= 0; var10--) {
         var9.pos(arr1[var10], arr2[var10], 0.0).endVertex();
      }

      var8.draw();
      GlStateManager.enableTexture2D();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.disableBlend();
      GL11.glLineWidth(1.0F);
   }

   public static void drawSphere(double double1, double double2, double double3, boolean boolean4) {
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      double1 *= 2.0;
      double2 *= 2.0;
      double3 *= 2.0;
      GL11.glBegin(4);
      GL11.glVertex2d(double1, double2 - double3);
      GL11.glVertex2d(double1 - double3 * 2.0, double2 - double3 / 2.0);
      GL11.glVertex2d(double1, double2);
      GL11.glEnd();
      GL11.glScalef(2.0F, 2.0F, 2.0F);
   }

   public static void disableLineSmoothing() {
      GL11.glDisable(2848);
      GL11.glDisable(2881);
      GL11.glDisable(2832);
   }

   public static void drawRoundedRectDouble(double double1, double double2, double double3, double double4, double double5, int integer) {
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glDisable(3553);
      GL11.glEnable(2848);
      GL11.glDisable(2929);
      GL11.glDepthMask(false);
      float[] var11 = colorToFloats(integer);
      GL11.glColor4f(var11[0], var11[1], var11[2], var11[3]);
      drawFilledBox(new AxisAlignedBB(double1 - double4, double2, double3 - double4, double1 + double4, double2 + double5, double3 + double4));
      GL11.glDisable(2848);
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glDepthMask(true);
      GL11.glDisable(3042);
      GL11.glPopMatrix();
   }

   public static void drawSphereOrCircle(double double1, double double2, double double3, boolean boolean4) {
      Stopwatch.getHistory();
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      double1 *= 2.0;
      double2 *= 2.0;
      double3 *= 2.0;
      GL11.glBegin(4);
      if (boolean4) {
         GL11.glVertex2d(double1 + double3 / 2.0, double2 - double3);
         GL11.glVertex2d(double1, double2);
         GL11.glVertex2d(double1 + double3, double2);
      } else {
         GL11.glVertex2d(double1 + double3, double2 - double3);
         GL11.glVertex2d(double1, double2 - double3);
         GL11.glVertex2d(double1 + double3 / 2.0, double2);
      }

      GL11.glEnd();
      GL11.glScalef(2.0F, 2.0F, 2.0F);
   }

   public static void drawCross2D(double double1, double double2, int integer) {
      pushRenderState();
      setColorRGBA(integer);
      enableLineSmoothing();
      GL11.glLineWidth(2.0F);
      GL11.glBegin(3);
      GL11.glVertex2d(double1 + 1.0, double2 + 4.0);
      GL11.glVertex2d(double1 + 3.0, double2 + 6.5);
      GL11.glVertex2d(double1 + 7.0, double2 + 2.0);
      GL11.glEnd();
      disableLineSmoothing();
      popRenderState();
   }

   public static void drawCircle(double double1, double double2, double double3, boolean boolean4, int integer) {
      pushRenderState();
      setColorRGBA(integer);
      enableLineSmoothing();
      drawSphereOrCircle(double1, double2, double3, boolean4);
      disableLineSmoothing();
      popRenderState();
   }

   public static int interpolateColor(int integer1, int integer2, float float3) {
      Color var3 = new Color(integer1);
      Color var4 = new Color(integer2);
      float3 = Math.min(Math.max(0.0F, float3), 1.0F);
      float var5 = 1.0F - float3;
      float var6 = var3.getRed() * float3 + var4.getRed() * var5;
      float var7 = var3.getGreen() * float3 + var4.getGreen() * var5;
      float var8 = var3.getBlue() * float3 + var4.getBlue() * var5;
      float var9 = var3.getAlpha() * float3 + var4.getAlpha() * var5;
      var6 = Math.min(Math.max(0.0F, var6), 255.0F);
      var7 = Math.min(Math.max(0.0F, var7), 255.0F);
      var8 = Math.min(Math.max(0.0F, var8), 255.0F);
      var9 = Math.min(Math.max(0.0F, var9), 255.0F);

      Color var10;
      try {
         var10 = new Color(var6 / 255.0F, var7 / 255.0F, var8 / 255.0F, var9 / 255.0F);
      } catch (Exception var12) {
         var10 = new Color(-1);
      }

      return var10.getRGB();
   }

   public static Vec3 getInterpolatedEntityPosition(Entity gL) {
      float var1 = MC.timer.renderPartialTicks;
      RenderManager var2 = MC.getRenderManager();
      double var3 = gL.prevPosX + (gL.posX - gL.prevPosX) * var1 - var2.viewerPosX;
      double var5 = gL.prevPosY + (gL.posY - gL.prevPosY) * var1 - var2.viewerPosY;
      double var7 = gL.prevPosZ + (gL.posZ - gL.prevPosZ) * var1 - var2.viewerPosZ;
      return new Vec3(var3, var5, var7);
   }

   public static void drawGradientRect2D(double double1, double double2, double double3, double double4, int integer5, int integer6) {
      float var10 = (integer5 >> 24 & 0xFF) / 255.0F;
      float var11 = (integer5 >> 16 & 0xFF) / 255.0F;
      float var12 = (integer5 >> 8 & 0xFF) / 255.0F;
      float var13 = (integer5 & 0xFF) / 255.0F;
      float var14 = (integer6 >> 24 & 0xFF) / 255.0F;
      float var15 = (integer6 >> 16 & 0xFF) / 255.0F;
      float var16 = (integer6 >> 8 & 0xFF) / 255.0F;
      float var17 = (integer6 & 0xFF) / 255.0F;
      GlStateManager.disableTexture2D();
      GlStateManager.enableBlend();
      GlStateManager.disableRescaleNormal();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.shadeModel(7425);
      Tessellator var18 = Tessellator.getInstance();
      WorldRenderer var19 = var18.getWorldRenderer();
      var19.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var19.pos(double3, double2, 0.0).color(var11, var12, var13, var10).endVertex();
      var19.pos(double1, double2, 0.0).color(var11, var12, var13, var10).endVertex();
      var19.pos(double1, double4, 0.0).color(var15, var16, var17, var14).endVertex();
      var19.pos(double3, double4, 0.0).color(var15, var16, var17, var14).endVertex();
      var18.draw();
      GlStateManager.shadeModel(7424);
      GlStateManager.disableBlend();
      GlStateManager.enableAlpha();
      GlStateManager.enableTexture2D();
   }

   public static double[] getCircleVertices(double double1, double double2, double double3) {
      GL11.glGetFloat(2982, modelViewBuffer);
      GL11.glGetFloat(2983, projectionBuffer);
      GL11.glGetInteger(2978, intBuffer);
      GLU.gluProject((float)double1, (float)double2, (float)double3, modelViewBuffer, projectionBuffer, intBuffer, colorBuffer);
      return new double[]{colorBuffer.get(0), Display.getHeight() - colorBuffer.get(1), colorBuffer.get(2)};
   }

   public static void drawFilledBoxColor(double double1, double double2, double double3, Color color) {
      byte var8 = 70;
      double var9 = 6.283185307179586 / var8;
      GL11.glPushMatrix();
      GL11.glEnable(3042);
      Stopwatch.getHistory();
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glShadeModel(7425);
      GL11.glBegin(2);

      for (int var11 = 0; var11 < var8; var11++) {
         float var12 = (float)(double3 * Math.cos(var11 * var9));
         float var13 = (float)(double3 * Math.sin(var11 * var9));
         GL11.glColor4f(color.getRed() / 255.0F, color.getGreen() / 255.0F, color.getBlue() / 255.0F, color.getAlpha() / 255.0F);
         GL11.glVertex2f((float)double1 + var12, (float)double2 + var13);
      }

      GlStateManager.color(0.0F, 0.0F, 0.0F);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glDisable(2848);
      GL11.glPopMatrix();
   }

   public static Color getCurrentColor() {
      return Color.getHSBColor(RANDOM.nextFloat(), 0.6F, 0.75F);
   }

   public static int rgbToInt(float float1, float float2, float float3) {
      int var4 = (int)(float1 * 6.0F) % 6;
      float var5 = float1 * 6.0F - var4;
      float var6 = float3 * (1.0F - float2);
      Stopwatch.getHistory();
      float var7 = float3 * (1.0F - var5 * float2);
      float var8 = float3 * (1.0F - (1.0F - var5) * float2);
      float var9;
      float var10;
      float var11;
      switch (var4) {
         case 0:
            var9 = float3;
            var10 = var8;
            var11 = var6;
            break;
         case 1:
            var9 = var7;
            var10 = float3;
            var11 = var6;
            break;
         case 2:
            var9 = var6;
            var10 = float3;
            var11 = var8;
            break;
         case 3:
            var9 = var6;
            var10 = var7;
            var11 = float3;
            break;
         case 4:
            var9 = var8;
            var10 = var6;
            var11 = float3;
            break;
         case 5:
            var9 = float3;
            var10 = var6;
            var11 = var7;
            break;
         default:
            throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + float1 + ", " + float2 + ", " + float3);
      }

      int var12 = MathHelper.clamp_int((int)(var9 * 255.0F), 0, 255);
      int var13 = MathHelper.clamp_int((int)(var10 * 255.0F), 0, 255);
      int var14 = MathHelper.clamp_int((int)(var11 * 255.0F), 0, 255);
      return var12 << 16 | var13 << 8 | var14;
   }

   public static void drawRect2D(double double1, double double2, double double3, double double4, int integer) {
      GL11.glScissor(
         (int)(double1 * integer),
         (int)((Display.getHeight() / integer - double4) * integer),
         (int)((double3 - double1) * integer),
         (int)((double4 - double2) * integer)
      );
   }

   public static void drawPartialArc(float float1, float float2, float float3, float float4, float float5) {
      drawGradientRect(float1, float2 - 3.0F, float3, float2, new float[]{float5, float5, 0.0F, 0.0F});
      drawGradientRect(float1, float4, float3, float4 + 3.0F, new float[]{0.0F, 0.0F, float5, float5});
      drawGradientRect(float1 - 3.0F, float2, float1, float4, new float[]{0.0F, float5, float5, 0.0F});
      drawGradientRect(float3, float2, float3 + 3.0F, float4, new float[]{float5, 0.0F, 0.0F, float5});
   }

   public static void popRenderState() {
      GL11.glEnable(3553);
      GL11.glEnable(2929);
      GL11.glPopMatrix();
   }

   public static void drawTexturedQuad(ResourceLocation vv, float float2, float float3, float float4, float float5, int[] arr) {
      drawTexturedQuad(vv, (double)((int)float2 - (int)(float4 / 4.0F)), (double)((int)float3 - (int)(float5 / 4.0F)), (float)(int)float4, (float)(int)float5, arr);
   }

   public static void disableTexture2D() {
      GlStateManager.pushMatrix();
      MC.entityRenderer.disableLightmap();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.disableDepth();
      GlStateManager.depthMask(false);
      GlStateManager.blendFunc(770, 771);
   }

   public static float[] unpackColor(int integer) {
      float var1 = (integer >> 16 & 0xFF) / 255.0F;
      float var2 = (integer >> 8 & 0xFF) / 255.0F;
      float var3 = (integer & 0xFF) / 255.0F;
      return new float[]{var1, var2, var3};
   }

   public static void drawQuad(double double1, double double2, double double3, double double4) {
      drawQuad((float)double1, (float)double2, (float)double3, (float)double4);
   }

   public static void storeViewport(int integer1, int integer2) {
      float var2 = (integer1 >> 24 & 0xFF) / 255.0F;
      float var3 = (integer1 >> 16 & 0xFF) / 255.0F;
      float var4 = (integer1 >> 8 & 0xFF) / 255.0F;
      float var5 = (integer1 & 0xFF) / 255.0F;
      GlStateManager.color(var3, var4, var5, integer2);
   }

   public static void drawBoundingBox(AxisAlignedBB uk, float float2, float float3, float float4, float float5) {
      Tessellator var6 = Tessellator.getInstance();
      WorldRenderer var7 = var6.getWorldRenderer();
      var7.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var7.pos(uk.minX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var6.draw();
      var7.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var7.pos(uk.maxX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      Stopwatch.getHistory();
      var7.pos(uk.maxX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var6.draw();
      var7.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var7.pos(uk.minX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var6.draw();
      var7.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var7.pos(uk.minX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var6.draw();
      var7.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var7.pos(uk.minX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var6.draw();
      var7.begin(7, DefaultVertexFormats.POSITION_COLOR);
      var7.pos(uk.minX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.minX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.minZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.maxY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var7.pos(uk.maxX, uk.minY, uk.maxZ).color(float2, float3, float4, float5).endVertex();
      var6.draw();
   }

   public static void enableLineSmoothing() {
      GL11.glEnable(2848);
      GL11.glEnable(2881);
      GL11.glEnable(2832);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      GL11.glHint(3154, 4354);
      GL11.glHint(3155, 4354);
      GL11.glHint(3153, 4354);
   }

   public static void drawConnectedLines(double[] arr1, double[] arr2, int integer3, int integer4, float float5) {
      drawLineLoop(arr1, arr2, integer4, float5);
      drawLineStrip(arr1, arr2, integer3);
   }

   public static void setColorRGBA(int integer) {
      float var1 = (integer >> 24 & 0xFF) / 255.0F;
      float var2 = (integer >> 16 & 0xFF) / 255.0F;
      float var3 = (integer >> 8 & 0xFF) / 255.0F;
      float var4 = (integer & 0xFF) / 255.0F;
      GlStateManager.color(var2, var3, var4, var1);
   }

   public static void drawQuad(float float1, float float2, float float3, float float4) {
      ScaledResolution var4 = new ScaledResolution(MC, MC.displayWidth, MC.displayHeight);
      int var5 = var4.getScaleFactor();
      GL11.glScissor((int)(float1 * var5), (int)((var4.getScaledHeight() - float4) * var5), (int)((float3 - float1) * var5), (int)((float4 - float2) * var5));
   }

   public static void drawLineLoop(double[] arr1, double[] arr2, int integer, float float4) {
      Stopwatch.getHistory();
      float var5 = (integer >> 16 & 0xFF) / 255.0F;
      float var6 = (integer >> 8 & 0xFF) / 255.0F;
      float var7 = (integer & 0xFF) / 255.0F;
      float var8 = (integer >> 24 & 0xFF) / 255.0F;
      Tessellator var9 = Tessellator.getInstance();
      WorldRenderer var10 = var9.getWorldRenderer();
      GlStateManager.enableBlend();
      GlStateManager.disableTexture2D();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.color(var5, var6, var7, var8);
      GL11.glLineWidth(float4);
      var10.begin(2, DefaultVertexFormats.POSITION);

      for (int var11 = arr1.length - 1; var11 >= 0; var11--) {
         var10.pos(arr1[var11], arr2[var11], 0.0).endVertex();
      }

      var9.draw();
      GlStateManager.enableTexture2D();
      GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      GlStateManager.disableBlend();
   }

   public static void drawTexturedQuadVertices(
      double double1, double double2, float float3, float float4, float float5, float float6, float float7, float float8, float float9, float float10
   ) {
      float var12 = 1.0F / float9;
      float var13 = 1.0F / float10;
      Tessellator var14 = Tessellator.getInstance();
      WorldRenderer var15 = var14.getWorldRenderer();
      var15.begin(7, DefaultVertexFormats.POSITION_TEX);
      var15.pos(double1, double2 + float8, 0.0).tex(float3 * var12, (float4 + float6) * var13).endVertex();
      var15.pos(double1 + float7, double2 + float8, 0.0).tex((float3 + float5) * var12, (float4 + float6) * var13).endVertex();
      var15.pos(double1 + float7, double2, 0.0).tex((float3 + float5) * var12, float4 * var13).endVertex();
      var15.pos(double1, double2, 0.0).tex(float3 * var12, float4 * var13).endVertex();
      var14.draw();
   }

   public static void drawScaledTexture(ResourceLocation vv, float float2, float float3, float float4, float float5, float float6) {
      GL11.glPushMatrix();
      MC.getTextureManager().bindTexture(vv);
      GlStateManager.color(1.0F, 1.0F, 1.0F, float6);
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
      GlStateManager.blendFunc(770, 771);
      GL11.glColor4d(1.0, 1.0, 1.0, 1.0);
      GL11.glEnable(3042);
      Gui.drawModalRectWithCustomSizedTexture(
         float2, float3, 0.0F, 0.0F, float4 / 2.0F, float5 / 2.0F, float4 / 2.0F, float5 / 2.0F, float4 / 2.0F, float5 / 2.0F
      );
      GL11.glPopMatrix();
   }

   public static void drawFilledBox(AxisAlignedBB uk) {
      Tessellator var2 = Tessellator.getInstance();
      WorldRenderer var3 = var2.getWorldRenderer();
      var3.begin(7, DefaultVertexFormats.POSITION);
      var3.pos(uk.minX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.maxZ).endVertex();
      var2.draw();
      var3.begin(7, DefaultVertexFormats.POSITION);
      Stopwatch.getHistory();
      var3.pos(uk.maxX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.maxZ).endVertex();
      var2.draw();
      var3.begin(7, DefaultVertexFormats.POSITION);
      var3.pos(uk.minX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.minZ).endVertex();
      var2.draw();
      var3.begin(7, DefaultVertexFormats.POSITION);
      var3.pos(uk.minX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.minZ).endVertex();
      var2.draw();
      var3.begin(7, DefaultVertexFormats.POSITION);
      var3.pos(uk.minX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.minZ).endVertex();
      var2.draw();
      var3.begin(7, DefaultVertexFormats.POSITION);
      var3.pos(uk.minX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.maxZ).endVertex();
      var2.draw();
   }

   public static void drawGradientRect(double double1, double double2, double double3, double double4, float[] arr) {
      Tessellator var9 = Tessellator.getInstance();
      WorldRenderer var10 = var9.getWorldRenderer();
      GlStateManager.disableDepth();
      GlStateManager.enableBlend();
      GlStateManager.tryBlendFuncSeparate(770, 771, 0, 1);
      GlStateManager.disableRescaleNormal();
      GlStateManager.shadeModel(7425);
      GlStateManager.disableTexture2D();
      var10.begin(7, DefaultVertexFormats.POSITION_TEX);
      var10.pos(double1, double4, 0.0).tex(0.0, 1.0).color(0.0F, 0.0F, 0.0F, arr[0]).endVertex();
      var10.pos(double3, double4, 0.0).tex(1.0, 1.0).color(0.0F, 0.0F, 0.0F, arr[1]).endVertex();
      var10.pos(double3, double2, 0.0).tex(1.0, 0.0).color(0.0F, 0.0F, 0.0F, arr[2]).endVertex();
      var10.pos(double1, double2, 0.0).tex(0.0, 0.0).color(0.0F, 0.0F, 0.0F, arr[3]).endVertex();
      var9.draw();
      GlStateManager.enableTexture2D();
      GlStateManager.shadeModel(7424);
      GlStateManager.enableAlpha();
      GlStateManager.disableBlend();
   }

   public static void drawFilledCircle(double double1, double double2, double double3, boolean boolean4, int integer) {
      pushRenderState();
      setColorRGBA(integer);
      enableLineSmoothing();
      drawSphere(double1, double2, double3, boolean4);
      disableLineSmoothing();
      popRenderState();
   }

   public static void drawQuadOutline(float float1, float float2, float float3, float float4) {
      drawPartialArc(float1, float2, float3, float4, 0.15F);
   }

   public static void bindAndDrawTexture(ResourceLocation vv, float float2, float float3, float float4, float float5) {
      drawScaledTexture(vv, float2 - float4 / 4.0F, float3 - float5 / 4.0F, float4, float5);
   }

   public static void resetColor() {
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glEnable(2929);
      GL11.glDisable(2848);
      GL11.glHint(3154, 4352);
      GL11.glHint(3155, 4352);
   }

   public static void drawArcF(float float1, float float2, float float3, int integer) {
      pushRenderState();
      enableLineSmoothing();
      setColorRGBA(integer);
      GL11.glPointSize(float3);
      GL11.glBegin(0);
      GL11.glVertex2f(float1, float2);
      GL11.glEnd();
      disableLineSmoothing();
      popRenderState();
   }
}
