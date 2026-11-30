package xyz.vladymyr.velix.util.function;

public class SerializableBooleanOption extends AbstractSerializableOption {
   public boolean b() {
      return this.isEnabled();
   }

   public SerializableBooleanOption(boolean boolean1) {
      super(boolean1);
   }

   public SerializableBooleanOption() {
      super(false);
   }

   public void enable() {
      this.setEnabled(true);
   }
}
