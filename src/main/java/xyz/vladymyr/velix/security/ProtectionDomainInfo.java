package xyz.vladymyr.velix.security;

import java.security.ProtectionDomain;

public final class ProtectionDomainInfo {
   private final ProtectionDomain protectionDomain;

   public ProtectionDomainInfo(ProtectionDomain protectionDomain) {
      this.protectionDomain = protectionDomain;
   }

   public ProtectionDomain getProtectionDomain() {
      return this.protectionDomain;
   }

   public CodeSourceLocation getCodeSourceLocation() {
      return new CodeSourceLocation(this.protectionDomain.getCodeSource());
   }
}
