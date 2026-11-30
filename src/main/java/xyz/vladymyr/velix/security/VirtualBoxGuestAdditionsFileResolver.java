package xyz.vladymyr.velix.security;

import java.io.File;
import xyz.vladymyr.velix.scripting.SystemScriptFunctionRegistry;
import xyz.vladymyr.velix.util.FileSupplier;

public enum VirtualBoxGuestAdditionsFileResolver {
   LINUX_FILE(OperatingSystem.LINUX, VirtualBoxGuestAdditionsFileResolver::getWindowsGuestAdditionsFile),
   UNDEFINED_FILE(OperatingSystem.WINDOWS, VirtualBoxGuestAdditionsFileResolver::getLinuxGuestAdditionsFile),
   WINDOWS_FILE(null, VirtualBoxGuestAdditionsFileResolver::getOsxGuestAdditionsFile);

   private static final VirtualBoxGuestAdditionsFileResolver[] VALUES = new VirtualBoxGuestAdditionsFileResolver[]{LINUX_FILE, UNDEFINED_FILE, WINDOWS_FILE};
   private final OperatingSystem operatingSystem;
   private final FileSupplier fileSupplier;

   public static VirtualBoxGuestAdditionsFileResolver fromOperatingSystem(OperatingSystem alN) {
      DetectionStatus.getLabel();

      for (VirtualBoxGuestAdditionsFileResolver var5 : values()) {
         if (var5.getOperatingSystem() == alN) {
            return var5;
         }
      }

      return WINDOWS_FILE;
   }

   VirtualBoxGuestAdditionsFileResolver(OperatingSystem alN, FileSupplier afJ) {
      this.operatingSystem = alN;
      this.fileSupplier = afJ;
   }

   private static File getWindowsGuestAdditionsFile() {
      String var0 = !SystemScriptFunctionRegistry.getEnvFunction.apply("os.arch").equalsIgnoreCase("x86")
         ? SystemScriptFunctionRegistry.getPropertyFunction.apply("ProgramFiles(X86)")
         : SystemScriptFunctionRegistry.getPropertyFunction.apply("ProgramFiles");
      return new File(var0 + "\\Oracle\\VirtualBox Guest Additions");
   }

   private static File getLinuxGuestAdditionsFile() {
      String var0 = !SystemScriptFunctionRegistry.getEnvFunction.apply("os.arch").equalsIgnoreCase("x86")
         ? SystemScriptFunctionRegistry.getPropertyFunction.apply("ProgramFiles(X86)")
         : SystemScriptFunctionRegistry.getPropertyFunction.apply("ProgramFiles");
      return new File(var0 + "\\Oracle\\VirtualBox Guest Additions");
   }

   public FileSupplier getFileSupplier() {
      return this.fileSupplier;
   }

   public OperatingSystem getOperatingSystem() {
      return this.operatingSystem;
   }

   private static File getOsxGuestAdditionsFile() {
      return null;
   }
}
