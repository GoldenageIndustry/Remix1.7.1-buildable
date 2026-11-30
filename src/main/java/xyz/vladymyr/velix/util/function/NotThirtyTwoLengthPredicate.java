package xyz.vladymyr.velix.util.function;

public final class NotThirtyTwoLengthPredicate implements Predicate2<String> {
   public boolean test(String string) {
      return string.length() != 32;
   }
}
