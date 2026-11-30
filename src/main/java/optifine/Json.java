package optifine;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

public class Json {
   public static float getFloat(JsonObject jsonobject, String s, float f) {
      JsonElement jsonelement = jsonobject.get(s);
      return jsonelement == null?f:jsonelement.getAsFloat();
   }

   public static boolean getBoolean(JsonObject jsonobject, String s, boolean flag) {
      JsonElement jsonelement = jsonobject.get(s);
      return jsonelement == null?flag:jsonelement.getAsBoolean();
   }

   public static String getString(JsonObject jsonobject, String s) {
      return getString(jsonobject, s, (String)null);
   }

   public static String getString(JsonObject jsonobject, String s, String s1) {
      JsonElement jsonelement = jsonobject.get(s);
      return jsonelement == null?s1:jsonelement.getAsString();
   }

   public static float[] parseFloatArray(JsonElement jsonelement, int i) {
      return parseFloatArray(jsonelement, i, (float[])null);
   }

   public static float[] parseFloatArray(JsonElement jsonelement, int i, float[] afloat) {
      if(jsonelement == null) {
         return afloat;
      } else {
         JsonArray jsonarray = jsonelement.getAsJsonArray();
         if(jsonarray.size() != i) {
            throw new JsonParseException("Wrong array length: " + jsonarray.size() + ", should be: " + i + ", array: " + jsonarray);
         } else {
            float[] afloat1 = new float[jsonarray.size()];

            for(int j = 0; j < afloat1.length; ++j) {
               afloat1[j] = jsonarray.get(j).getAsFloat();
            }

            return afloat1;
         }
      }
   }

   public static int[] parseIntArray(JsonElement jsonelement, int i) {
      return parseIntArray(jsonelement, i, (int[])null);
   }

   public static int[] parseIntArray(JsonElement jsonelement, int i, int[] aint) {
      if(jsonelement == null) {
         return aint;
      } else {
         JsonArray jsonarray = jsonelement.getAsJsonArray();
         if(jsonarray.size() != i) {
            throw new JsonParseException("Wrong array length: " + jsonarray.size() + ", should be: " + i + ", array: " + jsonarray);
         } else {
            int[] aint1 = new int[jsonarray.size()];

            for(int j = 0; j < aint1.length; ++j) {
               aint1[j] = jsonarray.get(j).getAsInt();
            }

            return aint1;
         }
      }
   }
}
