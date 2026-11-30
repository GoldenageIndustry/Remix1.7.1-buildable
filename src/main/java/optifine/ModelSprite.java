package optifine;

import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.util.MathHelper;
import org.lwjgl.opengl.GL11;

public class ModelSprite {
   private ModelRenderer modelRenderer = null;
   private int textureOffsetX = 0;
   private int textureOffsetY = 0;
   private float posX = 0.0F;
   private float posY = 0.0F;
   private float posZ = 0.0F;
   private int sizeX = 0;
   private int sizeY = 0;
   private int sizeZ = 0;
   private float sizeAdd = 0.0F;
   private float minU = 0.0F;
   private float minV = 0.0F;
   private float maxU = 0.0F;
   private float maxV = 0.0F;

   public ModelSprite(ModelRenderer modelrenderer, int i, int j, float f, float f1, float f2, int k, int l, int i1, float f3) {
      this.modelRenderer = modelrenderer;
      this.textureOffsetX = i;
      this.textureOffsetY = j;
      this.posX = f;
      this.posY = f1;
      this.posZ = f2;
      this.sizeX = k;
      this.sizeY = l;
      this.sizeZ = i1;
      this.sizeAdd = f3;
      this.minU = (float)i / modelrenderer.textureWidth;
      this.minV = (float)j / modelrenderer.textureHeight;
      this.maxU = (float)(i + k) / modelrenderer.textureWidth;
      this.maxV = (float)(j + l) / modelrenderer.textureHeight;
   }

   public void render(Tessellator tessellator, float f) {
      GlStateManager.translate(this.posX * f, this.posY * f, this.posZ * f);
      float f1 = this.minU;
      float f2 = this.maxU;
      float f3 = this.minV;
      float f4 = this.maxV;
      if(this.modelRenderer.mirror) {
         f1 = this.maxU;
         f2 = this.minU;
      }

      if(this.modelRenderer.mirrorV) {
         f3 = this.maxV;
         f4 = this.minV;
      }

      renderItemIn2D(tessellator, f1, f3, f2, f4, this.sizeX, this.sizeY, f * (float)this.sizeZ, this.modelRenderer.textureWidth, this.modelRenderer.textureHeight);
      GlStateManager.translate(-this.posX * f, -this.posY * f, -this.posZ * f);
   }

   public static void renderItemIn2D(Tessellator tessellator, float f, float f1, float f2, float f3, int i, int j, float f4, float f5, float f6) {
      if(f4 < 6.25E-4F) {
         f4 = 6.25E-4F;
      }

      float f7 = f2 - f;
      float f8 = f3 - f1;
      double d0 = (double)(MathHelper.abs(f7) * (f5 / 16.0F));
      double d1 = (double)(MathHelper.abs(f8) * (f6 / 16.0F));
      WorldRenderer worldrenderer = tessellator.getWorldRenderer();
      GL11.glNormal3f(0.0F, 0.0F, -1.0F);
      worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldrenderer.pos(0.0D, d1, 0.0D).tex((double)f, (double)f3).endVertex();
      worldrenderer.pos(d0, d1, 0.0D).tex((double)f2, (double)f3).endVertex();
      worldrenderer.pos(d0, 0.0D, 0.0D).tex((double)f2, (double)f1).endVertex();
      worldrenderer.pos(0.0D, 0.0D, 0.0D).tex((double)f, (double)f1).endVertex();
      tessellator.draw();
      GL11.glNormal3f(0.0F, 0.0F, 1.0F);
      worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldrenderer.pos(0.0D, 0.0D, (double)f4).tex((double)f, (double)f1).endVertex();
      worldrenderer.pos(d0, 0.0D, (double)f4).tex((double)f2, (double)f1).endVertex();
      worldrenderer.pos(d0, d1, (double)f4).tex((double)f2, (double)f3).endVertex();
      worldrenderer.pos(0.0D, d1, (double)f4).tex((double)f, (double)f3).endVertex();
      tessellator.draw();
      float f9 = 0.5F * f7 / (float)i;
      float f10 = 0.5F * f8 / (float)j;
      GL11.glNormal3f(-1.0F, 0.0F, 0.0F);
      worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);

      for(int k = 0; k < i; ++k) {
         float f11 = (float)k / (float)i;
         float f12 = f + f7 * f11 + f9;
         worldrenderer.pos((double)f11 * d0, d1, (double)f4).tex((double)f12, (double)f3).endVertex();
         worldrenderer.pos((double)f11 * d0, d1, 0.0D).tex((double)f12, (double)f3).endVertex();
         worldrenderer.pos((double)f11 * d0, 0.0D, 0.0D).tex((double)f12, (double)f1).endVertex();
         worldrenderer.pos((double)f11 * d0, 0.0D, (double)f4).tex((double)f12, (double)f1).endVertex();
      }

      tessellator.draw();
      GL11.glNormal3f(1.0F, 0.0F, 0.0F);
      worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);

      for(int l = 0; l < i; ++l) {
         float f14 = (float)l / (float)i;
         float f17 = f + f7 * f14 + f9;
         float f13 = f14 + 1.0F / (float)i;
         worldrenderer.pos((double)f13 * d0, 0.0D, (double)f4).tex((double)f17, (double)f1).endVertex();
         worldrenderer.pos((double)f13 * d0, 0.0D, 0.0D).tex((double)f17, (double)f1).endVertex();
         worldrenderer.pos((double)f13 * d0, d1, 0.0D).tex((double)f17, (double)f3).endVertex();
         worldrenderer.pos((double)f13 * d0, d1, (double)f4).tex((double)f17, (double)f3).endVertex();
      }

      tessellator.draw();
      GL11.glNormal3f(0.0F, 1.0F, 0.0F);
      worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);

      for(int i1 = 0; i1 < j; ++i1) {
         float f15 = (float)i1 / (float)j;
         float f18 = f1 + f8 * f15 + f10;
         float f20 = f15 + 1.0F / (float)j;
         worldrenderer.pos(0.0D, (double)f20 * d1, (double)f4).tex((double)f, (double)f18).endVertex();
         worldrenderer.pos(d0, (double)f20 * d1, (double)f4).tex((double)f2, (double)f18).endVertex();
         worldrenderer.pos(d0, (double)f20 * d1, 0.0D).tex((double)f2, (double)f18).endVertex();
         worldrenderer.pos(0.0D, (double)f20 * d1, 0.0D).tex((double)f, (double)f18).endVertex();
      }

      tessellator.draw();
      GL11.glNormal3f(0.0F, -1.0F, 0.0F);
      worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);

      for(int j1 = 0; j1 < j; ++j1) {
         float f16 = (float)j1 / (float)j;
         float f19 = f1 + f8 * f16 + f10;
         worldrenderer.pos(d0, (double)f16 * d1, (double)f4).tex((double)f2, (double)f19).endVertex();
         worldrenderer.pos(0.0D, (double)f16 * d1, (double)f4).tex((double)f, (double)f19).endVertex();
         worldrenderer.pos(0.0D, (double)f16 * d1, 0.0D).tex((double)f, (double)f19).endVertex();
         worldrenderer.pos(d0, (double)f16 * d1, 0.0D).tex((double)f2, (double)f19).endVertex();
      }

      tessellator.draw();
   }
}
