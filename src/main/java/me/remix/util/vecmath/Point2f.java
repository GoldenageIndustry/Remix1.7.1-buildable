package me.remix.util.vecmath;

import java.io.Serializable;

public class Point2f extends Tuple2f implements Serializable {
   static final long serialVersionUID = -4801347926528714435L;

   public Point2f(Tuple2f cs) {
      super(cs);
   }

   public final float distance(Point2f ct) {
      float var2 = this.x - ct.x;
      float var3 = this.y - ct.y;
      return (float)Math.sqrt(var2 * var2 + var3 * var3);
   }

   public Point2f(float[] arr) {
      super(arr);
   }

   public Point2f() {
   }

   public final float distanceLinf(Point2f ct) {
      return Math.max(Math.abs(this.x - ct.x), Math.abs(this.y - ct.y));
   }

   public Point2f(Point2f ct) {
      super(ct);
   }

   public final float distanceL1(Point2f ct) {
      return Math.abs(this.x - ct.x) + Math.abs(this.y - ct.y);
   }

   public Point2f(float float1, float float2) {
      super(float1, float2);
   }

   public final float distanceSquared(Point2f ct) {
      float var2 = this.x - ct.x;
      float var3 = this.y - ct.y;
      return var2 * var2 + var3 * var3;
   }

   public Point2f(Point2d cq) {
      super(cq);
   }

   public Point2f(Tuple2d cp) {
      super(cp);
   }
}
