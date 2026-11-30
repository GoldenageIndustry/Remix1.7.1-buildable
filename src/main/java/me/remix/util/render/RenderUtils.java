package me.remix.util.render;


import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import me.remix.alt.ProxyManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;

public final class RenderUtils {
   public static String toHsbHex(float float1, float float2, float float3) {
      int var3 = (int)(float1 * 6.0F);
      float var4 = float1 * 6.0F - var3;
      float var5 = float3 * (1.0F - float2);
      float var6 = float3 * (1.0F - var4 * float2);
      float var7 = float3 * (1.0F - (1.0F - var4) * float2);
      switch (var3) {
         case 0:
            return toRgbHex(float3, var7, var5);
         case 1:
            return toRgbHex(var6, float3, var5);
         case 2:
            return toRgbHex(var5, float3, var7);
         case 3:
            return toRgbHex(var5, var6, float3);
         case 4:
            return toRgbHex(var7, var5, float3);
         case 5:
            return toRgbHex(float3, var5, var6);
         default:
            throw new RuntimeException("Error");
      }
   }

   public static void drawBoxEdges(double double1, double double2, double double3, double double4, int integer5, int integer6, double double7) {
      drawRoundedRect(double1, double2, double3, double4, integer6, double7);
      drawRect(double1 + double7, double2 + double7, double3 - double7, double4 - double7, integer5);
   }

   public static void renderWorldOutlinedBox(double double1, double double2, double double3, double double4, double double5, double double6) {
      double1 -= Minecraft.getMinecraft().getRenderManager().getViewerPosY();
      double4 -= Minecraft.getMinecraft().getRenderManager().getViewerPosY();
      double2 -= Minecraft.getMinecraft().getRenderManager().getRenderPosY();
      ProxyManager.getEntities();
      double5 -= Minecraft.getMinecraft().getRenderManager().getRenderPosY();
      double3 -= Minecraft.getMinecraft().getRenderManager().getViewerPosZ();
      double6 -= Minecraft.getMinecraft().getRenderManager().getViewerPosZ();
      GL11.glBegin(7);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glVertex3d(double1, double5, double6);
      GL11.glVertex3d(double1, double2, double6);
      GL11.glVertex3d(double1, double5, double3);
      GL11.glVertex3d(double1, double2, double3);
      GL11.glVertex3d(double4, double5, double3);
      GL11.glVertex3d(double4, double2, double3);
      GL11.glVertex3d(double4, double5, double6);
      GL11.glVertex3d(double4, double2, double6);
      GL11.glEnd();
   }

   public static void m_do(double double1, double double2, double double3, double double4, int integer5, int integer6) {
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glEnable(2848);
      GL11.glShadeModel(7425);
      GL11.glPushMatrix();
      GL11.glBegin(7);
      applyColor(integer5);
      GL11.glVertex2d(double3, double2);
      GL11.glVertex2d(double1, double2);
      applyColor(integer6);
      GL11.glVertex2d(double1, double4);
      GL11.glVertex2d(double3, double4);
      GL11.glEnd();
      GL11.glPopMatrix();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glDisable(2848);
      GL11.glShadeModel(7424);
   }

   public static void drawFilledCircle(float float1, float float2, float float3, int integer4, int integer5) {
      ProxyManager.getEntities();
      float3 *= 2.0F;
      float1 *= 2.0F;
      float2 *= 2.0F;
      float var6 = (integer5 >> 24 & 0xFF) / 255.0F;
      float var7 = (integer5 >> 16 & 0xFF) / 255.0F;
      float var8 = (integer5 >> 8 & 0xFF) / 255.0F;
      float var9 = (integer5 & 0xFF) / 255.0F;
      float var10 = (float)(6.2831852 / integer4);
      float var11 = (float)Math.cos(var10);
      float var12 = (float)Math.sin(var10);
      float var13 = float3;
      float var14 = 0.0F;
      beginRenderState();
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      GL11.glColor4f(var7, var8, var9, var6);
      GL11.glBegin(2);

      for (int var15 = 0; var15 < integer4; var15++) {
         GL11.glVertex2f(var13 + float1, var14 + float2);
         float var16 = var13;
         var13 = var11 * var13 - var12 * var14;
         var14 = var12 * var16 + var11 * var14;
      }

      GL11.glEnd();
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      endRenderState();
   }

   public static void drawRect(double double1, double double2, double double3, double double4, int integer) {
      beginRenderState();
      applyColor(integer);
      drawRect(double1, double2, double3, double4);
      endRenderState();
   }

   public static void drawColoredRect(float float1, float float2, float float3, float float4, float float5, float float6, float float7, float float8) {
      beginRenderState();
      GL11.glColor4f(float5, float6, float7, float8);
      drawRect(float1, float2, float3, float4);
      endRenderState();
   }

   public static String toRgbHex(float float1, float float2, float float3) {
      String var3 = Integer.toHexString((int)(float1 * 256.0F));
      String var4 = Integer.toHexString((int)(float2 * 256.0F));
      String var5 = Integer.toHexString((int)(float3 * 256.0F));
      return var3 + var4 + var5;
   }

   public static void drawFilledArc(int integer1, int integer2, double double3, int integer4) {
      double3 *= 2.0;
      integer1 *= 2;
      integer2 *= 2;
      float var6 = (integer4 >> 24 & 0xFF) / 255.0F;
      float var7 = (integer4 >> 16 & 0xFF) / 255.0F;
      float var8 = (integer4 >> 8 & 0xFF) / 255.0F;
      ProxyManager.getEntities();
      float var9 = (integer4 & 0xFF) / 255.0F;
      beginRenderState();
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      GL11.glColor4f(var7, var8, var9, var6);
      GL11.glBegin(6);

      for (int var10 = 0; var10 <= 360; var10++) {
         double var11 = Math.sin(var10 * 3.141592653589793 / 180.0) * double3;
         double var13 = Math.cos(var10 * 3.141592653589793 / 180.0) * double3;
         GL11.glVertex2d(integer1 + var11, integer2 + var13);
      }

      GL11.glEnd();
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      endRenderState();
   }

   public static void drawGradientRect(double double1, double double2, double double3, double double4, int integer5, int integer6) {
      beginRenderState();
      double1 *= 2.0;
      double3 *= 2.0;
      double2 *= 2.0;
      double4 *= 2.0;
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      drawRect(double1, double2, double4 - 1.0, integer6);
      drawRect(double3 - 1.0, double2, double4, integer6);
      m_if(double1, double3 - 1.0, double2, integer6);
      m_if(double1, double3 - 2.0, double4 - 1.0, integer6);
      drawRect(double1 + 1.0, double2 + 1.0, double3 - 1.0, double4 - 1.0, integer5);
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      endRenderState();
   }

   public static void drawRect(double double1, double double2, double double3, double double4) {
      GL11.glBegin(7);
      GL11.glVertex2d(double1, double4);
      GL11.glVertex2d(double3, double4);
      GL11.glVertex2d(double3, double2);
      GL11.glVertex2d(double1, double2);
      GL11.glEnd();
   }

   public static void drawGradientPolygon(float float1, float float2, float float3, float float4, float float5, int integer6, int integer7, int integer8) {
      beginRenderState();
      drawGradientRect(float1, float2, float3, float4, integer8, integer7);
      applyColor(integer6);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(float5);
      GL11.glBegin(3);
      GL11.glVertex2f(float1, float2);
      GL11.glVertex2f(float1, float4);
      GL11.glVertex2f(float3, float4);
      GL11.glVertex2f(float3, float2);
      GL11.glVertex2f(float1, float2);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      endRenderState();
   }

   public static void drawRect(double double1, double double2, double double3, int integer) {
      if (double3 < double2) {
         float var7 = (float)double2;
         double2 = double3;
         double3 = var7;
      }

      drawRect(double1, double2 + 1.0, double1 + 1.0, double3, integer);
   }

   public static void m_if(double double1, double double2, double double3, int integer) {
      if (double2 < double1) {
         double var7 = double1;
         double1 = double2;
         double2 = var7;
      }

      drawRect(double1, double3, double2 + 1.0, double3 + 1.0, integer);
   }

   public static void drawRoundedRect(float float1, float float2, float float3, float float4, float float5, int integer6, int integer7) {
      beginRenderState();
      drawCircle(float1, float2, float3, float4, integer6);
      applyColor(integer7);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
      GL11.glLineWidth(float5);
      GL11.glBegin(3);
      GL11.glVertex2f(float1, float2);
      GL11.glVertex2f(float1, float4);
      GL11.glVertex2f(float3, float4);
      GL11.glVertex2f(float3, float2);
      GL11.glVertex2f(float1, float2);
      GL11.glEnd();
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      endRenderState();
   }

   public static void beginRenderState() {
      GL11.glPushMatrix();
      GL11.glDisable(2929);
      GL11.glEnable(3042);
      GL11.glDisable(3553);
      GL11.glBlendFunc(770, 771);
   }

   public static void drawRoundedGradientRect(float float1, float float2, float float3, float float4, int integer5, int integer6) {
      beginRenderState();
      float1 *= 2.0F;
      float3 *= 2.0F;
      float2 *= 2.0F;
      float4 *= 2.0F;
      GL11.glScalef(0.5F, 0.5F, 0.5F);
      drawRect(float1, float2, float4 - 1.0F, integer6);
      drawRect(float3 - 1.0F, float2, float4, integer6);
      drawCircle(float1, float3 - 1.0F, float2, integer6);
      drawCircle(float1, float3 - 2.0F, float4 - 1.0F, integer6);
      drawCircle(float1 + 1.0F, float2 + 1.0F, float3 - 1.0F, float4 - 1.0F, integer5);
      GL11.glScalef(2.0F, 2.0F, 2.0F);
      endRenderState();
   }

   public static void endRenderState() {
      GL11.glEnable(3553);
      GL11.glDisable(3042);
      GL11.glEnable(2929);
      GL11.glPopMatrix();
   }

   public static void drawGradientPolygon(float float1, float float2, float float3, float float4, float float5, int integer6, int integer7) {
      beginRenderState();
      applyColor(integer6);
      drawRect(float1 + float5, float2 + float5, float3 - float5, float4 - float5);
      applyColor(integer7);
      drawRect(float1 + float5, float2, float3 - float5, float2 + float5);
      drawRect(float1, float2, float1 + float5, float4);
      drawRect(float3 - float5, float2, float3, float4);
      drawRect(float1 + float5, float4 - float5, float3 - float5, float4);
      endRenderState();
   }

   public static void drawAxisAlignedBox(AxisAlignedBB uk, int integer2, int integer3) {
      Tessellator var3 = Tessellator.getInstance();
      WorldRenderer var4 = var3.getWorldRenderer();
      var4.begin(3, DefaultVertexFormats.POSITION_COLOR);
      if (integer2 != -1) {
      }

      var4.pos(uk.minX, uk.minY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.minY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.minY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.minX, uk.minY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.minX, uk.minY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      applyColor(integer3);
      var3.draw();
      var4.begin(3, DefaultVertexFormats.POSITION_COLOR);
      if (integer2 != -1) {
      }

      var4.pos(uk.minX, uk.maxY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.maxY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.maxY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.minX, uk.maxY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.minX, uk.maxY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      applyColor(integer3);
      var3.draw();
      var4.begin(1, DefaultVertexFormats.POSITION_COLOR);
      if (integer2 != -1) {
      }

      var4.pos(uk.minX, uk.minY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.minX, uk.maxY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.minY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.maxY, uk.minZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.minY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.maxX, uk.maxY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.minX, uk.minY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      var4.pos(uk.minX, uk.maxY, uk.maxZ).color(((integer2) >> 16) & 255, ((integer2) >> 8) & 255, (integer2) & 255, 255).endVertex();
      applyColor(integer3);
      var3.draw();
   }

   public static void drawCircle(float float1, float float2, float float3, int integer) {
      if (float2 < float1) {
         float var4 = float1;
         float1 = float2;
         float2 = var4;
      }

      drawCircle(float1, float3, float2 + 1.0F, float3 + 1.0F, integer);
   }

   public static void drawGradientRect(float float1, float float2, float float3, float float4, int integer5, int integer6) {
      beginRenderState();
      GL11.glShadeModel(7425);
      GL11.glBegin(7);
      applyColor(integer5);
      GL11.glVertex2f(float1, float4);
      GL11.glVertex2f(float3, float4);
      applyColor(integer6);
      GL11.glVertex2f(float3, float2);
      GL11.glVertex2f(float1, float2);
      GL11.glEnd();
      GL11.glShadeModel(7424);
      endRenderState();
   }

   public static void drawCircle(float float1, float float2, float float3, float float4, int integer) {
      beginRenderState();
      applyColor(integer);
      drawRect(float1, float2, float3, float4);
      endRenderState();
   }

   public static void drawAxisAlignedBox(AxisAlignedBB uk) {
      Tessellator var2 = Tessellator.getInstance();
      WorldRenderer var3 = var2.getWorldRenderer();
      var3.begin(7, DefaultVertexFormats.POSITION);
      var3.pos(uk.minX, uk.minY, uk.minZ).endVertex();
      ProxyManager.getEntities();
      var3.pos(uk.minX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.minZ).endVertex();
      var3.pos(uk.maxX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.maxX, uk.maxY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.minY, uk.maxZ).endVertex();
      var3.pos(uk.minX, uk.maxY, uk.maxZ).endVertex();
      var2.draw();
      var3.begin(7, DefaultVertexFormats.POSITION);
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

   public static void drawScaledTexturedRect(float float1, float float2, ResourceLocation vv, int integer4, int integer5) {
      GL11.glPushMatrix();
      GL11.glDisable(2929);
      GL11.glEnable(3042);
      GL11.glBlendFunc(770, 771);
      Minecraft.getMinecraft().getTextureManager().bindTexture(vv);
      drawTexturedModalRect((int)float1, (int)float2, 0.0F, 0.0F, integer4, integer5, integer4, integer5, integer4, integer5);
      GL11.glDisable(3042);
      GL11.glEnable(2929);
      GL11.glPopMatrix();
   }

   public static void drawTexturedModalRect(
      int integer1, int integer2, float float3, float float4, int integer5, int integer6, int integer7, int integer8, float float9, float float10
   ) {
      Gui.drawModalRectWithCustomSizedTexture(integer1, integer2, float3, float4, integer5, integer6, integer7, integer8, float9, float10);
   }

   public static void drawRoundedRect(double double1, double double2, double double3, double double4, int integer, double double6) {
      drawRect(double1, double2, double3, double2 + double6, integer);
      drawRect(double1, double4 - double6, double3, double4, integer);
      drawRect(double1, double2 + double6, double1 + double6, double4 - double6, integer);
      drawRect(double3 - double6, double2 + double6, double3, double4 - double6, integer);
   }

   public static void applyColor(int integer) {
      float var1 = (integer >> 24 & 0xFF) / 255.0F;
      float var2 = (integer >> 16 & 0xFF) / 255.0F;
      float var3 = (integer >> 8 & 0xFF) / 255.0F;
      float var4 = (integer & 0xFF) / 255.0F;
      GL11.glColor4f(var2, var3, var4, var1);
   }

   public static void drawRect(float float1, float float2, float float3, int integer) {
      if (float3 < float2) {
         float var4 = float2;
         float2 = float3;
         float3 = var4;
      }

      drawCircle(float1, float2 + 1.0F, float1 + 1.0F, float3, integer);
   }

   public static void drawGradientRect(float float1, float float2, float float3, int integer4, int integer5) {
      if (float2 < float1) {
         float var5 = float1;
         float1 = float2;
         float2 = var5;
      }

      drawGradientRect(float1, float3, float2 + 1.0F, float3 + 1.0F, integer4, integer5);
   }
}
