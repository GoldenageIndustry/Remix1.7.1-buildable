package xyz.vladymyr.velix.crypto;

import xyz.vladymyr.velix.util.SerializableTuple;
import xyz.vladymyr.velix.util.exception.ExceptionHolder;
import xyz.vladymyr.velix.util.function.BooleanSupplier;

public final class EncryptedExceptionHolder<T extends SerializableTuple> implements ExceptionHolder<T> {
   private EncryptedSerializableHolder<T> encryptedHolder;
   private T cachedException;

   @Override
   public T getException() {
      return this.cachedException != null
         ? this.cachedException
         : (this.cachedException = this.encryptedHolder.decryptValue(EncryptedSerializableHolder.DEFAULT_KEY));
   }

   public EncryptedExceptionHolder(T aeT, BooleanSupplier... arr) {
      try {
         this.encryptedHolder = new EncryptedSerializableHolder<>(aeT, arr);
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }
}
