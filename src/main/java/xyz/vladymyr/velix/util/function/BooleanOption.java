package xyz.vladymyr.velix.util.function;

public class BooleanOption extends AbstractSerializableOption {
   public boolean b() {
      return this.isEnabled();
   }

   public BooleanOption() {
      super(false);
   }

   public void enable() {
      this.setEnabled(true);
   }

   public BooleanOption(boolean boolean1) {
      super(boolean1);
   }
}
