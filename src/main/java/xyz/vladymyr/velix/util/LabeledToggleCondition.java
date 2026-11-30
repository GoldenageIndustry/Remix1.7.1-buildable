package xyz.vladymyr.velix.util;

import me.remix.client.RemixClientBootstrap;

public class LabeledToggleCondition implements Toggleable, xyz.vladymyr.velix.util.function.StringSupplier {
   private String label;
   private boolean enabled;
   private RemixClientBootstrap remixClient;

   @Override
   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
   }

   @Override
   public boolean isEnabled() {
      return this.remixClient == null || this.enabled;
   }

   @Override
   public void toggle() {
      this.setEnabled(true);
   }

   public LabeledToggleCondition(String string) {
      this.label = string;
   }

   @Override
   public String getDisplayName() {
      return this.label;
   }

   public boolean isAvailableFor(RemixClientBootstrap ie) {
      if (this.remixClient == null) {
         this.remixClient = ie;
      }

      return this.isEnabled();
   }
}
