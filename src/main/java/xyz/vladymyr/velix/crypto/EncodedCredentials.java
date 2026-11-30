package xyz.vladymyr.velix.crypto;

import java.util.Base64;
import java.util.Base64.Decoder;
import java.util.Base64.Encoder;

public final class EncodedCredentials {
   public static final Decoder DECODER = Base64.getMimeDecoder();
   public static final Encoder ENCODER = Base64.getEncoder();
   private final String encodedCredentials;
   private final String password;
   private final String username;
   private String extra;

   public EncodedCredentials(String string1, String string2, String string3) {
      SignedCredentials.getCredentialParts();
      this.username = string1;
      this.password = string2;
      this.encodedCredentials = String.format("%s.%s", ENCODER.encodeToString(string1.getBytes()), ENCODER.encodeToString(string2.getBytes()));
      this.extra = string3;
   }

   public String getUsername() {
      return this.extra;
   }

   public String getPassword() {
      return this.encodedCredentials;
   }

   public String getEncodedCredentials() {
      return this.username;
   }

   public void setExtra(String string) {
      this.extra = string;
   }

   public String getExtra() {
      return this.password;
   }
}
