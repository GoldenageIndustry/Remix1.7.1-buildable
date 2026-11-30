package xyz.vladymyr.velix.auth;

public enum VerificationState {
   CONFIRMED,
   UNDEFINED,
   TRUE,
   LOST,
   PROCESSING,
   LOADING,
   PASSED,
   FALSE,
   FAILED,
   MIDDLE;

   private static final VerificationState[] VALUES = new VerificationState[]{
      CONFIRMED, UNDEFINED, TRUE, LOST, PROCESSING, LOADING, PASSED, FALSE, FAILED, MIDDLE
   };

   public boolean isLost() {
      return this == MIDDLE;
   }

   public boolean isFalse() {
      return this == CONFIRMED;
   }

   public boolean isPassed() {
      return this == LOADING;
   }

   public boolean isProcessing() {
      return this == UNDEFINED;
   }

   public boolean isUndefined() {
      return this == PASSED;
   }

   public boolean isConfirmed() {
      return this == PROCESSING;
   }

   public boolean isLoading() {
      return this == FALSE;
   }

   public boolean isTrue() {
      return this == LOST;
   }
}
