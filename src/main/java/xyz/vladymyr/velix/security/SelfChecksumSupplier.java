package xyz.vladymyr.velix.security;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.velix.http.EmptyUriSyntaxException;

public final class SelfChecksumSupplier {
   private final IntegrityVerifier integrityVerifier;

   public IntegrityVerifier getIntegrityVerifier() {
      return this.integrityVerifier;
   }

   public SelfChecksumSupplier(IntegrityVerifier alE) {
      this.integrityVerifier = alE;
   }

   public String calculateSelfChecksum() throws EmptyUriSyntaxException, IOException, NoSuchAlgorithmException {
      return this.integrityVerifier.calculateFileChecksum(new File(new CodeSourceLocation(this.integrityVerifier.getClass()).getLocationUri()));
   }
}
