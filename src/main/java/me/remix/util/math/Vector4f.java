package me.remix.util.math;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple4d;
import me.remix.util.vecmath.Tuple4f;

public class Vector4f extends Tuple4f implements Serializable {
   static final long serialVersionUID = -3517736544731446513L;

   public Vector4f(Vector4f eG) {
      super(eG);
   }

   public Vector4f(float float1, float float2, float float3, float float4) {
      super(float1, float2, float3, float4);
   }

   public Vector4f(float[] arr) {
      super(arr);
   }

   public Vector4f(Tuple4f eC) {
      super(eC);
   }

   public Vector4f(Tuple4d ey) {
      super(ey);
   }

   public Vector4f() {
   }
}
