package me.remix.util.math;

import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public class Vec3f implements UnusedMarkerInterface {
   private float z;
   private float y;
   private float x;

   public void setX(float float1) {
      this.y = float1;
   }

   public void setZ(float float1) {
      this.z = float1;
   }

   public float getZ() {
      return this.y;
   }

   public Vec3f(float float1, float float2, float float3) {
      this.x = float1;
      this.y = float2;
      this.z = float3;
   }

   public void setY(float float1) {
      this.x = float1;
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.z;
   }
}
