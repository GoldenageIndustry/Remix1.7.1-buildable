package xyz.vladymyr.velix.util;

import net.minecraft.entity.Entity;

public abstract class AbstractToggleableEntityHolder implements Toggleable, UnusedMarkerInterface {
   private static Entity[] entities;
   private boolean enabled;

   @Override
   public void toggle() {
      this.enabled = true;
   }

   public static void setEntities(Entity[] arr) {
      entities = arr;
   }

   @Override
   public boolean isEnabled() {
      return this.enabled;
   }

   @Override
   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
   }

   public static Entity[] getEntities() {
      return entities;
   }
}
