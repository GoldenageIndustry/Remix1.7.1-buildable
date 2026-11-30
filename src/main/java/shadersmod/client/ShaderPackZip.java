package shadersmod.client;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import optifine.StrUtils;
import shadersmod.client.IShaderPack;

public class ShaderPackZip implements IShaderPack {
   protected File packFile;
   protected ZipFile packZipFile;

   public ShaderPackZip(String var1, File file1) {
      this.packFile = file1;
      this.packZipFile = null;
   }

   public void close() {
      if(this.packZipFile != null) {
         try {
            this.packZipFile.close();
         } catch (Exception var2) {
            ;
         }

         this.packZipFile = null;
      }
   }

   public InputStream getResourceAsStream(String s) {
      try {
         if(this.packZipFile == null) {
            this.packZipFile = new ZipFile(this.packFile);
         }

         String s1 = StrUtils.removePrefix(s, "/");
         ZipEntry zipentry = this.packZipFile.getEntry(s1);
         return zipentry == null?null:this.packZipFile.getInputStream(zipentry);
      } catch (Exception var4) {
         return null;
      }
   }

   public boolean hasDirectory(String s) {
      try {
         if(this.packZipFile == null) {
            this.packZipFile = new ZipFile(this.packFile);
         }

         String s1 = StrUtils.removePrefix(s, "/");
         ZipEntry zipentry = this.packZipFile.getEntry(s1);
         return zipentry != null;
      } catch (IOException var4) {
         return false;
      }
   }

   public String getName() {
      return this.packFile.getName();
   }
}
