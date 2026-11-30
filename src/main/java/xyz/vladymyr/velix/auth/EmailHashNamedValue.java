package xyz.vladymyr.velix.auth;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.util.NamedObject;

public class EmailHashNamedValue extends NamedObject<Integer> {
   private static boolean initialized;

   public static boolean ensureInitialized() {
      return initialized;
   }

   public Integer getEmailHash() {
      ensureInitialized();
      String var2 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getInvalidHwidFailureRecorder().getCredentialsBuilder().getEmail();
      if (var2.length() > ValidationState.VALIDATING_PROCESS.getExceptionHashCode()) {
         return this.setValue(var2.hashCode());
      }

      for (int var4 = 0; var4 < var2.length(); var4++) {
         char var5 = var2.charAt(var4);
         boolean var3 = '0' <= var5 && var5 <= '9';
         this.setValue(var4);
         if (!var3) {
            this.setValue(124890);
            break;
         }
      }

      return (Integer)super.cy();
   }

   public static boolean isStaticEnabled() {
      return true;
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   public EmailHashNamedValue() {
      super(147, "");
   }

   public Integer cy() {
      return this.getEmailHash();
   }
}
