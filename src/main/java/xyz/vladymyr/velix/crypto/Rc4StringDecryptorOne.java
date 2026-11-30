package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;

public class Rc4StringDecryptorOne {
   static String CIPHER_TRANSFORMATION = "ARCFOUR";
   static String INITIAL_KEY = "gDxnW21ED8UKnt7J";

   Rc4StringDecryptorOne() {
   }

   public static String decrypt(String string) {
      String var2 = "cPQ6cnH2DYF8x1wM2C6nvQ==";

      String var1;
      try {
         Cipher var3 = Cipher.getInstance(CIPHER_TRANSFORMATION);
         SecretKeySpec var4 = new SecretKeySpec(INITIAL_KEY.getBytes(), CIPHER_TRANSFORMATION);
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
