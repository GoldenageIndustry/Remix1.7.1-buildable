package net.minecraft.util;

import xyz.vladymyr.velix.crypto.CryptographicResult;

public class ActionResultSwitchLookup {
   public static final int[] ORDINAL_LOOKUP = new int[CryptographicResult.values().length];

   static {
      try {
         ORDINAL_LOOKUP[CryptographicResult.FAILURE_4.ordinal()] = 1;
      } catch (NoSuchFieldError var9) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.FAILURE.ordinal()] = 2;
      } catch (NoSuchFieldError var8) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.INTERRUPTED_1.ordinal()] = 3;
      } catch (NoSuchFieldError var7) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.FAILURE_3.ordinal()] = 4;
      } catch (NoSuchFieldError var6) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.SUCCESS_1.ordinal()] = 5;
      } catch (NoSuchFieldError var5) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.INTERRUPTED.ordinal()] = 6;
      } catch (NoSuchFieldError var4) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.INTERRUPTED_3.ordinal()] = 7;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.INTERRUPTED_2.ordinal()] = 8;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[CryptographicResult.SUCCESS_4.ordinal()] = 9;
      } catch (NoSuchFieldError var1) {
      }
   }
}
