package xyz.vladymyr.velix.crypto;

public enum CryptographicResult {
   SUCCESS_2,
   FAILURE_2,
   FAILURE_1,
   FAILURE,
   FAILURE_3,
   SUCCESS_1,
   INTERRUPTED_4,
   SUCCESS_3,
   INTERRUPTED,
   INTERRUPTED_1,
   INTERRUPTED_3,
   SUCCESS_4,
   FAILURE_4,
   INTERRUPTED_2,
   SUCCESS;

   private static final CryptographicResult[] VALUES = new CryptographicResult[]{
      SUCCESS_2,
      FAILURE_2,
      FAILURE_1,
      FAILURE,
      FAILURE_3,
      SUCCESS_1,
      INTERRUPTED_4,
      SUCCESS_3,
      INTERRUPTED,
      INTERRUPTED_1,
      INTERRUPTED_3,
      SUCCESS_4,
      FAILURE_4,
      INTERRUPTED_2,
      SUCCESS
   };
   private static int[] valueTable;

   public static void initializeValueTable(int[] arr) {
      valueTable = arr;
   }

   public static boolean isResult(CryptographicResult aku) {
      return aku != FAILURE && aku != FAILURE_1 && aku != SUCCESS_1;
   }

   public static int[] getValueTable() {
      return valueTable;
   }

   static {
      initializeValueTable(new int[3]);
   }
}
