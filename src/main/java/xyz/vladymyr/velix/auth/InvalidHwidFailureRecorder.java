package xyz.vladymyr.velix.auth;

import java.io.Serializable;
import xyz.vladymyr.velix.crypto.CryptographicResult;
import xyz.vladymyr.velix.crypto.FinalDecryptionException;
import xyz.vladymyr.velix.util.SerializableTuple;

public final class InvalidHwidFailureRecorder implements Serializable {
   private final SerializableTuple failureCode;
   private SecurityPermissionEntry securityPermissionEntry;
   private CryptographicResult cryptographicResult;
   private AccountCredentialsBuilder credentialsBuilder;

   public CryptographicResult getCryptographicResult() {
      return this.cryptographicResult;
   }

   public void recordInvalidHwidFailure(SecurityPermissionEntry alh, CryptographicResult aku) throws FinalDecryptionException {
      if ((aku == CryptographicResult.FAILURE_4 || aku == CryptographicResult.FAILURE)
         && alh.getSecurityContext() != null
         && alh.getSecurityContext().getResolverContext().getCipherKeySpec().getAlgorithm().equals(this.credentialsBuilder.getEmail())
         && alh.getSecurityContext().getValidationState().getValidationState() == ValidationState.INVALID_HWID) {
         this.securityPermissionEntry = alh;
         this.cryptographicResult = aku;
      } else {
         throw new FinalDecryptionException();
      }
   }

   public InvalidHwidFailureRecorder(SerializableTuple aeT) {
      this.failureCode = aeT;
      this.credentialsBuilder = new AccountCredentialsBuilder();
   }

   public SerializableTuple getFailureCode() {
      return this.failureCode;
   }

   public SecurityPermissionEntry getSecurityPermissionEntry() {
      return this.securityPermissionEntry;
   }

   public AccountCredentialsBuilder getCredentialsBuilder() {
      return this.credentialsBuilder;
   }
}
