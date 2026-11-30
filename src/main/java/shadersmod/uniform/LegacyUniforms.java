package shadersmod.uniform;

import java.util.HashMap;
import java.util.Map;

public class LegacyUniforms {
   private static Map<String, Number> map = new HashMap();
   private static Map<String, String> mapKeysX = new HashMap();
   private static Map<String, String> mapKeysY = new HashMap();
   private static Map<String, String> mapKeysZ = new HashMap();
   private static Map<String, String> mapKeysR = new HashMap();
   private static Map<String, String> mapKeysG = new HashMap();
   private static Map<String, String> mapKeysB = new HashMap();

   public static Number getNumber(String s) {
      return (Number)map.get(s);
   }

   public static void setFloat(String s, float f) {
      map.put(s, Float.valueOf(f));
   }

   public static void setInt(String s, int i) {
      map.put(s, Integer.valueOf(i));
   }

   public static void setIntXy(String s, int i, int j) {
      setInt(getCompoundKey(s, "x", mapKeysX), i);
      setInt(getCompoundKey(s, "y", mapKeysY), j);
   }

   public static void setFloatXyz(String s, float f, float f1, float f2) {
      setFloat(getCompoundKey(s, "x", mapKeysX), f);
      setFloat(getCompoundKey(s, "y", mapKeysY), f1);
      setFloat(getCompoundKey(s, "z", mapKeysZ), f2);
   }

   public static void setFloatRgb(String s, float f, float f1, float f2) {
      setFloat(getCompoundKey(s, "r", mapKeysR), f);
      setFloat(getCompoundKey(s, "g", mapKeysG), f1);
      setFloat(getCompoundKey(s, "b", mapKeysB), f2);
   }

   private static String getCompoundKey(String s, String s1, Map<String, String> mapx) {
      String s2 = (String)mapx.get(s);
      if(s2 != null) {
         return s2;
      } else {
         s2 = s + "." + s1;
         mapx.put(s, s2);
         return s2;
      }
   }

   public static void reset() {
      map.clear();
   }
}
