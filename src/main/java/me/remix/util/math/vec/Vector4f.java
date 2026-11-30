package me.remix.util.math.vec;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple3f;
import me.remix.util.vecmath.Tuple4d;
import me.remix.util.vecmath.Tuple4f;

public class Vector4f extends Tuple4f implements Serializable {
   static final long serialVersionUID = 8749319902347760659L;

   public Vector4f(Tuple4d ey) {
      super(ey);
   }

   public Vector4f(Tuple3f ep) {
      super(ep.x, ep.y, ep.z, 0.0F);
   }

   public Vector4f(Vector4f eH) {
      super(eH);
   }

   public final void normalize(Vector4f eH) {
      float var2 = (float)(1.0 / Math.sqrt(eH.x * eH.x + eH.y * eH.y + eH.z * eH.z + eH.w * eH.w));
      this.x = eH.x * var2;
      this.y = eH.y * var2;
      this.z = eH.z * var2;
      this.w = eH.w * var2;
   }

   public final float length() {
      return (float)Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w);
   }

   public Vector4f(Vector4d eB) {
      super(eB);
   }

   public final float dot(Vector4f eH) {
      return this.x * eH.x + this.y * eH.y + this.z * eH.z + this.w * eH.w;
   }

   public Vector4f(float[] arr) {
      super(arr);
   }

   public Vector4f(Tuple4f eC) {
      super(eC);
   }

   public Vector4f(float float1, float float2, float float3, float float4) {
      super(float1, float2, float3, float4);
   }

   public Vector4f() {
   }

   public final void set(Tuple3f ep) {
      this.x = ep.x;
      this.y = ep.y;
      this.z = ep.z;
      this.w = 0.0F;
   }

   public final float angle(Vector4f eH) {
      double var2 = this.dot(eH) / (this.length() * eH.length());
      if (var2 < -1.0) {
         var2 = -1.0;
      }

      if (var2 > 1.0) {
         var2 = 1.0;
      }

      return (float)Math.acos(var2);
   }

   public final float lengthSquared() {
      return this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w;
   }

   public final void normalize() {
      float var1 = (float)(1.0 / Math.sqrt(this.x * this.x + this.y * this.y + this.z * this.z + this.w * this.w));
      this.x *= var1;
      this.y *= var1;
      this.z *= var1;
      this.w *= var1;
   }
}
