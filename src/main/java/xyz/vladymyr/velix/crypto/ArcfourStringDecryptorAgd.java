package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;

public class ArcfourStringDecryptorAgd {
   static String ARCFOUR_ALGORITHM = "ARCFOUR";
   static String INITIAL_KEY = "wiFE4T4wNG4RG3un";

   ArcfourStringDecryptorAgd() {
   }

   public static String decrypt(String string) {
      String var2 = "aJlfA3Yv4kQvC/Mvr3DYvg==";

      String var1;
      try {
         Cipher var3 = Cipher.getInstance(ARCFOUR_ALGORITHM);
         SecretKeySpec var4 = new SecretKeySpec(INITIAL_KEY.getBytes(), ARCFOUR_ALGORITHM);
         var3.init(2, var4);
         byte[] var5 = new BASE64Decoder().decodeBuffer(var2);
         byte[] var6 = var3.doFinal(var5);
         SecretKeySpec var7 = new SecretKeySpec(var6, ARCFOUR_ALGORITHM);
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
