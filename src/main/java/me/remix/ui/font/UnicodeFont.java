package me.remix.ui.font;

import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import me.remix.ui.clickgui.GuiBounds;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.entity.Entity;
import org.lwjgl.opengl.GL11;

public class UnicodeFont {
   protected DynamicTexture fontTexture;
   protected GuiBounds[] charData = new GuiBounds[256];
   protected int charSpacing;
   private float textureSize;
   protected boolean antiAliased;
   protected Font font;
   private static Entity[] renderEntities;
   protected int maxCharHeight = -1;
   protected boolean fractionalMetrics;

   public float getAscent() {
      return (this.maxCharHeight - 8.0F) / 2.0F;
   }

   public int getTextWidth(String string) {
      getRenderEntities();
      int var3 = 0;

      for (char var7 : string.toCharArray()) {
         if (var7 < this.charData.length && var7 >= 0) {
            var3 += this.charData[var7].x - 8 + this.charSpacing;
         }
      }

      return var3 / 2;
   }

   public static void setRenderEntities(Entity[] arr) {
      renderEntities = arr;
   }

   public float getFontHeight() {
      return (this.maxCharHeight - 8) / 2.0F * 0.9F;
   }

   public boolean isAntiAliased() {
      return this.fractionalMetrics;
   }

   public void setAntiAliasing(boolean boolean1) {
      if (this.antiAliased != boolean1) {
         this.antiAliased = boolean1;
         this.fontTexture = this.createFontTexture(this.font, boolean1, this.fractionalMetrics, this.charData);
      }
   }

   public double getLineHeight() {
      return (this.maxCharHeight - 8.0) / 2.0;
   }

   public void setFont(Font font) {
      this.font = font;
      this.fontTexture = this.createFontTexture(font, this.antiAliased, this.fractionalMetrics, this.charData);
   }

   public UnicodeFont(Font font, boolean boolean2, boolean boolean3) {
      this.charSpacing = 0;
      this.textureSize = 512.0F;
      this.font = font;
      this.antiAliased = boolean2;
      this.fractionalMetrics = boolean3;
      this.fontTexture = this.createFontTexture(font, boolean2, boolean3, this.charData);
   }

   public float getStringWidth(String string) {
      return this.getFontHeight();
   }

   public void drawCharacter(GuiBounds[] arr, char character, float float3, float float4) throws ArrayIndexOutOfBoundsException {
      try {
         this.drawCharQuad(
            float3, float4, arr[character].x, arr[character].width, arr[character].y, arr[character].height, arr[character].x, arr[character].width
         );
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   protected BufferedImage renderFontAtlas(Font font, boolean boolean2, boolean boolean3, GuiBounds[] arr) {
      int var5 = (int)this.textureSize;
      BufferedImage var6 = new BufferedImage(var5, var5, 2);
      Graphics2D var7 = (Graphics2D)var6.getGraphics();
      var7.setFont(font);
      var7.setColor(new Color(255, 255, 255, 0));
      var7.fillRect(0, 0, var5, var5);
      var7.setColor(Color.WHITE);
      var7.setRenderingHint(
         RenderingHints.KEY_FRACTIONALMETRICS, boolean3 ? RenderingHints.VALUE_FRACTIONALMETRICS_ON : RenderingHints.VALUE_FRACTIONALMETRICS_OFF
      );
      var7.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, boolean2 ? RenderingHints.VALUE_TEXT_ANTIALIAS_ON : RenderingHints.VALUE_TEXT_ANTIALIAS_OFF);
      var7.setRenderingHint(RenderingHints.KEY_ANTIALIASING, boolean2 ? RenderingHints.VALUE_ANTIALIAS_ON : RenderingHints.VALUE_ANTIALIAS_OFF);
      FontMetrics var8 = var7.getFontMetrics();
      int var9 = 0;
      int var10 = 0;
      int var11 = 1;

      for (int var12 = 0; var12 < arr.length; var12++) {
         char var13 = (char)var12;
         GuiBounds var14 = new GuiBounds(this);
         Rectangle2D var15 = var8.getStringBounds(String.valueOf(var13), var7);
         var14.x = var15.getBounds().width + 8;
         var14.width = var15.getBounds().height;
         if (var10 + var14.x >= var5) {
            var10 = 0;
            var11 += var9;
            var9 = 0;
         }

         if (var14.width > var9) {
            var9 = var14.width;
         }

         var14.y = var10;
         var14.height = var11;
         if (var14.width > this.maxCharHeight) {
            this.maxCharHeight = var14.width;
         }

         arr[var12] = var14;
         var7.drawString(String.valueOf(var13), var10 + 2, var11 + var8.getAscent());
         var10 += var14.x;
      }

      return var6;
   }

   public void setFractionalMetrics(boolean boolean1) {
      if (this.fractionalMetrics != boolean1) {
         this.fractionalMetrics = boolean1;
         this.fontTexture = this.createFontTexture(this.font, this.antiAliased, boolean1, this.charData);
      }
   }

   protected void drawCharQuad(float float1, float float2, float float3, float float4, float float5, float float6, float float7, float float8) {
      float var10 = float5 / this.textureSize;
      float var11 = float6 / this.textureSize;
      float var12 = float7 / this.textureSize;
      float var13 = float8 / this.textureSize;
      getRenderEntities();
      GL11.glTexCoord2f(var10 + var12, var11);
      GL11.glVertex2d(float1 + float3, float2);
      GL11.glTexCoord2f(var10, var11);
      GL11.glVertex2d(float1, float2);
      GL11.glTexCoord2f(var10, var11 + var13);
      GL11.glVertex2d(float1, float2 + float4);
      GL11.glTexCoord2f(var10, var11 + var13);
      GL11.glVertex2d(float1, float2 + float4);
      GL11.glTexCoord2f(var10 + var12, var11 + var13);
      GL11.glVertex2d(float1 + float3, float2 + float4);
      GL11.glTexCoord2f(var10 + var12, var11);
      GL11.glVertex2d(float1 + float3, float2);
   }

   public float measureStringWidth(String string) {
      return this.getFontHeight();
   }

   public boolean isFractionalMetrics() {
      return this.antiAliased;
   }

   protected DynamicTexture createFontTexture(Font font, boolean boolean2, boolean boolean3, GuiBounds[] arr) {
      BufferedImage var5 = this.renderFontAtlas(font, boolean2, boolean3, arr);

      try {
         return new DynamicTexture(var5);
      } catch (Exception var7) {
         var7.printStackTrace();
         return null;
      }
   }

   public static Entity[] getRenderEntities() {
      return renderEntities;
   }

   public Font getFont() {
      return this.font;
   }
}
