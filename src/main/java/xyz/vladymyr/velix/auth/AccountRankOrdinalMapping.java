package xyz.vladymyr.velix.auth;

public class AccountRankOrdinalMapping {
   public static final int[] ORDINAL_LOOKUP = new int[AccountRank.values().length];

   static {
      try {
         ORDINAL_LOOKUP[AccountRank.DEVELOPER.ordinal()] = 1;
      } catch (NoSuchFieldError var12) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.BETA_TESTER.ordinal()] = 2;
      } catch (NoSuchFieldError var11) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.USER.ordinal()] = 3;
      } catch (NoSuchFieldError var10) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.DEVELOPER_LOL.ordinal()] = 4;
      } catch (NoSuchFieldError var9) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.BANNED_EXTRA.ordinal()] = 5;
      } catch (NoSuchFieldError var8) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.USER_EXTRA.ordinal()] = 6;
      } catch (NoSuchFieldError var7) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.BANNED.ordinal()] = 7;
      } catch (NoSuchFieldError var6) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.BANNED_LOL.ordinal()] = 8;
      } catch (NoSuchFieldError var5) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.BETA_TESTER_LOL.ordinal()] = 9;
      } catch (NoSuchFieldError var4) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.USER_LOL.ordinal()] = 10;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.DEVELOPER_EXTRA.ordinal()] = 11;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ORDINAL_LOOKUP[AccountRank.BETA_TESTER_EXTRA.ordinal()] = 12;
      } catch (NoSuchFieldError var1) {
      }
   }
}
