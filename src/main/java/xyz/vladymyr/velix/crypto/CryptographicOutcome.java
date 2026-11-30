package xyz.vladymyr.velix.crypto;

public final class CryptographicOutcome {
   private String message;
   private CryptographicResult result;

   public String getMessage() {
      return this.message;
   }

   public static final CryptographicOutcome emptyFailure() {
      return new CryptographicOutcome(CryptographicResult.FAILURE_4, "");
   }

   public static final CryptographicOutcome interrupted(String string) {
      return new CryptographicOutcome(CryptographicResult.INTERRUPTED_2, string);
   }

   public static final CryptographicOutcome failure(String string) {
      return new CryptographicOutcome(CryptographicResult.FAILURE, string);
   }

   public CryptographicResult getResult() {
      return this.result;
   }

   CryptographicOutcome(CryptographicResult aku, String string) {
      CryptographicResult.getValueTable();
      this.result = aku;
      this.message = string;
   }
}
