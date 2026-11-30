package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.LazyNamedObject;
import xyz.vladymyr.velix.util.NamedObject;

public abstract class AbstractResultSupplier<T, S, F> implements ResultSupplier<T, S, F> {
   private final NamedObject<T> resultValue;
   private final OutcomeFunction<S, F> outcomeFunction;

   public AbstractResultSupplier(OutcomeFunction<S, F> agW, NamedObject<T> agY) {
      this.outcomeFunction = agW;
      this.resultValue = agY;
   }

   @Override
   public OutcomeFunction<S, F> getOutcomeFunction() {
      return this.outcomeFunction;
   }

   @Override
   public T getResultValue() {
      return this.resultValue.cy();
   }

   public AbstractResultSupplier(LazyNamedObject<S> ahq, NamedObject<F> agY2, NamedObject<T> agY3) {
      this(new StaticOutcomeFunction<>(ahq, agY2), agY3);
   }
}
