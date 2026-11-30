package com.thealtening.api.utils;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;

public class HttpUtils {
   private static String b = "GaYLAb";

   public static String b() {
      return b;
   }

   public static void b(String string) {
      b = string;
   }

   public String a(String string) throws IOException {
      URL var3 = new URL(string);
      InputStream var4 = var3.openStream();
      BufferedReader var5 = new BufferedReader(new InputStreamReader(var4));
      StringBuilder var7 = new StringBuilder();

      String var6;
      while ((var6 = var5.readLine()) != null) {
         var7.append(var6).append("\n");
      }

      return var7.toString();
   }
}
