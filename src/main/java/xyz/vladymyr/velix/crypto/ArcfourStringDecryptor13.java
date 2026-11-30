package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;

class ArcfourStringDecryptor13 {
   static String CIPHER_ALGORITHM = ObfuscatedStringTripleTwo.getSecond();
   static String CIPHER_KEY = ObfuscatedStringTripleTwo.getThird();

   public static String decrypt(String string) {
      String var2 = "54SH6L1btaWL+ktvW0vE7A==";

      String var1;
      try {
         Cipher var3 = Cipher.getInstance(CIPHER_ALGORITHM);
         SecretKeySpec var4 = new SecretKeySpec(CIPHER_KEY.getBytes(), CIPHER_ALGORITHM);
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
}
