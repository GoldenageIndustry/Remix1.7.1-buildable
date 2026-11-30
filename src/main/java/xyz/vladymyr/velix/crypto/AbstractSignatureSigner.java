package xyz.vladymyr.velix.crypto;

import java.security.InvalidKeyException;
import java.security.Signature;

public abstract class AbstractSignatureSigner implements SignatureSigner {
   private final Signature signature;

   public AbstractSignatureSigner(Signature signature) throws InvalidKeyException {
      this.signature = signature;
   }

   @Override
   public Signature getSignature() {
      return this.signature;
   }
}
