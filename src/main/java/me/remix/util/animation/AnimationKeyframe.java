package me.remix.util.animation;

public class AnimationKeyframe {
   private double time;
   private double y;
   private AnimationKeyframe nextKeyframe;
   private double value;
   private double x;

   public AnimationKeyframe getNextKeyframe() {
      return this.nextKeyframe;
   }

   public double getValue() {
      return this.y;
   }

   public double getY() {
      return this.x;
   }

   public void setTime(double double1) {
      this.time = double1;
   }

   public double getTime() {
      return this.time;
   }

   public AnimationKeyframe(double double1, double double2, double double3) {
      this.x = double1;
      this.time = double2;
      this.value = double3;
   }

   public double getX() {
      return this.value;
   }

   public void setNextKeyframe(AnimationKeyframe cO) {
      this.nextKeyframe = cO;
   }

   public void setY(int integer) {
      this.value = integer;
   }

   public void setX(int integer) {
      this.x = integer;
   }

   public void setValue(double double1) {
      this.y = double1;
   }
}
