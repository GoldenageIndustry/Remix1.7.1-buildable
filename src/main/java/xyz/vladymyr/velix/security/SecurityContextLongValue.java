package xyz.vladymyr.velix.security;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.auth.AccountRank;
import xyz.vladymyr.velix.auth.AuthEnumOrdinals;
import xyz.vladymyr.velix.auth.ValidationState;
import xyz.vladymyr.velix.util.NamedObject;

public final class SecurityContextLongValue extends NamedObject<Long> {
   private static boolean initialized;

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   public static boolean isStaticEnabled() {
      return true;
   }

   public Long cy() {
      return this.getSecurityValue();
   }

   public static boolean ensureInitialized() {
      return initialized;
   }

   public SecurityContextLongValue() {
      super(29083897620923070L, "");
   }

   public Long getSecurityValue() {
      VelixSecurityContext var2 = RemixClientSecurityBootstrap.INSTANCE.getTuple().getSecurityPermissionEntry().getSecurityContext();
      ensureInitialized();
      ValidationState var3 = var2.getValidationState().getStateTracker().getCurrentState();
      Long var4 = -1L;
      AccountRank var5 = var2.getAccountRank();
      switch (AuthEnumOrdinals.RANK_ORDINALS[var5.ordinal()]) {
         case 1:
         case 2:
         case 3:
            var4 = 92083629L;
         case 4:
            var4 = 1209471L;
         case 5:
         case 6:
            var4 = 637349471L;
         case 7:
            var4 = 2192640912L;
         case 8:
         case 9:
         case 10:
         case 11:
            var4 = 3285762389L;
         case 12:
            var4 = 96723523574L;
         default:
            switch (AuthEnumOrdinals.STATUS_ORDINALS[var3.ordinal()]) {
               case 1:
                  this.setValue(var4 + 127012L);
               case 2:
               case 3:
               case 4:
                  this.setValue(var4 + 14366L);
               case 5:
                  this.setValue(var4 + 63462L);
               case 6:
                  this.setValue(var4 + 14637412L);
               case 7:
                  this.setValue(var4 + 45726312L);
               case 8:
               case 9:
                  this.setValue(var4 + 75422342L);
               case 10:
               case 11:
               case 12:
               case 13:
                  this.setValue(var4 + 96342L);
               case 14:
                  this.setValue(var4 + 8902894L);
               case 15:
               case 16:
                  this.setValue(var4 + 59862014L);
               case 17:
                  this.setValue(var4 + 98355491L);
               case 18:
               case 19:
               case 20:
                  this.setValue(var4 + 6623523098L);
               default:
                  return (Long)super.cy();
            }
      }
   }

   static {
      setInitialized(true);
   }
}
