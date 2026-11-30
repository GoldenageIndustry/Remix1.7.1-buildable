package xyz.vladymyr.velix.util;

public class NamedObject<O> {
   private O b;
   private final String name;

   public O cy() {
      return this.b;
   }

   public O setValue(O object) {
      this.b = object;
      return object;
   }

   public NamedObject(O object, String string) {
      this.b = object;
      this.name = string;
   }

   public String getName() {
      return this.name;
   }
}
