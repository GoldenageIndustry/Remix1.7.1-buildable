package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.LazyNamedObject;
import xyz.vladymyr.velix.util.NamedObject;

public class StaticOutcomeFunction<S, F> implements OutcomeFunction<S, F> {
   private final LazyNamedObject<S> successValue;
   private final NamedObject<F> failureValue;

   @Override
   public S applySuccess(LazyNamedObject<S> ahq) {
      return this.successValue.cy();
   }

   @Override
   public F applyFailure(NamedObject<F> agY) {
      return this.failureValue.cy();
   }

   public StaticOutcomeFunction(LazyNamedObject<S> ahq, NamedObject<F> agY) {
      this.successValue = ahq;
      this.failureValue = agY;
   }
}
