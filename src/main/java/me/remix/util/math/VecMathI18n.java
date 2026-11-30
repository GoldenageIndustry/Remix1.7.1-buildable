package me.remix.util.math;

import java.util.MissingResourceException;
import java.util.ResourceBundle;

public class VecMathI18n {
   VecMathI18n() {
   }

   public static String getMessage(String string) {
      String var1;
      try {
         var1 = ResourceBundle.getBundle("arithmoantileak.ExceptionStrings").getString(string);
      } catch (MissingResourceException var3) {
         System.err.println("VecMathI18N: Error looking up: " + string);
         var1 = string;
      }

      return var1;
   }
}
