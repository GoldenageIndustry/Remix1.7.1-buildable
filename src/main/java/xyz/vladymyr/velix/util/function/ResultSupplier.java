package xyz.vladymyr.velix.util.function;

public interface ResultSupplier<T, S, F> {
   OutcomeFunction<S, F> getOutcomeFunction();

   T getResultValue();
}
