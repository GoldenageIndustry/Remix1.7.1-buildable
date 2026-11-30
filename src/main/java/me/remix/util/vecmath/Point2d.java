package me.remix.util.vecmath;

import java.io.Serializable;

public class Point2d extends Tuple2d implements Serializable {
   static final long serialVersionUID = 1133748791492571954L;

   public Point2d(double double1, double double2) {
      super(double1, double2);
   }

   public final double distance(Point2d cq) {
      double var2 = this.x - cq.x;
      double var4 = this.y - cq.y;
      return Math.sqrt(var2 * var2 + var4 * var4);
   }

   public Point2d(Tuple2f cs) {
      super(cs);
   }

   public final double distanceL1(Point2d cq) {
      double var2 = this.x - cq.x;
      double var4 = this.y - cq.y;
      return var2 * var2 + var4 * var4;
   }

   public final double distanceSquared(Point2d cq) {
      return Math.abs(this.x - cq.x) + Math.abs(this.y - cq.y);
   }

   public Point2d(double[] arr) {
      super(arr);
   }

   public Point2d(Point2d cq) {
      super(cq);
   }

   public Point2d(Tuple2d cp) {
      super(cp);
   }

   public Point2d() {
   }

   public Point2d(Point2f ct) {
      super(ct);
   }

   public final double distanceLinf(Point2d cq) {
      return Math.max(Math.abs(this.x - cq.x), Math.abs(this.y - cq.y));
   }
}
