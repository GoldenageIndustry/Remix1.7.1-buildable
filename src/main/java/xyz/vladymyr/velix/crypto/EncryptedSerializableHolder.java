package xyz.vladymyr.velix.crypto;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import xyz.vladymyr.velix.util.function.BooleanSupplier;
import xyz.vladymyr.velix.util.function.Function;

public final class EncryptedSerializableHolder<T extends Serializable> {
   private static String defaultCipherAlgorithm;
   private Set<BooleanSupplier> accessConditions;
   private T cachedValue;
   private final Function<byte[], T> deserializationFunction;
   private final String cipherAlgorithm;
   public static final byte[] DEFAULT_KEY = new byte[]{97, 66, 99, 68, 101, 70, 103, 72, 105, 74, 107, 76, 109, 78, 111, 80};

   public EncryptedSerializableHolder(T var1, String var2, byte[] var3, BooleanSupplier[] var4) throws Exception {
      this.cipherAlgorithm = var2;
      this.addConditions(var4);
      ByteArrayOutputStream var6 = new ByteArrayOutputStream();

      Function<byte[], T> var5;
      try (ObjectOutputStream var7 = new ObjectOutputStream(var6)) {
         var7.writeObject(var1);
         var7.flush();
         byte[] var9 = this.applyCipher(var6.toByteArray(), var3, 1);
         var5 = key -> (T)this.decryptAndDeserialize(var9, key);
      } catch (IOException var20) {
         throw var20;
      }

      this.deserializationFunction = var5;
   }

   public EncryptedSerializableHolder<T> addConditions(BooleanSupplier... arr) {
      if (this.accessConditions == null && arr.length > 0) {
         this.accessConditions = new HashSet<>();
      }

      for (int var2 = 0; var2 < arr.length; var2++) {
         BooleanSupplier var3 = arr[var2];
         this.accessConditions.add(var3);
      }

      return this;
   }

   private byte[] applyCipher(byte[] arr1, byte[] arr2, int integer) throws Exception {
      Cipher var4 = Cipher.getInstance(this.cipherAlgorithm);
      var4.init(integer, new SecretKeySpec(arr2, this.cipherAlgorithm));
      return var4.doFinal(arr1);
   }

   public static String getCipherAlgorithm() {
      return defaultCipherAlgorithm;
   }

   public static void setCipherAlgorithm(String string) {
      defaultCipherAlgorithm = string;
   }

   public Collection<BooleanSupplier> getConditions() {
      return Collections.unmodifiableSet(this.accessConditions);
   }

   private Serializable decryptAndDeserialize(byte[] arr1, byte[] arr2) {
      if (this.cachedValue != null) {
         return this.cachedValue;
      }

      try (ObjectInputStream var4 = new ObjectInputStream(new ByteArrayInputStream(this.applyCipher(arr1, arr2, 2)))) {
         this.cachedValue = (T)var4.readObject();
         return this.cachedValue;
      } catch (Exception var18) {
         var18.printStackTrace();
         throw new NoSuchElementException();
      }
   }

   public T decryptValue(byte[] arr) {
      getCipherAlgorithm();
      boolean var3 = false;
      if (this.accessConditions != null) {
         for (BooleanSupplier var5 : this.accessConditions) {
            var3 |= !var5.test();
         }
      }

      return !var3 ? this.deserializationFunction.apply(arr) : null;
   }

   public EncryptedSerializableHolder(T serializable, BooleanSupplier[] arr) throws Exception {
      this(serializable, "AES", DEFAULT_KEY, arr);
   }
}
