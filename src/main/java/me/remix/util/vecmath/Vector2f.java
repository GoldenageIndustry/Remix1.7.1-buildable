package me.remix.util.vecmath;

import java.io.Serializable;

public class Vector2f extends Tuple2f implements Serializable {
   static final long serialVersionUID = -2168194326883512320L;

   public final float dot(Vector2f cv) {
      return this.x * cv.x + this.y * cv.y;
   }

   public final float length() {
      return (float)Math.sqrt(this.x * this.x + this.y * this.y);
   }

   public Vector2f(Vector2f cv) {
      super(cv);
   }

   public final float angle(Vector2f cv) {
      double var2 = this.dot(cv) / (this.length() * cv.length());
      if (var2 < -1.0) {
         var2 = -1.0;
      }

      if (var2 > 1.0) {
         var2 = 1.0;
      }

      return (float)Math.acos(var2);
   }

   public Vector2f(Tuple2f cs) {
      super(cs);
   }

   public Vector2f() {
   }

   public final void normalize() {
      float var1 = (float)(1.0 / Math.sqrt(this.x * this.x + this.y * this.y));
      this.x *= var1;
      this.y *= var1;
   }

   public Vector2f(Vector2d cr) {
      super(cr);
   }

   public Vector2f(Tuple2d cp) {
      super(cp);
   }

   public Vector2f(float[] arr) {
      super(arr);
   }

   public final void normalize(Vector2f cv) {
      float var2 = (float)(1.0 / Math.sqrt(cv.x * cv.x + cv.y * cv.y));
      this.x = cv.x * var2;
      this.y = cv.y * var2;
   }

   public Vector2f(float float1, float float2) {
      super(float1, float2);
   }

   public final float lengthSquared() {
      return this.x * this.x + this.y * this.y;
   }
}
