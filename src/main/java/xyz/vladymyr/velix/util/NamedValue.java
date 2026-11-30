package xyz.vladymyr.velix.util;

import net.minecraft.entity.Entity;

public class NamedValue<O> {
   private String name;
   private O value;
   private static Entity[] TYPES;

   public String getName() {
      return this.name;
   }

   public static Entity[] getTypes() {
      return TYPES;
   }

   public static void setTypes(Entity[] arr) {
      TYPES = arr;
   }

   public O getValue() {
      return this.value;
   }

   public NamedValue(O object, String string) {
      getTypes();
      this.value = object;
      this.name = string;
   }
}
