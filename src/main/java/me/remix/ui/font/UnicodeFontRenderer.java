package me.remix.ui.font;

import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import me.remix.ui.clickgui.GuiBounds;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.DynamicTexture;
import org.lwjgl.opengl.GL11;

public class UnicodeFontRenderer extends UnicodeFont {
   private float[] charWidths;
   private final int[] colorCodes = new int[32];
   protected DynamicTexture boldTexture;
   protected DynamicTexture boldItalicTexture;
   protected GuiBounds[] boldGlyphBounds;
   private byte[] glyphData;
   protected DynamicTexture regularTexture;
   private final String FORMAT_CODES = "0123456789abcdefklmnor";
   protected GuiBounds[] regularGlyphBounds = new GuiBounds[256];
   protected GuiBounds[] boldItalicGlyphBounds;

   private void refreshGlyphs() {
      for (int var1 = 0; var1 < 32; var1++) {
         int var2 = (var1 >> 3 & 1) * 85;
         int var3 = (var1 >> 2 & 1) * 170 + var2;
         int var4 = (var1 >> 1 & 1) * 170 + var2;
         int var5 = (var1 & 1) * 170 + var2;
         if (var1 == 6) {
            var3 += 85;
         }

         if (var1 >= 16) {
            var3 /= 4;
            var4 /= 4;
            var5 /= 4;
         }

         this.colorCodes[var1] = (var3 & 0xFF) << 16 | (var4 & 0xFF) << 8 | var5 & 0xFF;
      }
   }

   public int m_void(String string) {
      if (string == null) {
         return 0;
      }

      int var3 = 0;
      GuiBounds[] var4 = this.charData;
      boolean var5 = false;
      boolean var6 = false;
      int var7 = string.length();

      for (int var8 = 0; var8 < var7; var8++) {
         char var9 = string.charAt(var8);
         if (var9 == 167 && var8 < var7) {
            int var10 = "0123456789abcdefklmnor".indexOf(var9);
            if (var10 < 16) {
               var5 = false;
               var6 = false;
            } else if (var10 == 17) {
               var5 = true;
               if (var6) {
                  var4 = this.boldItalicGlyphBounds;
               } else {
                  var4 = this.regularGlyphBounds;
               }
            } else if (var10 == 20) {
               var6 = true;
               if (var5) {
                  var4 = this.boldItalicGlyphBounds;
               } else {
                  var4 = this.boldGlyphBounds;
               }
            } else if (var10 == 21) {
               var5 = false;
               var6 = false;
               var4 = this.charData;
            }

            var8++;
         } else if (var9 < var4.length && var9 >= 0) {
            var3 += var4[var9].x - 8 + this.charSpacing;
         }
      }

      return var3 / 2;
   }

   private void drawLine(double double1, double double2, double double3, double double4, float float5) {
      GL11.glDisable(3553);
      GL11.glLineWidth(float5);
      GL11.glBegin(1);
      GL11.glVertex2d(double1, double2);
      GL11.glVertex2d(double3, double4);
      GL11.glEnd();
      GL11.glEnable(3553);
   }

   public float drawCenteredString(String string, float float2, float float3, int integer) {
      return this.renderString(string, float2 - this.getTextWidth(string) / 2.0F, float3, integer);
   }

   @Override
   public void setFractionalMetrics(boolean boolean1) {
      super.setFractionalMetrics(boolean1);
      this.rebuildFontTextures();
   }

   @Override
   public void setAntiAliasing(boolean boolean1) {
      super.setAntiAliasing(boolean1);
      this.rebuildFontTextures();
   }

   private float getCharWidth(char character) {
      if (character == 167) {
         return -1.0F;
      } else if (character == ' ') {
         return this.charWidths[32];
      } else {
         int var2 = "ÀÁÂÈÊËÍÓÔÕÚßãõğİıŒœŞşŴŵžȇ\u0000\u0000\u0000\u0000\u0000\u0000\u0000 !\"#$%&'()*+,-./0123456789:;<=>?@ABCDEFGHIJKLMNOPQRSTUVWXYZ[\\]^_`abcdefghijklmnopqrstuvwxyz{|}~\u0000ÇüéâäàåçêëèïîìÄÅÉæÆôöòûùÿÖÜø£Ø×ƒáíóúñÑªº¿®¬½¼¡«»░▒▓│┤╡╢╖╕╣║╗╝╜╛┐└┴┬├─┼╞╟╚╔╩╦╠═╬╧╨╤╥╙╘╒╓╫╪┘┌█▄▌▐▀αβΓπΣσμτΦΘΩδ∞∅∈∩≡±≥≤⌠⌡÷≈°∙·√ⁿ²■\u0000"
            .indexOf(character);
         if (character > 0 && var2 != -1) {
            return this.charWidths[var2];
         } else if (this.glyphData[character] != 0) {
            int var3 = this.glyphData[character] >>> 4;
            int var4 = this.glyphData[character] & 15;
            var3 &= 15;
            var4++;
            return (var4 - var3) / 2 + 1;
         } else {
            return 0.0F;
         }
      }
   }

   public List<String> listFormattedStringToWidth(String string, double double2) {
      UnicodeFont.getRenderEntities();
      ArrayList var5 = new ArrayList();
      if (this.getTextWidth(string) > double2) {
         String[] var6 = string.split(" ");
         String var7 = "";
         char var8 = '\uffff';

         for (String var12 : var6) {
            for (int var13 = 0; var13 < var12.toCharArray().length; var13++) {
               char var14 = var12.toCharArray()[var13];
               if (var14 == 167 && var13 < var12.toCharArray().length - 1) {
                  var8 = var12.toCharArray()[var13 + 1];
               }
            }

            if (this.getTextWidth(var7 + var12 + " ") < double2) {
               var7 = var7 + var12 + " ";
            } else {
               var5.add(var7);
               var7 = "§" + var8 + var12 + " ";
            }
         }

         if (var7.length() > 0) {
            if (this.getTextWidth(var7) < double2) {
               var5.add("§" + var8 + var7 + " ");
               var7 = "";
            } else {
               for (String var17 : this.wrapFormattedStringToWidth(var7, double2)) {
                  var5.add(var17);
               }
            }
         }
      } else {
         var5.add(string);
      }

      return var5;
   }

   private void rebuildFontTextures() {
      this.regularTexture = this.createFontTexture(this.font.deriveFont(1), this.antiAliased, this.fractionalMetrics, this.regularGlyphBounds);
      this.boldTexture = this.createFontTexture(this.font.deriveFont(2), this.antiAliased, this.fractionalMetrics, this.boldGlyphBounds);
      this.boldItalicTexture = this.createFontTexture(this.font.deriveFont(3), this.antiAliased, this.fractionalMetrics, this.boldItalicGlyphBounds);
   }

   public String trimStringToWidth(String string, int integer, boolean boolean3) {
      UnicodeFont.getRenderEntities();
      StringBuilder var5 = new StringBuilder();
      float var6 = 0.0F;
      int var7 = boolean3 ? string.length() - 1 : 0;
      int var8 = boolean3 ? -1 : 1;
      boolean var9 = false;
      boolean var10 = false;

      for (int var11 = var7; var11 >= 0 && var11 < string.length() && var6 < integer; var11 += var8) {
         char var12 = string.charAt(var11);
         float var13 = this.getCharWidth(var12);
         if (var9) {
            var9 = false;
            if (var12 == 'l' || var12 == 'L') {
               var10 = true;
            } else if (var12 == 'r' || var12 == 'R') {
               var10 = false;
            }
         } else if (var13 < 0.0F) {
            var9 = true;
         } else {
            var6 += var13;
            if (var10) {
               var6++;
            }
         }

         if (var6 > integer) {
            break;
         }

         if (boolean3) {
            var5.insert(0, var12);
         } else {
            var5.append(var12);
         }
      }

      return var5.toString();
   }

   public float renderString(String string, float float2, float float3, int integer) {
      return this.drawString(string, float2, float3, integer, false);
   }

   @Override
   public int getTextWidth(String string) {
      if (string == null) {
         return 0;
      }

      int var3 = 0;
      GuiBounds[] var4 = this.charData;
      boolean var5 = false;
      boolean var6 = false;
      int var7 = string.length();

      for (int var8 = 0; var8 < var7; var8++) {
         char var9 = string.charAt(var8);
         if (var9 == 167 && var8 < var7) {
            int var10 = "0123456789abcdefklmnor".indexOf(var9);
            if (var10 < 16) {
               var5 = false;
               var6 = false;
            } else if (var10 == 17) {
               var5 = true;
               if (var6) {
                  var4 = this.boldItalicGlyphBounds;
               } else {
                  var4 = this.regularGlyphBounds;
               }
            } else if (var10 == 20) {
               var6 = true;
               if (var5) {
                  var4 = this.boldItalicGlyphBounds;
               } else {
                  var4 = this.boldGlyphBounds;
               }
            } else if (var10 == 21) {
               var5 = false;
               var6 = false;
               var4 = this.charData;
            }

            var8++;
         } else if (var9 < var4.length && var9 >= 0) {
            var3 += var4[var9].x - 8 + this.charSpacing;
         }
      }

      return var3 / 2;
   }

   public float drawString(String string, double double2, double double3, int integer, boolean boolean5) {
      UnicodeFont.getRenderEntities();
      double2--;
      if (string == null) {
         return 0.0F;
      }

      if (integer == 553648127) {
         integer = 16777215;
      }

      if ((integer & -67108864) == 0) {
         integer |= -16777216;
      }

      if (boolean5) {
         integer = (integer & 16579836) >> 2 | integer & 0xFF000000;
      }

      GuiBounds[] var9 = this.charData;
      float var10 = (integer >> 24 & 0xFF) / 255.0F;
      boolean var11 = false;
      boolean var12 = false;
      boolean var13 = false;
      boolean var14 = false;
      boolean var15 = false;
      boolean var16 = true;
      double2 *= 2.0;
      double3 = (double3 - 3.0) * 2.0;
      if (var16) {
         GL11.glPushMatrix();
         GlStateManager.scale(0.5, 0.5, 0.5);
         GlStateManager.enableBlend();
         GlStateManager.blendFunc(770, 771);
         GlStateManager.color((integer >> 16 & 0xFF) / 255.0F, (integer >> 8 & 0xFF) / 255.0F, (integer & 0xFF) / 255.0F, var10);
         int var17 = string.length();
         GlStateManager.enableTexture2D();
         GlStateManager.bindTexture(this.fontTexture.getGlTextureId());
         GlStateManager.clear(256);
         GL11.glBindTexture(3553, this.fontTexture.getGlTextureId());

         for (int var18 = 0; var18 < var17; var18++) {
            char var19 = string.charAt(var18);
            if (var19 == 167 && var18 < var17) {
               int var20 = 21;

               try {
                  var20 = "0123456789abcdefklmnor".indexOf(string.charAt(var18 + 1));
               } catch (Exception var22) {
                  var22.printStackTrace();
               }

               if (var20 >= 16) {
                  if (var20 == 16) {
                     var11 = true;
                  } else if (var20 == 17) {
                     var12 = true;
                     if (var13) {
                        GlStateManager.bindTexture(this.boldItalicTexture.getGlTextureId());
                        var9 = this.boldItalicGlyphBounds;
                     } else {
                        GlStateManager.bindTexture(this.regularTexture.getGlTextureId());
                        var9 = this.regularGlyphBounds;
                     }
                  } else if (var20 == 18) {
                     var14 = true;
                  } else if (var20 == 19) {
                     var15 = true;
                  } else if (var20 == 20) {
                     var13 = true;
                     if (var12) {
                        GlStateManager.bindTexture(this.boldItalicTexture.getGlTextureId());
                        var9 = this.boldItalicGlyphBounds;
                     } else {
                        GlStateManager.bindTexture(this.boldTexture.getGlTextureId());
                        var9 = this.boldGlyphBounds;
                     }
                  } else if (var20 == 21) {
                     var12 = false;
                     var13 = false;
                     var11 = false;
                     var15 = false;
                     var14 = false;
                     GlStateManager.color((integer >> 16 & 0xFF) / 255.0F, (integer >> 8 & 0xFF) / 255.0F, (integer & 0xFF) / 255.0F, var10);
                     GlStateManager.bindTexture(this.fontTexture.getGlTextureId());
                     var9 = this.charData;
                  }
               } else {
                  var12 = false;
                  var13 = false;
                  var11 = false;
                  var15 = false;
                  var14 = false;
                  GlStateManager.bindTexture(this.fontTexture.getGlTextureId());
                  var9 = this.charData;
                  if (var20 < 0 || var20 > 15) {
                     var20 = 15;
                  }

                  if (boolean5) {
                     var20 += 16;
                  }

                  int var21 = this.colorCodes[var20];
                  GlStateManager.color((var21 >> 16 & 0xFF) / 255.0F, (var21 >> 8 & 0xFF) / 255.0F, (var21 & 0xFF) / 255.0F, var10);
               }

               var18++;
            } else if (var19 < var9.length && var19 >= 0) {
               GL11.glBegin(4);
               this.drawCharacter(var9, var19, (float)double2, (float)double3);
               GL11.glEnd();
               if (var14) {
                  this.drawLine(double2, double3 + var9[var19].width / 2, double2 + var9[var19].x - 8.0, double3 + var9[var19].width / 2, 1.0F);
               }

               if (var15) {
                  this.drawLine(double2, double3 + var9[var19].width - 2.0, double2 + var9[var19].x - 8.0, double3 + var9[var19].width - 2.0, 1.0F);
               }

               double2 += var9[var19].x - 8 + this.charSpacing;
            }
         }

         GL11.glHint(3154, 4352);
         GL11.glHint(3155, 4352);
         GL11.glPopMatrix();
      }

      return (float)double2 / 2.0F;
   }

   public List<String> wrapFormattedStringToWidth(String string, double double2) {
      UnicodeFont.getRenderEntities();
      ArrayList var5 = new ArrayList();
      String var6 = "";
      char var7 = '\uffff';
      char[] var8 = string.toCharArray();

      for (int var9 = 0; var9 < var8.length; var9++) {
         char var10 = var8[var9];
         if (var10 == 167 && var9 < var8.length - 1) {
            var7 = var8[var9 + 1];
         }

         if (this.getTextWidth(var6 + var10) < double2) {
            var6 = var6 + var10;
         } else {
            var5.add(var6);
            var6 = "§" + var7 + var10;
         }
      }

      if (var6.length() > 0) {
         var5.add(var6);
      }

      return var5;
   }

   @Override
   public void setFont(Font font) {
      super.setFont(font);
      this.rebuildFontTextures();
   }

   public float drawStringAt(String string, double double2, double double3, int integer) {
      float var7 = this.drawString(string, double2 + 0.5, double3 + 0.5, integer, true);
      return Math.max(var7, this.drawString(string, double2, double3, integer, false));
   }

   public int m_public(String string) {
      if (string == null) {
         return 0;
      }

      int var3 = 0;
      GuiBounds[] var4 = this.charData;
      boolean var5 = false;
      boolean var6 = false;
      int var7 = string.length();

      for (int var8 = 0; var8 < var7; var8++) {
         char var9 = string.charAt(var8);
         if (var9 == 167 && var8 < var7) {
            int var10 = "0123456789abcdefklmnor".indexOf(var9);
            if (var10 < 16) {
               var5 = false;
               var6 = false;
            } else if (var10 == 17) {
               var5 = true;
               if (var6) {
                  var4 = this.boldItalicGlyphBounds;
               } else {
                  var4 = this.regularGlyphBounds;
               }
            } else if (var10 == 20) {
               var6 = true;
               if (var5) {
                  var4 = this.boldItalicGlyphBounds;
               } else {
                  var4 = this.boldGlyphBounds;
               }
            } else if (var10 == 21) {
               var5 = false;
               var6 = false;
               var4 = this.charData;
            }

            var8++;
         } else if (var9 < var4.length && var9 >= 0) {
            var3 += var4[var9].x - 8 + this.charSpacing;
         }
      }

      return var3 / 2;
   }

   public UnicodeFontRenderer(Font font, boolean boolean2, boolean boolean3) {
      super(font, boolean2, boolean3);
      this.boldGlyphBounds = new GuiBounds[256];
      this.boldItalicGlyphBounds = new GuiBounds[256];
      this.glyphData = new byte[65536];
      this.charWidths = new float[256];
      this.refreshGlyphs();
      this.rebuildFontTextures();
   }

   public String trimString(String string, int integer) {
      return this.trimStringToWidth(string, integer, false);
   }

   public float drawStringWithShadow(String string, float float2, float float3, int integer) {
      float var5 = this.drawString(string, float2 - this.getTextWidth(string) / 2.0 + 0.5, float3 + 0.5, integer, true);
      return this.renderString(string, float2 - this.getTextWidth(string) / 2.0F, float3, integer);
   }
}
