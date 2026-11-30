package optifine;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import net.minecraft.util.ResourceLocation;
import optifine.Config;

public class FontUtils {
   public static Properties readFontProperties(ResourceLocation resourcelocation) {
      String s = resourcelocation.getResourcePath();
      Properties properties = new Properties();
      String s1 = ".png";
      if(!s.endsWith(s1)) {
         return properties;
      } else {
         String s2 = s.substring(0, s.length() - s1.length()) + ".properties";

         try {
            ResourceLocation resourcelocation1 = new ResourceLocation(resourcelocation.getResourceDomain(), s2);
            InputStream inputstream = Config.getResourceStream(Config.getResourceManager(), resourcelocation1);
            if(inputstream == null) {
               return properties;
            }

            Config.log("Loading " + s2);
            properties.load(inputstream);
         } catch (FileNotFoundException var7) {
            ;
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }

         return properties;
      }
   }

   public static void readCustomCharWidths(Properties properties, float[] afloat) {
      for(String s : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String s1 = "width.";
         if(s.startsWith(s1)) {
            String s2 = s.substring(s1.length());
            int i = Config.parseInt(s2, -1);
            if(i >= 0 && i < afloat.length) {
               String s3 = properties.getProperty(s);
               float f = Config.parseFloat(s3, -1.0F);
               if(f >= 0.0F) {
                  afloat[i] = f;
               }
            }
         }
      }

   }

   public static float readFloat(Properties properties, String s, float f) {
      String s1 = properties.getProperty(s);
      if(s1 == null) {
         return f;
      } else {
         float f1 = Config.parseFloat(s1, Float.MIN_VALUE);
         if(f1 == Float.MIN_VALUE) {
            Config.warn("Invalid value for " + s + ": " + s1);
            return f;
         } else {
            return f1;
         }
      }
   }

   public static boolean readBoolean(Properties properties, String s, boolean flag) {
      String s1 = properties.getProperty(s);
      if(s1 == null) {
         return flag;
      } else {
         String s2 = s1.toLowerCase().trim();
         if(!s2.equals("true") && !s2.equals("on")) {
            if(!s2.equals("false") && !s2.equals("off")) {
               Config.warn("Invalid value for " + s + ": " + s1);
               return flag;
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   public static ResourceLocation getHdFontLocation(ResourceLocation resourcelocation) {
      if(!Config.isCustomFonts()) {
         return resourcelocation;
      } else if(resourcelocation == null) {
         return resourcelocation;
      } else if(!Config.isMinecraftThread()) {
         return resourcelocation;
      } else {
         String s = resourcelocation.getResourcePath();
         String s1 = "textures/";
         String s2 = "mcpatcher/";
         if(!s.startsWith(s1)) {
            return resourcelocation;
         } else {
            s = s.substring(s1.length());
            s = s2 + s;
            ResourceLocation resourcelocation1 = new ResourceLocation(resourcelocation.getResourceDomain(), s);
            return Config.hasResource(Config.getResourceManager(), resourcelocation1)?resourcelocation1:resourcelocation;
         }
      }
   }
}
