package me.remix.util.animation;

import me.remix.util.Stopwatch;
import me.remix.util.vecmath.Vector2f;

public class SmoothVectorAnimation extends Animation {
   private Vector2f fromValue;
   private Vector2f toValue;
   private Vector2f targetValue;

   public void reset() {
      this.setTargetValue(this.fromValue);
      this.setEasing(this.toValue);
   }

   public void setTargetValue(Vector2f cv) {
      this.targetValue = cv;
   }

   public SmoothVectorAnimation(float float1, Vector2f cv2, Vector2f cv3) {
      super(float1, cv2);
      Animation.isEnabled();
      this.toValue = cv2;
      this.fromValue = cv3;
      this.targetValue = cv3;
   }

   public float getAnimatedX() {
      Stopwatch var10000 = this.getStopwatch();
      return !var10000.hasElapsedAndReset(16L)
         ? this.getEasing().y
         : (this.getEasing().y = this.getEasing().y + (this.getTargetValue().y - this.getEasing().y) / this.getProgress());
   }

   public Vector2f getTargetValue() {
      return this.targetValue;
   }

   public boolean hasReachedX(float float1) {
      return Math.round(this.getEasing().y) == float1;
   }

   public float getAnimatedY() {
      Stopwatch var10000 = this.getStopwatch();
      return !var10000.hasElapsedAndReset(16L)
         ? this.getEasing().x
         : (this.getEasing().x = this.getEasing().x + (this.getTargetValue().x - this.getEasing().x) / this.getProgress());
   }

   public boolean hasReachedY(float float1) {
      return Math.round(this.getEasing().x) == Math.round(float1);
   }
}
