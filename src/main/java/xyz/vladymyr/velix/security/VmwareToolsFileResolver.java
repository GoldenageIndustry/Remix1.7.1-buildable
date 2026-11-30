package xyz.vladymyr.velix.security;

import java.io.File;
import xyz.vladymyr.velix.scripting.SystemScriptFunctionRegistry;
import xyz.vladymyr.velix.util.FileSupplier;

public enum VmwareToolsFileResolver {
   OSX_FILE(OperatingSystem.LINUX, VmwareToolsFileResolver::getWindowsVmwareToolsFile),
   LINUX_FILE(OperatingSystem.WINDOWS, VmwareToolsFileResolver::getLinuxVmwareToolsFile),
   LINUX_FILE_ENUM(OperatingSystem.SOLARIS, VmwareToolsFileResolver::getOsxVmwareToolsFile),
   WINDOWS_FILE(null, VmwareToolsFileResolver::getUndefinedFile);

   private static final VmwareToolsFileResolver[] VALUES = new VmwareToolsFileResolver[]{OSX_FILE, LINUX_FILE, LINUX_FILE_ENUM, WINDOWS_FILE};
   private final FileSupplier fileSupplier;
   private final OperatingSystem operatingSystem;

   public OperatingSystem getOperatingSystem() {
      return this.operatingSystem;
   }

   private static File getWindowsVmwareToolsFile() {
      String var0 = !SystemScriptFunctionRegistry.getEnvFunction.apply("os.arch").equalsIgnoreCase("x86")
         ? SystemScriptFunctionRegistry.getPropertyFunction.apply("ProgramFiles(X86)")
         : SystemScriptFunctionRegistry.getPropertyFunction.apply("ProgramFiles");
      return new File(var0 + "/VMware/VMware Tools");
   }

   VmwareToolsFileResolver(OperatingSystem alN, FileSupplier afJ) {
      this.operatingSystem = alN;
      this.fileSupplier = afJ;
   }

   public FileSupplier getFileSupplier() {
      return this.fileSupplier;
   }

   private static File getOsxVmwareToolsFile() {
      return new File("/Library/Application Support/VMware Tools");
   }

   public static VmwareToolsFileResolver fromOperatingSystem(OperatingSystem alN) {
      DetectionStatus.getLabel();

      for (VmwareToolsFileResolver var5 : values()) {
         if (var5.getOperatingSystem() == alN) {
            return var5;
         }
      }

      return WINDOWS_FILE;
   }

   private static File getLinuxVmwareToolsFile() {
      return new File("/etc/vmware-tools");
   }

   private static File getUndefinedFile() {
      return null;
   }
}
