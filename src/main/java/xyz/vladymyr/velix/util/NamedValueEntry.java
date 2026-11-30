package xyz.vladymyr.velix.util;

public class NamedValueEntry<O> {
   private O value;
   private String name;
   private static String[] CACHE;

   public static String[] getCache() {
      return CACHE;
   }

   public NamedValueEntry(O object, String string) {
      this.value = object;
      this.name = string;
   }

   public static void setCache(String[] arr) {
      CACHE = arr;
   }

   public O getValue() {
      return this.value;
   }

   public String getName() {
      return this.name;
   }
}
