package optifine;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import net.minecraft.client.resources.AbstractResourcePack;
import net.minecraft.client.resources.DefaultResourcePack;
import net.minecraft.client.resources.IResourcePack;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import optifine.StrUtils;

public class ResUtils {
   public static String[] collectFiles(String s, String s1) {
      return collectFiles(new String[]{s}, new String[]{s1});
   }

   public static String[] collectFiles(String[] astring, String[] astring1) {
      LinkedHashSet linkedhashset = new LinkedHashSet();
      IResourcePack[] airesourcepack = Config.getResourcePacks();

      for(int i = 0; i < airesourcepack.length; ++i) {
         IResourcePack iresourcepack = airesourcepack[i];
         String[] astring2 = collectFiles(iresourcepack, (String[])astring, (String[])astring1, (String[])null);
         linkedhashset.addAll(Arrays.asList(astring2));
      }

      String[] astring3 = (String[])linkedhashset.toArray(new String[linkedhashset.size()]);
      return astring3;
   }

   public static String[] collectFiles(IResourcePack iresourcepack, String s, String s1, String[] astring) {
      return collectFiles(iresourcepack, new String[]{s}, new String[]{s1}, astring);
   }

   public static String[] collectFiles(IResourcePack iresourcepack, String[] astring, String[] astring1) {
      return collectFiles(iresourcepack, (String[])astring, (String[])astring1, (String[])null);
   }

   public static String[] collectFiles(IResourcePack iresourcepack, String[] astring, String[] astring1, String[] astring2) {
      if(iresourcepack instanceof DefaultResourcePack) {
         return collectFilesFixed(iresourcepack, astring2);
      } else if(!(iresourcepack instanceof AbstractResourcePack)) {
         Config.warn("Unknown resource pack type: " + iresourcepack);
         return new String[0];
      } else {
         AbstractResourcePack abstractresourcepack = (AbstractResourcePack)iresourcepack;
         File file1 = abstractresourcepack.resourcePackFile;
         if(file1 == null) {
            return new String[0];
         } else if(file1.isDirectory()) {
            return collectFilesFolder(file1, "", astring, astring1);
         } else if(file1.isFile()) {
            return collectFilesZIP(file1, astring, astring1);
         } else {
            Config.warn("Unknown resource pack file: " + file1);
            return new String[0];
         }
      }
   }

   private static String[] collectFilesFixed(IResourcePack iresourcepack, String[] astring) {
      if(astring == null) {
         return new String[0];
      } else {
         ArrayList arraylist = new ArrayList();

         for(int i = 0; i < astring.length; ++i) {
            String s = astring[i];
            ResourceLocation resourcelocation = new ResourceLocation(s);
            if(iresourcepack.resourceExists(resourcelocation)) {
               arraylist.add(s);
            }
         }

         String[] astring1 = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
         return astring1;
      }
   }

   private static String[] collectFilesFolder(File file1, String s, String[] astring, String[] astring1) {
      ArrayList arraylist = new ArrayList();
      String s1 = "assets/minecraft/";
      File[] afile = file1.listFiles();
      if(afile == null) {
         return new String[0];
      } else {
         for(int i = 0; i < afile.length; ++i) {
            File file2 = afile[i];
            if(file2.isFile()) {
               String s4 = s + file2.getName();
               if(s4.startsWith(s1)) {
                  s4 = s4.substring(s1.length());
                  if(StrUtils.startsWith(s4, astring) && StrUtils.endsWith(s4, astring1)) {
                     arraylist.add(s4);
                  }
               }
            } else if(file2.isDirectory()) {
               String s2 = s + file2.getName() + "/";
               String[] astring2 = collectFilesFolder(file2, s2, astring, astring1);

               for(int j = 0; j < astring2.length; ++j) {
                  String s3 = astring2[j];
                  arraylist.add(s3);
               }
            }
         }

         String[] astring3 = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
         return astring3;
      }
   }

   private static String[] collectFilesZIP(File file1, String[] astring, String[] astring1) {
      ArrayList arraylist = new ArrayList();
      String s = "assets/minecraft/";

      try {
         ZipFile zipfile = new ZipFile(file1);
         Enumeration enumeration = zipfile.entries();

         while(enumeration.hasMoreElements()) {
            ZipEntry zipentry = (ZipEntry)enumeration.nextElement();
            String s1 = zipentry.getName();
            if(s1.startsWith(s)) {
               s1 = s1.substring(s.length());
               if(StrUtils.startsWith(s1, astring) && StrUtils.endsWith(s1, astring1)) {
                  arraylist.add(s1);
               }
            }
         }

         zipfile.close();
         String[] astring2 = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
         return astring2;
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
         return new String[0];
      }
   }

   private static boolean isLowercase(String s) {
      return s.equals(s.toLowerCase(Locale.ROOT));
   }
}
