package me.remix.util.math.vec;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple3f;
import me.remix.util.vecmath.Tuple4d;
import me.remix.util.vecmath.Tuple4f;

public class Point4f extends Tuple4f implements Serializable {
   static final long serialVersionUID = 4643134103185764459L;

   public final float distanceChebyshev(Point4f eE) {
      float var2 = Math.max(Math.abs(this.x - eE.x), Math.abs(this.y - eE.y));
      float var3 = Math.max(Math.abs(this.z - eE.z), Math.abs(this.w - eE.w));
      return Math.max(var2, var3);
   }

   public final float distance(Point4f eE) {
      float var2 = this.x - eE.x;
      float var3 = this.y - eE.y;
      float var4 = this.z - eE.z;
      float var5 = this.w - eE.w;
      return (float)Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4 + var5 * var5);
   }

   public Point4f(Point4f eE) {
      super(eE);
   }

   public final float distanceSquared(Point4f eE) {
      float var2 = this.x - eE.x;
      float var3 = this.y - eE.y;
      float var4 = this.z - eE.z;
      float var5 = this.w - eE.w;
      return var2 * var2 + var3 * var3 + var4 * var4 + var5 * var5;
   }

   public Point4f(Tuple3f ep) {
      super(ep.x, ep.y, ep.z, 1.0F);
   }

   public Point4f() {
   }

   public Point4f(me.remix.util.vecmath.Vector4d ez) {
      super(ez);
   }

   public Point4f(float float1, float float2, float float3, float float4) {
      super(float1, float2, float3, float4);
   }

   public Point4f(Tuple4d ey) {
      super(ey);
   }

   public final float distanceManhattan(Point4f eE) {
      return Math.abs(this.x - eE.x) + Math.abs(this.y - eE.y) + Math.abs(this.z - eE.z) + Math.abs(this.w - eE.w);
   }

   public Point4f(float[] arr) {
      super(arr);
   }

   public Point4f(Tuple4f eC) {
      super(eC);
   }
}
