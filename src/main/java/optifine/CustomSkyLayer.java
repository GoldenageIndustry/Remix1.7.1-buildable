package optifine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.entity.Entity;
import net.minecraft.util.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.BiomeGenBase;
import optifine.Blender;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.Matches;
import optifine.NumUtils;
import optifine.RangeListInt;
import optifine.SmoothFloat;
import optifine.TextureUtils;

public class CustomSkyLayer {
   public String source = null;
   private int startFadeIn = -1;
   private int endFadeIn = -1;
   private int startFadeOut = -1;
   private int endFadeOut = -1;
   private int blend = 1;
   private boolean rotate = false;
   private float speed = 1.0F;
   private float[] axis;
   private RangeListInt days;
   private int daysLoop;
   private boolean weatherClear;
   private boolean weatherRain;
   private boolean weatherThunder;
   public BiomeGenBase[] biomes;
   public RangeListInt heights;
   private float transition;
   private SmoothFloat smoothPositionBrightness;
   public int textureId;
   private World lastWorld;
   public static final float[] DEFAULT_AXIS = new float[]{1.0F, 0.0F, 0.0F};
   private static final String WEATHER_CLEAR = "clear";
   private static final String WEATHER_RAIN = "rain";
   private static final String WEATHER_THUNDER = "thunder";

   public CustomSkyLayer(Properties properties, String s) {
      this.axis = DEFAULT_AXIS;
      this.days = null;
      this.daysLoop = 8;
      this.weatherClear = true;
      this.weatherRain = false;
      this.weatherThunder = false;
      this.biomes = null;
      this.heights = null;
      this.transition = 1.0F;
      this.smoothPositionBrightness = null;
      this.textureId = -1;
      this.lastWorld = null;
      ConnectedParser connectedparser = new ConnectedParser("CustomSky");
      this.source = properties.getProperty("source", s);
      this.startFadeIn = this.parseTime(properties.getProperty("startFadeIn"));
      this.endFadeIn = this.parseTime(properties.getProperty("endFadeIn"));
      this.startFadeOut = this.parseTime(properties.getProperty("startFadeOut"));
      this.endFadeOut = this.parseTime(properties.getProperty("endFadeOut"));
      this.blend = Blender.parseBlend(properties.getProperty("blend"));
      this.rotate = this.parseBoolean(properties.getProperty("rotate"), true);
      this.speed = this.parseFloat(properties.getProperty("speed"), 1.0F);
      this.axis = this.parseAxis(properties.getProperty("axis"), DEFAULT_AXIS);
      this.days = connectedparser.parseRangeListInt(properties.getProperty("days"));
      this.daysLoop = connectedparser.parseInt(properties.getProperty("daysLoop"), 8);
      List list = this.parseWeatherList(properties.getProperty("weather", "clear"));
      this.weatherClear = list.contains("clear");
      this.weatherRain = list.contains("rain");
      this.weatherThunder = list.contains("thunder");
      this.biomes = connectedparser.parseBiomes(properties.getProperty("biomes"));
      this.heights = connectedparser.parseRangeListInt(properties.getProperty("heights"));
      this.transition = this.parseFloat(properties.getProperty("transition"), 1.0F);
   }

   private List<String> parseWeatherList(String s) {
      List list = Arrays.asList(new String[]{"clear", "rain", "thunder"});
      ArrayList arraylist = new ArrayList();
      String[] astring = Config.tokenize(s, " ");

      for(int i = 0; i < astring.length; ++i) {
         String s1 = astring[i];
         if(!list.contains(s1)) {
            Config.warn("Unknown weather: " + s1);
         } else {
            arraylist.add(s1);
         }
      }

      return arraylist;
   }

   private int parseTime(String s) {
      if(s == null) {
         return -1;
      } else {
         String[] astring = Config.tokenize(s, ":");
         if(astring.length != 2) {
            Config.warn("Invalid time: " + s);
            return -1;
         } else {
            String s1 = astring[0];
            String s2 = astring[1];
            int i = Config.parseInt(s1, -1);
            int j = Config.parseInt(s2, -1);
            if(i >= 0 && i <= 23 && j >= 0 && j <= 59) {
               i = i - 6;
               if(i < 0) {
                  i += 24;
               }

               int k = i * 1000 + (int)((double)j / 60.0D * 1000.0D);
               return k;
            } else {
               Config.warn("Invalid time: " + s);
               return -1;
            }
         }
      }
   }

   private boolean parseBoolean(String s, boolean flag) {
      if(s == null) {
         return flag;
      } else if(s.toLowerCase().equals("true")) {
         return true;
      } else if(s.toLowerCase().equals("false")) {
         return false;
      } else {
         Config.warn("Unknown boolean: " + s);
         return flag;
      }
   }

   private float parseFloat(String s, float f) {
      if(s == null) {
         return f;
      } else {
         float f1 = Config.parseFloat(s, Float.MIN_VALUE);
         if(f1 == Float.MIN_VALUE) {
            Config.warn("Invalid value: " + s);
            return f;
         } else {
            return f1;
         }
      }
   }

   private float[] parseAxis(String s, float[] afloat) {
      if(s == null) {
         return afloat;
      } else {
         String[] astring = Config.tokenize(s, " ");
         if(astring.length != 3) {
            Config.warn("Invalid axis: " + s);
            return afloat;
         } else {
            float[] afloat1 = new float[3];

            for(int i = 0; i < astring.length; ++i) {
               afloat1[i] = Config.parseFloat(astring[i], Float.MIN_VALUE);
               if(afloat1[i] == Float.MIN_VALUE) {
                  Config.warn("Invalid axis: " + s);
                  return afloat;
               }

               if(afloat1[i] < -1.0F || afloat1[i] > 1.0F) {
                  Config.warn("Invalid axis values: " + s);
                  return afloat;
               }
            }

            float f2 = afloat1[0];
            float f = afloat1[1];
            float f1 = afloat1[2];
            if(f2 * f2 + f * f + f1 * f1 < 1.0E-5F) {
               Config.warn("Invalid axis values: " + s);
               return afloat;
            } else {
               float[] afloat2 = new float[]{f1, f, -f2};
               return afloat2;
            }
         }
      }
   }

   public boolean isValid(String s) {
      if(this.source == null) {
         Config.warn("No source texture: " + s);
         return false;
      } else {
         this.source = TextureUtils.fixResourcePath(this.source, TextureUtils.getBasePath(s));
         if(this.startFadeIn >= 0 && this.endFadeIn >= 0 && this.endFadeOut >= 0) {
            int i = this.normalizeTime(this.endFadeIn - this.startFadeIn);
            if(this.startFadeOut < 0) {
               this.startFadeOut = this.normalizeTime(this.endFadeOut - i);
               if(this.timeBetween(this.startFadeOut, this.startFadeIn, this.endFadeIn)) {
                  this.startFadeOut = this.endFadeIn;
               }
            }

            int j = this.normalizeTime(this.startFadeOut - this.endFadeIn);
            int k = this.normalizeTime(this.endFadeOut - this.startFadeOut);
            int l = this.normalizeTime(this.startFadeIn - this.endFadeOut);
            int i1 = i + j + k + l;
            if(i1 != 24000) {
               Config.warn("Invalid fadeIn/fadeOut times, sum is not 24h: " + i1);
               return false;
            } else if(this.speed < 0.0F) {
               Config.warn("Invalid speed: " + this.speed);
               return false;
            } else if(this.daysLoop <= 0) {
               Config.warn("Invalid daysLoop: " + this.daysLoop);
               return false;
            } else {
               return true;
            }
         } else {
            Config.warn("Invalid times, required are: startFadeIn, endFadeIn and endFadeOut.");
            return false;
         }
      }
   }

   private int normalizeTime(int i) {
      while(i >= 24000) {
         i -= 24000;
      }

      while(i < 0) {
         i += 24000;
      }

      return i;
   }

   public void render(World world, int i, float f, float f1, float f2) {
      float f3 = this.getPositionBrightness(world);
      float f4 = this.getWeatherBrightness(f1, f2);
      float f5 = this.getFadeBrightness(i);
      float f6 = f3 * f4 * f5;
      f6 = Config.limit(f6, 0.0F, 1.0F);
      if(f6 >= 1.0E-4F) {
         GlStateManager.bindTexture(this.textureId);
         Blender.setupBlend(this.blend, f6);
         GlStateManager.pushMatrix();
         if(this.rotate) {
            float f7 = 0.0F;
            if(this.speed != (float)Math.round(this.speed)) {
               long j = (world.getWorldTime() + 18000L) / 24000L;
               double d0 = (double)(this.speed % 1.0F);
               double d1 = (double)j * d0;
               f7 = (float)(d1 % 1.0D);
            }

            GlStateManager.rotate(360.0F * (f7 + f * this.speed), this.axis[0], this.axis[1], this.axis[2]);
         }

         Tessellator tessellator = Tessellator.getInstance();
         GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.rotate(-90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 4);
         GlStateManager.pushMatrix();
         GlStateManager.rotate(90.0F, 1.0F, 0.0F, 0.0F);
         this.renderSide(tessellator, 1);
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         GlStateManager.rotate(-90.0F, 1.0F, 0.0F, 0.0F);
         this.renderSide(tessellator, 0);
         GlStateManager.popMatrix();
         GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 5);
         GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 2);
         GlStateManager.rotate(90.0F, 0.0F, 0.0F, 1.0F);
         this.renderSide(tessellator, 3);
         GlStateManager.popMatrix();
      }
   }

   private float getPositionBrightness(World world) {
      if(this.biomes == null && this.heights == null) {
         return 1.0F;
      } else {
         float f = this.getPositionBrightnessRaw(world);
         if(this.smoothPositionBrightness == null) {
            this.smoothPositionBrightness = new SmoothFloat(f, this.transition);
         }

         f = this.smoothPositionBrightness.getSmoothValue(f);
         return f;
      }
   }

   private float getPositionBrightnessRaw(World world) {
      Entity entity = Minecraft.getMinecraft().getRenderViewEntity();
      if(entity == null) {
         return 0.0F;
      } else {
         BlockPos blockpos = entity.getPosition();
         if(this.biomes != null) {
            BiomeGenBase biomegenbase = world.getBiomeGenForCoords(blockpos);
            if(biomegenbase == null) {
               return 0.0F;
            }

            if(!Matches.biome(biomegenbase, this.biomes)) {
               return 0.0F;
            }
         }

         return this.heights != null && !this.heights.isInRange(blockpos.getY())?0.0F:1.0F;
      }
   }

   private float getWeatherBrightness(float f, float f1) {
      float f2 = 1.0F - f;
      float f3 = f - f1;
      float f4 = 0.0F;
      if(this.weatherClear) {
         f4 += f2;
      }

      if(this.weatherRain) {
         f4 += f3;
      }

      if(this.weatherThunder) {
         f4 += f1;
      }

      f4 = NumUtils.limit(f4, 0.0F, 1.0F);
      return f4;
   }

   private float getFadeBrightness(int i) {
      if(this.timeBetween(i, this.startFadeIn, this.endFadeIn)) {
         int l = this.normalizeTime(this.endFadeIn - this.startFadeIn);
         int i1 = this.normalizeTime(i - this.startFadeIn);
         return (float)i1 / (float)l;
      } else if(this.timeBetween(i, this.endFadeIn, this.startFadeOut)) {
         return 1.0F;
      } else if(this.timeBetween(i, this.startFadeOut, this.endFadeOut)) {
         int j = this.normalizeTime(this.endFadeOut - this.startFadeOut);
         int k = this.normalizeTime(i - this.startFadeOut);
         return 1.0F - (float)k / (float)j;
      } else {
         return 0.0F;
      }
   }

   private void renderSide(Tessellator tessellator, int i) {
      WorldRenderer worldrenderer = tessellator.getWorldRenderer();
      double d0 = (double)(i % 3) / 3.0D;
      double d1 = (double)(i / 3) / 2.0D;
      worldrenderer.begin(7, DefaultVertexFormats.POSITION_TEX);
      worldrenderer.pos(-100.0D, -100.0D, -100.0D).tex(d0, d1).endVertex();
      worldrenderer.pos(-100.0D, -100.0D, 100.0D).tex(d0, d1 + 0.5D).endVertex();
      worldrenderer.pos(100.0D, -100.0D, 100.0D).tex(d0 + 0.3333333333333333D, d1 + 0.5D).endVertex();
      worldrenderer.pos(100.0D, -100.0D, -100.0D).tex(d0 + 0.3333333333333333D, d1).endVertex();
      tessellator.draw();
   }

   public boolean isActive(World world, int i) {
      if(world != this.lastWorld) {
         this.lastWorld = world;
         this.smoothPositionBrightness = null;
      }

      if(this.timeBetween(i, this.endFadeOut, this.startFadeIn)) {
         return false;
      } else {
         if(this.days != null) {
            long j = world.getWorldTime();

            long k;
            for(k = j - (long)this.startFadeIn; k < 0L; k += (long)(24000 * this.daysLoop)) {
               ;
            }

            int l = (int)(k / 24000L);
            int i1 = l % this.daysLoop;
            if(!this.days.isInRange(i1)) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean timeBetween(int i, int j, int k) {
      return j <= k?i >= j && i <= k:i >= j || i <= k;
   }

   public String toString() {
      return "" + this.source + ", " + this.startFadeIn + "-" + this.endFadeIn + " " + this.startFadeOut + "-" + this.endFadeOut;
   }
}
