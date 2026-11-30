package xyz.vladymyr.velix.util.function;

import xyz.vladymyr.velix.util.SerializableRunnable;

public interface PairSerializablePredicateAet extends SerializablePredicate {
   SerializableRunnable getRunnable();

   SerializableBooleanOption getBooleanOption();
}
