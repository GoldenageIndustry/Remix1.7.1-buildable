package me.remix.util.math;

public class VecMathHash {
   private VecMathHash() {
   }

   public static final long hash(long long1, long long2) {
      long1 *= 31L;
      return long1 + long2;
   }

   public static final int toInt(long long1) {
      return (int)(long1 ^ long1 >> 32);
   }

   public static final long hash(long long1, float float2) {
      long1 *= 31L;
      return float2 == 0.0F ? long1 : long1 + Float.floatToIntBits(float2);
   }

   public static final long hash(long long1, double double2) {
      long1 *= 31L;
      return double2 == 0.0 ? long1 : long1 + Double.doubleToLongBits(double2);
   }
}
