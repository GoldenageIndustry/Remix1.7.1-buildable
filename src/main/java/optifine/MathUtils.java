package optifine;

import net.minecraft.util.MathHelper;

public class MathUtils {
   public static int getAverage(int[] aint) {
      if(aint.length <= 0) {
         return 0;
      } else {
         int i = getSum(aint);
         int j = i / aint.length;
         return j;
      }
   }

   public static int getSum(int[] aint) {
      if(aint.length <= 0) {
         return 0;
      } else {
         int i = 0;

         for(int j = 0; j < aint.length; ++j) {
            int k = aint[j];
            i += k;
         }

         return i;
      }
   }

   public static int roundDownToPowerOfTwo(int i) {
      int j = MathHelper.roundUpToPowerOfTwo(i);
      return i == j?j:j / 2;
   }

   public static boolean equalsDelta(float f, float f1, float f2) {
      return Math.abs(f - f1) <= f2;
   }

   public static float toDeg(float f) {
      return f * 180.0F / 3.1415927F;
   }

   public static float toRad(float f) {
      return f / 180.0F * 3.1415927F;
   }
}
