package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.SerializableRunnable;

public final class SupportedRunnablePredicate implements PairSerializablePredicateAet {
   private final SerializableBooleanOption booleanOption = new SerializableBooleanOption();
   private final SerializableRunnable runnable;

   @Override
   public SerializableBooleanOption getBooleanOption() {
      return this.booleanOption;
   }

   public SupportedRunnablePredicate(SerializableRunnable aeV) {
      this.runnable = aeV;
   }

   @Override
   public SerializableRunnable getRunnable() {
      AbstractDirectoryPredicate.isSupported();
      this.booleanOption.setEnabled(true);
      return this.runnable;
   }

   @Override
   public boolean isEnabled() {
      return false;
   }
}
