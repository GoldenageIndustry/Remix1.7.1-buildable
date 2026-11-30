package me.remix.util.math.vec;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple3d;
import me.remix.util.vecmath.Tuple3f;

public class Vector3f extends Tuple3f implements Serializable {
   static final long serialVersionUID = -7031930069184524614L;

   public final float dot(Vector3f et) {
      return this.x * et.x + this.y * et.y + this.z * et.z;
   }

   public final float angle(Vector3f et) {
      double var2 = this.dot(et) / (this.length() * et.length());
      if (var2 < -1.0) {
         var2 = -1.0;
      }

      if (var2 > 1.0) {
         var2 = 1.0;
      }

      return (float)Math.acos(var2);
   }

   public Vector3f(Vector3d eo) {
      super(eo);
   }

   public final float length() {
      return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z);
   }

   public final float lengthSquared() {
      return this.x * this.x + this.y * this.y + this.z * this.z;
   }

   public Vector3f(float[] arr) {
      super(arr);
   }

   public Vector3f() {
   }

   public Vector3f(Vector3f et) {
      super(et);
   }

   public Vector3f(Tuple3f ep) {
      super(ep);
   }

   public Vector3f(float float1, float float2, float float3) {
      super(float1, float2, float3);
   }

   public final void normalize(Vector3f et) {
      float var2 = (float)(1.0 / Math.sqrt(et.x * et.x + et.y * et.y + et.z * et.z));
      this.x = et.x * var2;
      this.y = et.y * var2;
      this.z = et.z * var2;
   }

   public Vector3f(Tuple3d em) {
      super(em);
   }

   public final void cj() {
      float var1 = (float)(1.0 / Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z));
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
   }

   public final void cross(Vector3f et1, Vector3f et2) {
      float var3 = et1.y * et2.z - et1.z * et2.y;
      float var4 = et2.x * et1.z - et2.z * et1.x;
      this.z = et1.x * et2.y - et1.y * et2.x;
      this.x = var3;
      this.y = var4;
   }
}
