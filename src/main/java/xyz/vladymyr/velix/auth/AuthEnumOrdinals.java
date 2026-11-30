package xyz.vladymyr.velix.auth;

public class AuthEnumOrdinals {
   public static final int[] STATUS_ORDINALS = new int[ValidationState.values().length];
   public static int[] RANK_ORDINALS;

   static {
      try {
         STATUS_ORDINALS[ValidationState.VALIDATING_PROCESS_EXTRA.ordinal()] = 1;
      } catch (NoSuchFieldError var32) {
      }

      try {
         STATUS_ORDINALS[ValidationState.INVALID.ordinal()] = 2;
      } catch (NoSuchFieldError var31) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALIDATING_PROCESS.ordinal()] = 3;
      } catch (NoSuchFieldError var30) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALIDATING_XLP_EXTRA.ordinal()] = 4;
      } catch (NoSuchFieldError var29) {
      }

      try {
         STATUS_ORDINALS[ValidationState.WAITING_RESPONSE_EXTRA.ordinal()] = 5;
      } catch (NoSuchFieldError var28) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALIDATING_EXTRA.ordinal()] = 6;
      } catch (NoSuchFieldError var27) {
      }

      try {
         STATUS_ORDINALS[ValidationState.INVALID_EXTRA.ordinal()] = 7;
      } catch (NoSuchFieldError var26) {
      }

      try {
         STATUS_ORDINALS[ValidationState.INVALID_HWID.ordinal()] = 8;
      } catch (NoSuchFieldError var25) {
      }

      try {
         STATUS_ORDINALS[ValidationState.CONFIRMED_ALT.ordinal()] = 9;
      } catch (NoSuchFieldError var24) {
      }

      try {
         STATUS_ORDINALS[ValidationState.CONFIRMED_ALT_EXTRA.ordinal()] = 10;
      } catch (NoSuchFieldError var23) {
      }

      try {
         STATUS_ORDINALS[ValidationState.INVALID_HWID_EXTRA.ordinal()] = 11;
      } catch (NoSuchFieldError var22) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALIDATING_HWID.ordinal()] = 12;
      } catch (NoSuchFieldError var21) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALIDATING_XLP.ordinal()] = 13;
      } catch (NoSuchFieldError var20) {
      }

      try {
         STATUS_ORDINALS[ValidationState.WAITING_EXTRA.ordinal()] = 14;
      } catch (NoSuchFieldError var19) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALIDATING_HWID_EXTRA.ordinal()] = 15;
      } catch (NoSuchFieldError var18) {
      }

      try {
         STATUS_ORDINALS[ValidationState.WAITING_RESPONSE.ordinal()] = 16;
      } catch (NoSuchFieldError var17) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALIDATING.ordinal()] = 17;
      } catch (NoSuchFieldError var16) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALID_EXTRA.ordinal()] = 18;
      } catch (NoSuchFieldError var15) {
      }

      try {
         STATUS_ORDINALS[ValidationState.VALID.ordinal()] = 19;
      } catch (NoSuchFieldError var14) {
      }

      try {
         STATUS_ORDINALS[ValidationState.WAITING.ordinal()] = 20;
      } catch (NoSuchFieldError var13) {
      }

      RANK_ORDINALS = new int[AccountRank.values().length];

      try {
         RANK_ORDINALS[AccountRank.DEVELOPER.ordinal()] = 1;
      } catch (NoSuchFieldError var12) {
      }

      try {
         RANK_ORDINALS[AccountRank.BETA_TESTER.ordinal()] = 2;
      } catch (NoSuchFieldError var11) {
      }

      try {
         RANK_ORDINALS[AccountRank.USER.ordinal()] = 3;
      } catch (NoSuchFieldError var10) {
      }

      try {
         RANK_ORDINALS[AccountRank.DEVELOPER_LOL.ordinal()] = 4;
      } catch (NoSuchFieldError var9) {
      }

      try {
         RANK_ORDINALS[AccountRank.BANNED_EXTRA.ordinal()] = 5;
      } catch (NoSuchFieldError var8) {
      }

      try {
         RANK_ORDINALS[AccountRank.USER_EXTRA.ordinal()] = 6;
      } catch (NoSuchFieldError var7) {
      }

      try {
         RANK_ORDINALS[AccountRank.BANNED_LOL.ordinal()] = 7;
      } catch (NoSuchFieldError var6) {
      }

      try {
         RANK_ORDINALS[AccountRank.BETA_TESTER_LOL.ordinal()] = 8;
      } catch (NoSuchFieldError var5) {
      }

      try {
         RANK_ORDINALS[AccountRank.USER_LOL.ordinal()] = 9;
      } catch (NoSuchFieldError var4) {
      }

      try {
         RANK_ORDINALS[AccountRank.BANNED.ordinal()] = 10;
      } catch (NoSuchFieldError var3) {
      }

      try {
         RANK_ORDINALS[AccountRank.DEVELOPER_EXTRA.ordinal()] = 11;
      } catch (NoSuchFieldError var2) {
      }

      try {
         RANK_ORDINALS[AccountRank.BETA_TESTER_EXTRA.ordinal()] = 12;
      } catch (NoSuchFieldError var1) {
      }
   }
}
