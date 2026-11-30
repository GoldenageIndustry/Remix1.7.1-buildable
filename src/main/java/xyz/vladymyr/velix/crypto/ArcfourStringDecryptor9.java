package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;
import xyz.vladymyr.velix.util.function.EncryptedStringTripleSupplierAjk;

public class ArcfourStringDecryptor9 {
   static String CIPHER_ALGORITHM = EncryptedStringTripleSupplierAjk.getSecondString();
   static String SECRET_KEY = EncryptedStringTripleSupplierAjk.getThirdString();

   ArcfourStringDecryptor9() {
   }

   public static String decrypt(String string) {
      String var2 = "9H1SJUmFVRU0O2ywBJeB3w==";

      String var1;
      try {
         Cipher var3 = Cipher.getInstance(CIPHER_ALGORITHM);
         SecretKeySpec var4 = new SecretKeySpec(SECRET_KEY.getBytes(), CIPHER_ALGORITHM);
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
