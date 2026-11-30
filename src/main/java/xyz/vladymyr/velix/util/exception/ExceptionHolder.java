package xyz.vladymyr.velix.util.exception;

import xyz.vladymyr.velix.util.SerializableTuple;

public interface ExceptionHolder<T extends SerializableTuple> {
   T getException();
}
