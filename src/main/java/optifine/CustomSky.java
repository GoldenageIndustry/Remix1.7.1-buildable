package optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.World;
import optifine.Blender;
import optifine.Config;
import optifine.CustomSkyLayer;
import optifine.TextureUtils;

public class CustomSky {
   private static CustomSkyLayer[][] worldSkyLayers = (CustomSkyLayer[][])null;

   public static void reset() {
      worldSkyLayers = (CustomSkyLayer[][])null;
   }

   public static void update() {
      reset();
      if(Config.isCustomSky()) {
         worldSkyLayers = readCustomSkies();
      }
   }

   private static CustomSkyLayer[][] readCustomSkies() {
      CustomSkyLayer[][] acustomskylayer = new CustomSkyLayer[10][0];
      String s = "mcpatcher/sky/world";
      int i = -1;

      for(int j = 0; j < acustomskylayer.length; ++j) {
         String s1 = s + j + "/sky";
         ArrayList arraylist = new ArrayList();

         for(int k = 1; k < 1000; ++k) {
            String s2 = s1 + k + ".properties";

            try {
               ResourceLocation resourcelocation = new ResourceLocation(s2);
               InputStream inputstream = Config.getResourceStream(resourcelocation);
               if(inputstream == null) {
                  break;
               }

               Properties properties = new Properties();
               properties.load(inputstream);
               inputstream.close();
               Config.dbg("CustomSky properties: " + s2);
               String s3 = s1 + k + ".png";
               CustomSkyLayer customskylayer = new CustomSkyLayer(properties, s3);
               if(customskylayer.isValid(s2)) {
                  ResourceLocation resourcelocation1 = new ResourceLocation(customskylayer.source);
                  ITextureObject itextureobject = TextureUtils.getTexture(resourcelocation1);
                  if(itextureobject == null) {
                     Config.log("CustomSky: Texture not found: " + resourcelocation1);
                  } else {
                     customskylayer.textureId = itextureobject.getGlTextureId();
                     arraylist.add(customskylayer);
                     inputstream.close();
                  }
               }
            } catch (FileNotFoundException var15) {
               break;
            } catch (IOException ioexception) {
               ioexception.printStackTrace();
            }
         }

         if(arraylist.size() > 0) {
            CustomSkyLayer[] acustomskylayer2 = (CustomSkyLayer[])((CustomSkyLayer[])arraylist.toArray(new CustomSkyLayer[arraylist.size()]));
            acustomskylayer[j] = acustomskylayer2;
            i = j;
         }
      }

      if(i < 0) {
         return (CustomSkyLayer[][])null;
      } else {
         int l = i + 1;
         CustomSkyLayer[][] acustomskylayer1 = new CustomSkyLayer[l][0];

         for(int i1 = 0; i1 < acustomskylayer1.length; ++i1) {
            acustomskylayer1[i1] = acustomskylayer[i1];
         }

         return acustomskylayer1;
      }
   }

   public static void renderSky(World world, TextureManager var1, float f) {
      if(worldSkyLayers != null) {
         int i = world.provider.getDimensionId();
         if(i >= 0 && i < worldSkyLayers.length) {
            CustomSkyLayer[] acustomskylayer = worldSkyLayers[i];
            if(acustomskylayer != null) {
               long j = world.getWorldTime();
               int k = (int)(j % 24000L);
               float f1 = world.getCelestialAngle(f);
               float f2 = world.getRainStrength(f);
               float f3 = world.getThunderStrength(f);
               if(f2 > 0.0F) {
                  f3 /= f2;
               }

               for(int l = 0; l < acustomskylayer.length; ++l) {
                  CustomSkyLayer customskylayer = acustomskylayer[l];
                  if(customskylayer.isActive(world, k)) {
                     customskylayer.render(world, k, f1, f2, f3);
                  }
               }

               float f4 = 1.0F - f2;
               Blender.clearBlend(f4);
            }
         }
      }
   }

   public static boolean hasSkyLayers(World world) {
      if(worldSkyLayers == null) {
         return false;
      } else {
         int i = world.provider.getDimensionId();
         if(i >= 0 && i < worldSkyLayers.length) {
            CustomSkyLayer[] acustomskylayer = worldSkyLayers[i];
            return acustomskylayer == null?false:acustomskylayer.length > 0;
         } else {
            return false;
         }
      }
   }
}
