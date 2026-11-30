package optifine;

import optifine.NumUtils;

public class SmoothFloat {
   private float valueLast;
   private final float timeFadeUpSec;
   private final float timeFadeDownSec;
   private long timeLastMs;

   public SmoothFloat(float f, float f1) {
      this(f, f1, f1);
   }

   public SmoothFloat(float f, float f1, float f2) {
      this.valueLast = f;
      this.timeFadeUpSec = f1;
      this.timeFadeDownSec = f2;
      this.timeLastMs = System.currentTimeMillis();
   }

   public float getValueLast() {
      return this.valueLast;
   }

   public float getTimeFadeUpSec() {
      return this.timeFadeUpSec;
   }

   public float getTimeFadeDownSec() {
      return this.timeFadeDownSec;
   }

   public long getTimeLastMs() {
      return this.timeLastMs;
   }

   public float getSmoothValue(float f) {
      long i = System.currentTimeMillis();
      float f1 = this.valueLast;
      long j = this.timeLastMs;
      float f2 = (float)(i - j) / 1000.0F;
      float f3 = f >= f1?this.timeFadeUpSec:this.timeFadeDownSec;
      float f4 = getSmoothValue(f1, f, f2, f3);
      this.valueLast = f4;
      this.timeLastMs = i;
      return f4;
   }

   public static float getSmoothValue(float f, float f1, float f2, float f3) {
      if(f2 <= 0.0F) {
         return f;
      } else {
         float f4 = f1 - f;
         float f5;
         if(f3 > 0.0F && f2 < f3 && Math.abs(f4) > 1.0E-6F) {
            float f6 = f3 / f2;
            float f7 = 4.61F;
            float f8 = 0.13F;
            float f9 = 10.0F;
            float f10 = f7 - 1.0F / (f8 + f6 / f9);
            float f11 = f2 / f3 * f10;
            f11 = NumUtils.limit(f11, 0.0F, 1.0F);
            f5 = f + f4 * f11;
         } else {
            f5 = f1;
         }

         return f5;
      }
   }
}
