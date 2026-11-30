package xyz.vladymyr.velix.util.collection;

import xyz.vladymyr.velix.auth.VelixLicenseException;
import xyz.vladymyr.velix.util.IllegalReflectionException;
import xyz.vladymyr.velix.util.function.ResultSupplier2;

public abstract class ReferencedValue<S> {
   private ResultSupplier2 reference;
   private S value;

   public ResultSupplier2 withReference(ResultSupplier2 agA) {
      this.reference = agA;
      return this.reference;
   }

   public ReferencedValue(S object) {
      this.set(object);
   }

   public abstract void close() throws IllegalReflectionException;

   public <T extends S> S get() {
      return this.value;
   }

   public S set(S object) {
      this.value = object;
      return this.value;
   }

   public abstract void validate() throws VelixLicenseException;

   public ResultSupplier2 getReference() {
      return this.reference;
   }
}
