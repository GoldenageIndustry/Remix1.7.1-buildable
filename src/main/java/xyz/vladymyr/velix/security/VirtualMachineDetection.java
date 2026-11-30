package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.http.HttpException;
import xyz.vladymyr.velix.http.HttpProtocolException;
import xyz.vladymyr.velix.http.HttpRequestException;
import xyz.vladymyr.velix.http.HttpTimeoutException;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.NativePlatformOrdinalTable;

public final class VirtualMachineDetection extends NamedObject<Class<? extends HttpException>> {
   private static boolean DETECTION_RESULT;

   public Class<? extends HttpException> cy() {
      return this.detectVirtualMachine();
   }

   public static boolean getDetectionResult() {
      return false;
   }

   public VirtualMachineDetection() {
      super(null, "");
   }

   public static boolean isVirtualMachineDetected() {
      return DETECTION_RESULT;
   }

   public Class<? extends HttpException> detectVirtualMachine() {
      try {
         OperatingSystem var1 = OperatingSystem.getCurrentPlatform();
         VirtualBoxGuestAdditionsFileResolver var2 = VirtualBoxGuestAdditionsFileResolver.fromOperatingSystem(var1);
         switch (NativePlatformOrdinalTable.FIRST_PLATFORM_ORDINALS[var2.ordinal()]) {
            case 1:
            case 2:
               if (var2.getFileSupplier().getFile().exists()) {
                  throw new HttpProtocolException();
               }
            default:
               VmwareToolsFileResolver var3 = VmwareToolsFileResolver.fromOperatingSystem(var1);
               switch (NativePlatformOrdinalTable.PLATFORM_ORDINALS[var3.ordinal()]) {
                  case 1:
                  case 2:
                  case 3:
                     if (var3.getFileSupplier().getFile().exists()) {
                        throw new HttpTimeoutException();
                     }
                  default:
                     throw new HttpRequestException();
               }
         }
      } catch (HttpException var4) {
         return (Class<? extends HttpException>)var4.getClass();
      }
   }

   public static void setDetectionResult(boolean boolean1) {
      DETECTION_RESULT = boolean1;
   }
}
