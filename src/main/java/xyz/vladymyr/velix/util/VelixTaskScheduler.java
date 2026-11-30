package xyz.vladymyr.velix.util;

import java.util.Timer;
import java.util.TimerTask;

public class VelixTaskScheduler {
   /**
    * Zero by default so {@code 5889 - state} always resolves to GL_PROJECTION even
    * when no snapshot task was ever scheduled.
    */
   public static int state = 0;
   private final Timer timer;

   public VelixTaskScheduler() {
      this(new Timer());
   }

   public void schedule(TimerTask timerTask, long long2, long long3) {
      EntitySnapshotTimerTask.getSnapshotEntities();
      this.timer.schedule(timerTask, long2, long3);
      state = 0;
   }

   public void schedule(TimerTask timerTask) {
      long var10002 = 0L;
      this.schedule(timerTask, var10002, 30000L);
   }

   public VelixTaskScheduler(Timer timer) {
      this.timer = timer;
   }
}
