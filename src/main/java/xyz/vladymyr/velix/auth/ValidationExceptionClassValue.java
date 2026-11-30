package xyz.vladymyr.velix.auth;

import java.lang.reflect.InvocationTargetException;
import java.util.Optional;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.util.reflection.ReflectedTypeRegistry;
import xyz.vladymyr.velix.security.OperatingSystem;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.reflect.ReflectedTypeAccessor;
import xyz.vladymyr.velix.util.reflect.StaticMethodHandle;

public final class ValidationExceptionClassValue extends NamedObject<Class<? extends VelixValidationException>> {
   private final String linuxValidationMarker = "Minecraft 1.8";
   private String decodedAccessorName;

   public Class<? extends VelixValidationException> cy() {
      return this.resolveValidationExceptionClass();
   }

   public Class<? extends VelixValidationException> resolveValidationExceptionClass() {
      if (this.decodedAccessorName == null) {
         this.decodedAccessorName = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("getTitle");
      }

      try {
         Optional var1 = ReflectedTypeRegistry.ENUM_VALUES.findTypeAccessor(35289129);
         if (var1.isPresent()) {
            ReflectedTypeAccessor var2 = (ReflectedTypeAccessor)var1.get();
            StaticMethodHandle var3 = var2.findMethod(this.decodedAccessorName, String.class);

            try {
               Object var4 = var3.invokeStatic();
               if (OperatingSystem.getCurrentPlatform() == OperatingSystem.LINUX) {
                  if (var4 != null && var4.equals("Minecraft 1.8")) {
                     throw new LicenseValidationException2();
                  } else {
                     throw new LicenseValidationException();
                  }
               } else {
                  throw new LicenseValidationException2();
               }
            } catch (InvocationTargetException | IllegalAccessException var5) {
               throw new LicenseValidationException();
            }
         } else {
            throw new SubscriptionValidationException();
         }
      } catch (VelixValidationException var6) {
         return (Class<? extends VelixValidationException>)var6.getClass();
      }
   }

   public static boolean isUnsupported() {
      return false;
   }

   public ValidationExceptionClassValue() {
      super(null, "");
   }
}
