package xyz.vladymyr.velix.security.input;

import me.remix.client.RemixClientBootstrap;
import me.remix.util.InputButtonType;
import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.util.OperationStatus;

public class InputBinding<E> {
   private final InputButtonType inputButtonType;
   private final PredicateKeybindAction<E> keybindAction;
   public static boolean globalTriggerEnabled;
   public static boolean triggered;
   private static Entity[] ENTITY_SNAPSHOTS;

   public InputBinding(PredicateKeybindAction<E> t, InputButtonType co) {
      getEntitySnapshots();
      this.keybindAction = t;
      this.inputButtonType = co;
   }

   public PredicateKeybindAction<E> getKeybindAction() {
      return this.keybindAction;
   }

   public static Entity[] getEntitySnapshots() {
      return ENTITY_SNAPSHOTS;
   }

   public InputButtonType getInputButtonType() {
      if (!triggered) {
         globalTriggerEnabled = true;
      }

      return this.inputButtonType;
   }

   public boolean handleInput(RemixClientBootstrap ie, int integer) {
      if (globalTriggerEnabled) {
         triggered = true;
      }

      return this.getKeybindAction().testTrigger(ie, integer);
   }

   public OperationStatus execute() {
      return this.getKeybindAction().execute();
   }

   public static void setEntitySnapshots(Entity[] arr) {
      ENTITY_SNAPSHOTS = arr;
   }
}
