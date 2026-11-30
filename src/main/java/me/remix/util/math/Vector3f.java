package me.remix.util.math;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple3d;
import me.remix.util.vecmath.Tuple3f;

public class Vector3f extends Tuple3f implements Serializable {
   static final long serialVersionUID = -3517736544731446513L;

   public Vector3f(Tuple3f ep) {
      super(ep);
   }

   public Vector3f() {
   }

   public Vector3f(float[] arr) {
      super(arr);
   }

   public Vector3f(float float1, float float2, float float3) {
      super(float1, float2, float3);
   }

   public Vector3f(Vector3f es) {
      super(es);
   }

   public Vector3f(Tuple3d em) {
      super(em);
   }
}
