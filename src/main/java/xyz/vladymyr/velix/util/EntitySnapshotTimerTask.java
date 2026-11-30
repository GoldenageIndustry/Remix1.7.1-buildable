package xyz.vladymyr.velix.util;

import java.util.TimerTask;
import net.minecraft.entity.Entity;

public abstract class EntitySnapshotTimerTask extends TimerTask {
   private static Entity[] snapshotEntities;

   public static void setSnapshotEntities(Entity[] arr) {
      snapshotEntities = arr;
   }

   public static Entity[] getSnapshotEntities() {
      return snapshotEntities;
   }
}
