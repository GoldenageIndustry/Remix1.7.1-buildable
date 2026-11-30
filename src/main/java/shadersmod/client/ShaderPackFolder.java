package shadersmod.client;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import optifine.StrUtils;
import shadersmod.client.IShaderPack;

public class ShaderPackFolder implements IShaderPack {
   protected File packFile;

   public ShaderPackFolder(String var1, File file1) {
      this.packFile = file1;
   }

   public void close() {
   }

   public InputStream getResourceAsStream(String s) {
      try {
         String s1 = StrUtils.removePrefixSuffix(s, "/", "/");
         File file1 = new File(this.packFile, s1);
         return !file1.exists()?null:new BufferedInputStream(new FileInputStream(file1));
      } catch (Exception var4) {
         return null;
      }
   }

   public boolean hasDirectory(String s) {
      File file1 = new File(this.packFile, s.substring(1));
      return !file1.exists()?false:file1.isDirectory();
   }

   public String getName() {
      return this.packFile.getName();
   }
}
