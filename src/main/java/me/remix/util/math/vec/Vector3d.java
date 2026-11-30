package me.remix.util.math.vec;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple3d;
import me.remix.util.vecmath.Tuple3f;

public class Vector3d extends Tuple3d implements Serializable {
   static final long serialVersionUID = 3761969948420550442L;

   public final double hD() {
      return Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   public final void cj() {
      double var1 = 1.0 / Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
   }

   public final void cross(Vector3d eo1, Vector3d eo2) {
      double var3 = eo1.y * eo2.z - eo1.z * eo2.y;
      double var5 = eo2.x * eo1.z - eo2.z * eo1.x;
      this.z = eo1.x * eo2.y - eo1.y * eo2.x;
      this.x = var3;
      this.y = var5;
   }

   public Vector3d() {
   }

   public final double dot(Vector3d eo) {
      return this.x * eo.x + this.y * eo.y + this.z * eo.z;
   }

   public Vector3d(Tuple3f ep) {
      super(ep);
   }

   public Vector3d(double double1, double double2, double double3) {
      super(double1, double2, double3);
   }

   public Vector3d(double[] arr) {
      super(arr);
   }

   public Vector3d(Tuple3d em) {
      super(em);
   }

   public final void normalize(Vector3d eo) {
      double var2 = 1.0 / Math.sqrt(eo.x * eo.x + eo.y * eo.y + eo.z * eo.z);
      this.x = eo.x * var2;
      this.y = eo.y * var2;
      this.z = eo.z * var2;
   }

   public final double hE() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public Vector3d(Vector3f et) {
      super(et);
   }

   public final double angle(Vector3d eo) {
      double var2 = this.dot(eo) / (this.hD() * eo.hD());
      if (var2 < -1.0) {
         var2 = -1.0;
      }

      if (var2 > 1.0) {
         var2 = 1.0;
      }

      return Math.acos(var2);
   }

   public Vector3d(Vector3d eo) {
      super(eo);
   }
}
