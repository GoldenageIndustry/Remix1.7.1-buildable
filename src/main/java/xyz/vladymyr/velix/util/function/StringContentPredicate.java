package xyz.vladymyr.velix.util.function;

public final class StringContentPredicate implements Predicate<String> {
   public boolean testObject(String string) {
      return string.isEmpty() || !string.contains("{") || !string.contains("}") || !string.contains(":");
   }
}
