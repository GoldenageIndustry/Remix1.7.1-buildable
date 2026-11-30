package xyz.vladymyr.velix.util.math;

import java.io.Serializable;
import me.remix.util.math.vec.Point4f;
import me.remix.util.vecmath.Tuple3d;
import me.remix.util.vecmath.Tuple3f;

public class Vector3f extends Tuple3f implements Serializable {
   static final long serialVersionUID = -8689337816398030143L;

   public Vector3f(float float1, float float2, float float3) {
      super(float1, float2, float3);
   }

   public Vector3f(float[] arr) {
      super(arr);
   }

   public Vector3f(Point3d en) {
      super(en);
   }

   public final float distanceL1(Vector3f er) {
      float var2 = this.x - er.x;
      float var3 = this.y - er.y;
      float var4 = this.z - er.z;
      return var2 * var2 + var3 * var3 + var4 * var4;
   }

   public Vector3f() {
   }

   public Vector3f(Tuple3d em) {
      super(em);
   }

   public final float m_for(Vector3f er) {
      return Math.abs(this.x - er.x) + Math.abs(this.y - er.y) + Math.abs(this.z - er.z);
   }

   public final float distanceLinf(Vector3f er) {
      float var2 = Math.max(Math.abs(this.x - er.x), Math.abs(this.y - er.y));
      return Math.max(var2, Math.abs(this.z - er.z));
   }

   public final float distance(Vector3f er) {
      float var2 = this.x - er.x;
      float var3 = this.y - er.y;
      float var4 = this.z - er.z;
      return (float)Math.sqrt(var2 * var2 + var3 * var3 + var4 * var4);
   }

   public Vector3f(Vector3f er) {
      super(er);
   }

   public final void set(Point4f eE) {
      float var2 = 1.0F / eE.w;
      this.x = eE.x * var2;
      this.y = eE.y * var2;
      this.z = eE.z * var2;
   }

   public Vector3f(Tuple3f ep) {
      super(ep);
   }
}
