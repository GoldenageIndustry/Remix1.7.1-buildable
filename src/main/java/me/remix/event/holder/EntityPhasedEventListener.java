package me.remix.event.holder;

import me.remix.event.EventPhase;
import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.event.ToggleablePhasedEventListener;

public class EntityPhasedEventListener extends ToggleablePhasedEventListener {
   private Entity entity;

   public Entity getEntity() {
      return this.entity;
   }

   public EntityPhasedEventListener(EventPhase alX, Entity gL) {
      super(alX);
      this.entity = gL;
   }
}
