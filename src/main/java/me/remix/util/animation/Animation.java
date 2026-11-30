package me.remix.util.animation;

import me.remix.util.Stopwatch;
import me.remix.util.vecmath.Vector2f;

public abstract class Animation {
   private Stopwatch stopwatch;
   private static boolean enabled;
   private Vector2f easing;
   private float duration;

   public static boolean isEnabled() {
      return enabled;
   }

   public void setDuration(float float1) {
      this.duration = float1;
   }

   public void setEasing(Vector2f cv) {
      this.easing = cv;
   }

   public static boolean isSupported() {
      return true;
   }

   public static void setEnabled(boolean boolean1) {
      enabled = boolean1;
   }

   public Vector2f getEasing() {
      return this.easing;
   }

   public Stopwatch getStopwatch() {
      return this.stopwatch;
   }

   public Animation(float float1, Vector2f cv) {
      isSupported();
      this.duration = float1;
      this.easing = cv;
      this.stopwatch = new Stopwatch();
   }

   public float getProgress() {
      return this.duration;
   }
}
