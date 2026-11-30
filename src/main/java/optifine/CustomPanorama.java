package optifine;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Properties;
import java.util.Random;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import optifine.CustomPanoramaProperties;
import optifine.MathUtils;

public class CustomPanorama {
   private static CustomPanoramaProperties customPanoramaProperties = null;
   private static final Random random = new Random();

   public static CustomPanoramaProperties getCustomPanoramaProperties() {
      return customPanoramaProperties;
   }

   public static void update() {
      customPanoramaProperties = null;
      String[] astring = getPanoramaFolders();
      if(astring.length > 1) {
         Properties[] aproperties = getPanoramaProperties(astring);
         int[] aint = getWeights(aproperties);
         int i = getRandomIndex(aint);
         String s = astring[i];
         Properties properties = aproperties[i];
         if(properties == null) {
            properties = aproperties[0];
         }

         if(properties == null) {
            properties = new Properties();
         }

         CustomPanoramaProperties custompanoramaproperties = new CustomPanoramaProperties(s, properties);
         customPanoramaProperties = custompanoramaproperties;
      }
   }

   private static String[] getPanoramaFolders() {
      ArrayList arraylist = new ArrayList();
      arraylist.add("textures/gui/title/background");

      for(int i = 0; i < 100; ++i) {
         String s = "optifine/gui/background" + i;
         String s1 = s + "/panorama_0.png";
         ResourceLocation resourcelocation = new ResourceLocation(s1);
         if(Config.hasResource(resourcelocation)) {
            arraylist.add(s);
         }
      }

      String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
      return astring;
   }

   private static Properties[] getPanoramaProperties(String[] astring) {
      Properties[] aproperties = new Properties[astring.length];

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         if(i == 0) {
            s = "optifine/gui";
         } else {
            Config.dbg("CustomPanorama: " + s);
         }

         ResourceLocation resourcelocation = new ResourceLocation(s + "/background.properties");

         try {
            InputStream inputstream = Config.getResourceStream(resourcelocation);
            if(inputstream != null) {
               Properties properties = new Properties();
               properties.load(inputstream);
               Config.dbg("CustomPanorama: " + resourcelocation.getResourcePath());
               aproperties[i] = properties;
               inputstream.close();
            }
         } catch (IOException var7) {
            ;
         }
      }

      return aproperties;
   }

   private static int[] getWeights(Properties[] aproperties) {
      int[] aint = new int[aproperties.length];

      for(int i = 0; i < aint.length; ++i) {
         Properties properties = aproperties[i];
         if(properties == null) {
            properties = aproperties[0];
         }

         if(properties == null) {
            aint[i] = 1;
         } else {
            String s = properties.getProperty("weight", (String)null);
            aint[i] = Config.parseInt(s, 1);
         }
      }

      return aint;
   }

   private static int getRandomIndex(int[] aint) {
      int i = MathUtils.getSum(aint);
      int j = random.nextInt(i);
      int k = 0;

      for(int l = 0; l < aint.length; ++l) {
         k += aint[l];
         if(k > j) {
            return l;
         }
      }

      return aint.length - 1;
   }
}
