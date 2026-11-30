package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.SerializableRunnable;

public final class EnabledRunnablePredicate implements PairSerializablePredicate {
   private final BooleanOption booleanOption = new BooleanOption();
   private final SerializableRunnable runnable;

   @Override
   public SerializableRunnable getFirstValue() {
      this.isEnabled();
      this.booleanOption.setEnabled(true);
      return this.runnable;
   }

   @Override
   public BooleanOption getBooleanOption() {
      return this.booleanOption;
   }

   public EnabledRunnablePredicate(SerializableRunnable aeV) {
      this.runnable = aeV;
   }

   @Override
   public boolean isEnabled() {
      return false;
   }
}
