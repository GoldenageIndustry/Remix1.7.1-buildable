package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.security.VirtualBoxGuestAdditionsFileResolver;
import xyz.vladymyr.velix.security.VmwareToolsFileResolver;

public class NativePlatformOrdinalTable {
   public static int[] FIRST_PLATFORM_ORDINALS;
   public static final int[] PLATFORM_ORDINALS = new int[VmwareToolsFileResolver.values().length];

   static {
      try {
         PLATFORM_ORDINALS[VmwareToolsFileResolver.OSX_FILE.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         PLATFORM_ORDINALS[VmwareToolsFileResolver.LINUX_FILE.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         PLATFORM_ORDINALS[VmwareToolsFileResolver.LINUX_FILE_ENUM.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      FIRST_PLATFORM_ORDINALS = new int[VirtualBoxGuestAdditionsFileResolver.values().length];

      try {
         FIRST_PLATFORM_ORDINALS[VirtualBoxGuestAdditionsFileResolver.LINUX_FILE.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         FIRST_PLATFORM_ORDINALS[VirtualBoxGuestAdditionsFileResolver.UNDEFINED_FILE.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
