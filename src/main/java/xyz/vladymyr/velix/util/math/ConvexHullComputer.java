package xyz.vladymyr.velix.util.math;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import me.remix.util.Stopwatch;
import me.remix.util.vecmath.Point2d;

public final class ConvexHullComputer {
   public List<Point2d> computeConvexHull(List<Point2d> list) {
      list.sort(Comparator.comparingDouble(ConvexHullComputer::getX));
      int var3 = list.size();
      Point2d[] var4 = new Point2d[var3];
      var4[0] = list.get(0);
      Stopwatch.getHistory();
      var4[1] = list.get(1);
      int var5 = 2;

      for (int var6 = 2; var6 < var3; var6++) {
         var4[var5] = list.get(var6);
         var5++;

         while (var5 > 2 && !isCounterClockwiseTurn(var4[var5 - 3], var4[var5 - 2], var4[var5 - 1])) {
            var4[var5 - 2] = var4[var5 - 1];
            var5--;
         }
      }

      Point2d[] var9 = new Point2d[var3];
      var9[0] = list.get(var3 - 1);
      var9[1] = list.get(var3 - 2);
      int var7 = 2;

      for (int var8 = var3 - 3; var8 >= 0; var8--) {
         var9[var7] = list.get(var8);
         var7++;

         while (var7 > 2 && !isCounterClockwiseTurn(var9[var7 - 3], var9[var7 - 2], var9[var7 - 1])) {
            var9[var7 - 2] = var9[var7 - 1];
            var7--;
         }
      }

      ArrayList var10 = new ArrayList<>(Arrays.asList(var4).subList(0, var5));
      var10.addAll(Arrays.asList(var9).subList(1, var7 - 1));
      return var10;
   }

   private static double getX(Point2d cq) {
      return cq.x;
   }

   private static boolean isCounterClockwiseTurn(Point2d cq1, Point2d cq2, Point2d cq3) {
      return (cq2.x - cq1.x) * (cq3.y - cq1.y) - (cq2.y - cq1.y) * (cq3.x - cq1.x) > 0.0;
   }
}
