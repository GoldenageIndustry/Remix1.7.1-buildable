package xyz.vladymyr.velix.util.function;

import java.io.Serializable;

public abstract class AbstractSerializableOption implements Serializable {
   private boolean enabled;

   public AbstractSerializableOption(boolean boolean1) {
      this.enabled = boolean1;
   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
   }
}
