package xyz.vladymyr.velix.auth;

import java.io.Serializable;
import net.minecraft.util.Util;
import net.minecraft.util.Util.EnumOS;
import xyz.vladymyr.velix.crypto.CipherKeySpec;
import xyz.vladymyr.velix.security.AbstractVelixSecurityContext;

public class AccountCredentialsBuilder implements Serializable {
   public static boolean usingEmail;
   private String password;
   private String email;
   private String username;
   private AccountRank accountRank;

   public AccountCredentialsBuilder rank(AccountRank alS) {
      this.accountRank = alS;
      return this;
   }

   public EnumOS getOperatingSystem() {
      return Util.getOSType();
   }

   public String getEmail() {
      return this.email;
   }

   public AbstractVelixSecurityContext build() throws Exception {
      if (this.email != null && !this.email.replaceAll(" ", "").equals("")) {
         usingEmail = true;
         return new RankSecurityContext(new SubscriptionResolverContext2(new CipherKeySpec(this.email, true), this.password, this.username), this.accountRank);
      } else {
         throw new IllegalStateException();
      }
   }

   public AccountCredentialsBuilder username(String string) {
      this.email = string;
      return this;
   }

   public AccountCredentialsBuilder email(String string) {
      this.password = string;
      return this;
   }

   public AccountCredentialsBuilder password(String string) {
      this.username = string;
      return this;
   }
}
