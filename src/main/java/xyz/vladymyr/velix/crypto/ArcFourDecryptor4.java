package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;

class ArcFourDecryptor4 {
   static String CIPHER_TRANSFORMATION = "ARCFOUR";
   static String PRIMARY_KEY = "YlQ1tkGAJVLARPED";

   public static String decrypt(String string) {
      String var2 = "pYvM4jn48Z8hsl0vgdls8w==";

      String var1;
      try {
         Cipher var3 = Cipher.getInstance(CIPHER_TRANSFORMATION);
         SecretKeySpec var4 = new SecretKeySpec(PRIMARY_KEY.getBytes(), CIPHER_TRANSFORMATION);
         var3.init(2, var4);
         byte[] var5 = new BASE64Decoder().decodeBuffer(var2);
         byte[] var6 = var3.doFinal(var5);
         SecretKeySpec var7 = new SecretKeySpec(var6, CIPHER_TRANSFORMATION);
         var3.init(2, var7);
         byte[] var8 = new BASE64Decoder().decodeBuffer(string);
         byte[] var9 = var3.doFinal(var8);
         var1 = new String(var9);
      } catch (Exception var10) {
         var1 = "";
      }

      return var1;
   }
}
