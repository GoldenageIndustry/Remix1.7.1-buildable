package xyz.vladymyr.velix.auth;

public final class ValidationStateTracker {
   public static boolean requiresExtraValidation;
   private static String validationMessage;
   private ValidationState previousState;
   private ValidationState currentState;
   public static boolean stateTransitionDetected;

   public void acceptState(ValidationState alT) {
      this.currentState = alT;
   }

   public ValidationStateTracker(ValidationState alT1, ValidationState alT2) {
      getValidationMessage();
      stateTransitionDetected = true;
      this.currentState = alT1;
      this.previousState = alT2;
   }

   public void updateState(ValidationState alT) {
      if ((
            this.previousState == ValidationState.WAITING_EXTRA
               || this.previousState == ValidationState.INVALID_HWID
               || this.previousState == ValidationState.VALIDATING_PROCESS_EXTRA
         )
         && (alT == ValidationState.INVALID || alT == ValidationState.VALIDATING_PROCESS_EXTRA || alT == ValidationState.WAITING_RESPONSE_EXTRA)) {
         requiresExtraValidation = true;
      }

      ValidationState var3 = this.currentState;
      this.currentState = alT;
      this.previousState = var3;
   }

   public ValidationStateTracker(ValidationState alT) {
      this(alT, null);
   }

   public void transitionTo(ValidationState alT) {
      this.previousState = alT;
   }

   public static String getValidationMessage() {
      return validationMessage;
   }

   public static void setValidationMessage(String string) {
      validationMessage = string;
   }

   private boolean isStateTransitionDetected() {
      return this.currentState == this.previousState;
   }

   public ValidationState getCurrentState() {
      return this.currentState;
   }

   public ValidationState getPreviousState() {
      return this.previousState;
   }
}
