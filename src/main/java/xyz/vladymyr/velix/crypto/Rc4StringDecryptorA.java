package xyz.vladymyr.velix.crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import sun.misc.BASE64Decoder;

class Rc4StringDecryptorA {
   static String cipherAlgorithm = "ARCFOUR";
   static String outerKey = "OS9AUgWpAALEp2wG";

   public static String decrypt(String string) {
      String var2 = "Au0olJH2QZ1LJpFKjlKyAg==";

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
