package xyz.vladymyr.velix.util.math;

import java.io.Serializable;
import me.remix.util.vecmath.Tuple3d;
import me.remix.util.vecmath.Tuple3f;
import me.remix.util.vecmath.Vector4d;

public class Point3d extends Tuple3d implements Serializable {
   static final long serialVersionUID = 5718062286069042927L;

   public final double distanceL1(Point3d en) {
      return Math.abs(this.x - en.x) + Math.abs(this.y - en.y) + Math.abs(this.z - en.z);
   }

   public Point3d(Tuple3d em) {
      super(em);
   }

   public Point3d(double double1, double double2, double double3) {
      super(double1, double2, double3);
   }

   public final void set(Vector4d ez) {
      double var2 = 1.0 / ez.w;
      this.x = ez.x * var2;
      this.y = ez.y * var2;
      this.z = ez.z * var2;
   }

   public Point3d(Point3d en) {
      super(en);
   }

   public final double distanceLInfinity(Point3d en) {
      double var2 = Math.max(Math.abs(this.x - en.x), Math.abs(this.y - en.y));
      return Math.max(var2, Math.abs(this.z - en.z));
   }

   public Point3d(double[] arr) {
      super(arr);
   }

   public Point3d(Tuple3f ep) {
      super(ep);
   }

   public final double distance(Point3d en) {
      double var2 = this.x - en.x;
      double var4 = this.y - en.y;
      double var6 = this.z - en.z;
      return Math.sqrt(var2 * var2 + var4 * var4 + var6 * var6);
   }

   public Point3d() {
   }

   public final double distanceSquared(Point3d en) {
      double var2 = this.x - en.x;
      double var4 = this.y - en.y;
      double var6 = this.z - en.z;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }

   public Point3d(Vector3f er) {
      super(er);
   }
}
