package xyz.vladymyr.velix.crypto;

import xyz.vladymyr.velix.util.SerializableTuple;
import xyz.vladymyr.velix.util.exception.ExceptionHolder;

public class DirectExceptionHolder<T extends SerializableTuple> implements ExceptionHolder<T> {
   private T exception;

   @Override
   public T getException() {
      return this.exception;
   }

   public DirectExceptionHolder(T aeT) {
      EncryptedSerializableHolder.getCipherAlgorithm();
      this.exception = aeT;
   }
}
