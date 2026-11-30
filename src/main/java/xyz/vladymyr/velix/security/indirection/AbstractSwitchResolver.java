package xyz.vladymyr.velix.security.indirection;

import xyz.vladymyr.velix.util.function.Function2;
import xyz.vladymyr.velix.util.function.Predicate2;
import xyz.vladymyr.velix.util.function.SwitchResolver;

public abstract class AbstractSwitchResolver<T> implements SwitchResolver<T> {
   private static String[] cachedLabels;
   private final Predicate2<T> predicate;
   private final Function2<T> valueFunction;

   public static void setLabels(String[] arr) {
      cachedLabels = arr;
   }

   public static String[] getLabels() {
      return cachedLabels;
   }

   public AbstractSwitchResolver(Predicate2<T> ald, Function2<T> alf) {
      this.predicate = ald;
      this.valueFunction = alf;
   }

   public Function2<T> getValueFunction() {
      return this.valueFunction;
   }

   @Override
   public Predicate2<T> getPredicate() {
      return this.predicate;
   }
}
