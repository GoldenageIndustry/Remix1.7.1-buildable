package xyz.vladymyr.velix.auth;

public final class ValidationStateEntry {
   private final ValidationState validationState;
   private final ValidationStateTracker stateTracker;

   public ValidationState getValidationState() {
      return this.stateTracker.getCurrentState();
   }

   public ValidationStateEntry(ValidationState alT, ValidationStateTracker all) {
      this.validationState = alT;
      this.stateTracker = all;
   }

   public ValidationStateTracker getStateTracker() {
      return this.stateTracker;
   }

   public ValidationStateEntry(ValidationState alT) {
      this(alT, new ValidationStateTracker(alT));
   }
}
