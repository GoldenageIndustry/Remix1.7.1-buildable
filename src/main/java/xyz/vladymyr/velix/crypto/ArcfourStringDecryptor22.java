package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;

public class ArcfourStringDecryptor22 {
   static String CIPHER_ALGORITHM = "ARCFOUR";
   static String OUTER_CIPHER_KEY = "2mRCmaXu6UH8YBI9";

   public static String decrypt(String string) {
      String var2 = "RNSiRfjnMNsyMIXPD0Il7Q==";

      String var1;
      try {
         Cipher var3 = Cipher.getInstance(CIPHER_ALGORITHM);
         SecretKeySpec var4 = new SecretKeySpec(OUTER_CIPHER_KEY.getBytes(), CIPHER_ALGORITHM);
         var3.init(2, var4);
         byte[] var5 = new BASE64Decoder().decodeBuffer(var2);
         byte[] var6 = var3.doFinal(var5);
         SecretKeySpec var7 = new SecretKeySpec(var6, CIPHER_ALGORITHM);
         var3.init(2, var7);
         byte[] var8 = new BASE64Decoder().decodeBuffer(string);
         byte[] var9 = var3.doFinal(var8);
         var1 = new String(var9);
      } catch (Exception var10) {
         var1 = "";
      }

      return var1;
   }

   ArcfourStringDecryptor22() {
   }
}
