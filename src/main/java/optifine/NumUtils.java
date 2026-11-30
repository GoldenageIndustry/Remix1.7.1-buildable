package optifine;

public class NumUtils {
   public static float limit(float f, float f1, float f2) {
      return f < f1?f1:(f > f2?f2:f);
   }
}
