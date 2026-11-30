package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;

public class Rc4StringDecryptorE {
   static String cipherAlgorithm = "ARCFOUR";
   static String outerKey = "aAtjMwHaqVXpO02T";

   Rc4StringDecryptorE() {
   }

   public static String decrypt(String string) {
      String var2 = "T6AZqZlcHuO23hBGdrZTTw==";

      String var1;
      try {
         Cipher var3 = Cipher.getInstance(cipherAlgorithm);
         SecretKeySpec var4 = new SecretKeySpec(outerKey.getBytes(), cipherAlgorithm);
         var3.init(2, var4);
         byte[] var5 = new BASE64Decoder().decodeBuffer(var2);
         byte[] var6 = var3.doFinal(var5);
         SecretKeySpec var7 = new SecretKeySpec(var6, cipherAlgorithm);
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
