package xyz.vladymyr.velix.crypto;

import xyz.vladymyr.velix.auth.SecurityPermissionEntry;

public final class SignedCryptographicPayload {
   private static String PAYLOAD_NAME;
   private final SecurityPermissionEntry payload;
   private final CryptographicResult cryptographicResult;

   public CryptographicResult getCryptographicResult() {
      return this.cryptographicResult;
   }

   public SecurityPermissionEntry getPayload() {
      return this.payload;
   }

   public static void setPayloadName(String string) {
      PAYLOAD_NAME = string;
   }

   public SignedCryptographicPayload(SecurityPermissionEntry alh, CryptographicResult aku) {
      getPayloadName();
      this.payload = alh;
      this.cryptographicResult = aku;
   }

   public static String getPayloadName() {
      return PAYLOAD_NAME;
   }
}
