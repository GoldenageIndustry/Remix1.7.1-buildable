package me.remix.util.vecmath;

import java.io.Serializable;

public class Vector2d extends Tuple2d implements Serializable {
   static final long serialVersionUID = 8572646365302599857L;

   public final double dot(Vector2d cr) {
      return this.x * cr.x + this.y * cr.y;
   }

   public Vector2d(Vector2f cv) {
      super(cv);
   }

   public Vector2d(Tuple2f cs) {
      super(cs);
   }

   public final void normalize(Vector2d cr) {
      double var2 = 1.0 / Math.sqrt(cr.x * cr.x + cr.y * cr.y);
      this.x = cr.x * var2;
      this.y = cr.y * var2;
   }

   public Vector2d(double[] arr) {
      super(arr);
   }

   public final double length() {
      return Math.sqrt(this.x * this.x + this.y * this.y);
   }

   public final double angle(Vector2d cr) {
      double var2 = this.dot(cr) / (this.length() * cr.length());
      if (var2 < -1.0) {
         var2 = -1.0;
      }

      if (var2 > 1.0) {
         var2 = 1.0;
      }

      return Math.acos(var2);
   }

   public Vector2d() {
   }

   public Vector2d(Tuple2d cp) {
      super(cp);
   }

   public final double lengthSquared() {
      return this.x * this.x + this.y * this.y;
   }

   public final void normalize() {
      double var1 = 1.0 / Math.sqrt(this.x * this.x + this.y * this.y);
      this.x *= var1;
      this.y *= var1;
   }

   public Vector2d(double double1, double double2) {
      super(double1, double2);
   }

   public Vector2d(Vector2d cr) {
      super(cr);
   }
}
