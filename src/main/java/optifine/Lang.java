package optifine;

import com.google.common.base.Splitter;
import com.google.common.collect.Iterables;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import org.apache.commons.io.Charsets;
import org.apache.commons.io.IOUtils;

public class Lang {
   private static final Splitter splitter = Splitter.on('=').limit(2);
   private static final Pattern pattern = Pattern.compile("%(\\d+\\$)?[\\d\\.]*[df]");

   public static void resourcesReloaded() {
      Map map = I18n.getLocaleProperties();
      ArrayList arraylist = new ArrayList();
      String s = "optifine/lang/";
      String s1 = "en_US";
      String s2 = ".lang";
      arraylist.add(s + s1 + s2);
      if(!Config.getGameSettings().language.equals(s1)) {
         arraylist.add(s + Config.getGameSettings().language + s2);
      }

      String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
      loadResources(Config.getDefaultResourcePack(), astring, map);
      IResourcePack[] airesourcepack = Config.getResourcePacks();

      for(int i = 0; i < airesourcepack.length; ++i) {
         IResourcePack iresourcepack = airesourcepack[i];
         loadResources(iresourcepack, astring, map);
      }

   }

   private static void loadResources(IResourcePack iresourcepack, String[] astring, Map map) {
      try {
         for(int i = 0; i < astring.length; ++i) {
            String s = astring[i];
            ResourceLocation resourcelocation = new ResourceLocation(s);
            if(iresourcepack.resourceExists(resourcelocation)) {
               InputStream inputstream = iresourcepack.getInputStream(resourcelocation);
               if(inputstream != null) {
                  loadLocaleData(inputstream, map);
               }
            }
         }
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }

   }

   public static void loadLocaleData(InputStream inputstream, Map map) throws IOException {
      for(String s : IOUtils.readLines(inputstream, Charsets.UTF_8)) {
         if(!s.isEmpty() && s.charAt(0) != 35) {
            String[] astring = (String[])((String[])Iterables.toArray(splitter.split(s), String.class));
            if(astring != null && astring.length == 2) {
               String s1 = astring[0];
               String s2 = pattern.matcher(astring[1]).replaceAll("%$1s");
               map.put(s1, s2);
            }
         }
      }

   }

   public static String get(String s) {
      return I18n.format(s, new Object[0]);
   }

   public static String get(String s, String s1) {
      String s2 = I18n.format(s, new Object[0]);
      return s2 != null && !s2.equals(s)?s2:s1;
   }

   public static String getOn() {
      return I18n.format("options.on", new Object[0]);
   }

   public static String getOff() {
      return I18n.format("options.off", new Object[0]);
   }

   public static String getFast() {
      return I18n.format("options.graphics.fast", new Object[0]);
   }

   public static String getFancy() {
      return I18n.format("options.graphics.fancy", new Object[0]);
   }

   public static String getDefault() {
      return I18n.format("generator.default", new Object[0]);
   }
}
