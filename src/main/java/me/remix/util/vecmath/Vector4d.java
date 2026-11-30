package me.remix.util.vecmath;

import java.io.Serializable;
import me.remix.util.math.vec.Point4f;

public class Vector4d extends Tuple4d implements Serializable {
   static final long serialVersionUID = 1733471895962736949L;

   public Vector4d(Tuple4d ey) {
      super(ey);
   }

   public final double distanceL1(Vector4d ez) {
      return Math.abs(this.x - ez.x) + Math.abs(this.y - ez.y) + Math.abs(this.z - ez.z) + Math.abs(this.w - ez.w);
   }

   public final double distanceLinf(Vector4d ez) {
      double var2 = Math.max(Math.abs(this.x - ez.x), Math.abs(this.y - ez.y));
      double var4 = Math.max(Math.abs(this.z - ez.z), Math.abs(this.w - ez.w));
      return Math.max(var2, var4);
   }

   public final double distance(Vector4d ez) {
      double var2 = this.x - ez.x;
      double var4 = this.y - ez.y;
      double var6 = this.z - ez.z;
      double var8 = this.w - ez.w;
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6 + var8 * var8);
   }

   public Vector4d(double[] arr) {
      super(arr);
   }

   public Vector4d() {
   }

   public Vector4d(double double1, double double2, double double3, double double4) {
      super(double1, double2, double3, double4);
   }

   public Vector4d(Point4f eE) {
      super(eE);
   }

   public Vector4d(Tuple3d em) {
      super(em.x, em.y, em.z, 1.0);
   }

   public Vector4d(Tuple4f eC) {
      super(eC);
   }

   public final double distanceSquared(Vector4d ez) {
      double var2 = this.x - ez.x;
      double var4 = this.y - ez.y;
      double var6 = this.z - ez.z;
      double var8 = this.w - ez.w;
      return var2 * var2 + var4 * var4 + var6 * var6 + var8 * var8;
   }

   public Vector4d(Vector4d ez) {
      super(ez);
   }
}
