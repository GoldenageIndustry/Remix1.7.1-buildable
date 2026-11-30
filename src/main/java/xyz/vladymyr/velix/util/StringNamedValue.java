package xyz.vladymyr.velix.util;

public abstract class StringNamedValue extends NamedObject {
   private static String value;

   public static String getValue() {
      return value;
   }

   public StringNamedValue() {
      super("F", "");
   }

   public static void setValue(String string) {
      value = string;
   }
}
