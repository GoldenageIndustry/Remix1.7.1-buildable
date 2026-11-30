package xyz.vladymyr.velix.event;

import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.util.AbstractToggleableEntityHolder;

public class EntityToggleableHolder extends AbstractToggleableEntityHolder {
   private Entity entity;

   public EntityToggleableHolder(Entity gL) {
      this.entity = gL;
   }

   public Entity getEntity() {
      return this.entity;
   }
}
