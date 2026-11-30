package shadersmod.uniform;

import java.util.HashMap;
import java.util.Map;
import optifine.SmoothFloat;

public class Smoother {
   private static Map<Integer, SmoothFloat> mapSmoothValues = new HashMap();

   public static float getSmoothValue(int i, float f, float f1, float f2) {
      synchronized(mapSmoothValues) {
         Integer integer = Integer.valueOf(i);
         SmoothFloat smoothfloat = (SmoothFloat)mapSmoothValues.get(integer);
         if(smoothfloat == null) {
            smoothfloat = new SmoothFloat(f, f1, f2);
            mapSmoothValues.put(integer, smoothfloat);
         }

         float f3 = smoothfloat.getSmoothValue(f);
         return f3;
      }
   }

   public static void reset() {
      synchronized(mapSmoothValues) {
         mapSmoothValues.clear();
      }
   }
}
