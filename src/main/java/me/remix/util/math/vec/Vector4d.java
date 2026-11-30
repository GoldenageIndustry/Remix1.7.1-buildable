package me.remix.util.math.vec;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple3d;
import me.remix.util.vecmath.Tuple4d;
import me.remix.util.vecmath.Tuple4f;

public class Vector4d extends Tuple4d implements Serializable {
   static final long serialVersionUID = 3938123424117448700L;

   public Vector4d() {
   }

   public final double m_do(Vector4d eB) {
      double var2 = this.angle(eB) / (this.length() * eB.length());
      if (var2 < -1.0) {
         var2 = -1.0;
      }

      if (var2 > 1.0) {
         var2 = 1.0;
      }

      return Math.acos(var2);
   }

   public final void normalize(Vector4d eB) {
      double var2 = 1.0 / Math.sqrt(eB.x * eB.x + eB.y * eB.y + eB.z * eB.z + eB.w * eB.w);
      this.x = eB.x * var2;
      this.y = eB.y * var2;
      this.z = eB.z * var2;
      this.w = eB.w * var2;
   }

   public Vector4d(Vector4f eH) {
      super(eH);
   }

   public Vector4d(double[] arr) {
      super(arr);
   }

   public Vector4d(Tuple4f eC) {
      super(eC);
   }

   public final void cj() {
      double var1 = 1.0 / Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w);
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
      this.w *= var1;
   }

   public Vector4d(Vector4d eB) {
      super(eB);
   }

   public final double angle(Vector4d eB) {
      return this.x * eB.x + this.y * eB.y + this.z * eB.z + this.w * eB.w;
   }

   public Vector4d(Tuple3d em) {
      super(em.x, em.y, em.z, 0.0);
   }

   public Vector4d(Tuple4d ey) {
      super(ey);
   }

   public final double length() {
      return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w);
   }

   public Vector4d(double double1, double double2, double double3, double double4) {
      super(double1, double2, double3, double4);
   }

   public final void set(Tuple3d em) {
      this.x = em.x;
      this.y = em.y;
      this.z = em.z;
      this.w = 0.0;
   }

   public final double lengthSquared() {
      return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
   }
}
