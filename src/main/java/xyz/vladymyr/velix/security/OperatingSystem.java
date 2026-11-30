package xyz.vladymyr.velix.security;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.scripting.SystemScriptFunctionRegistry;

public enum OperatingSystem {
   WINDOWS(0),
   OSX(1),
   LINUX(2),
   SOLARIS(3),
   UNKNOWN(4);

   private static final OperatingSystem[] VALUES = new OperatingSystem[]{WINDOWS, OSX, LINUX, SOLARIS, UNKNOWN};
   private static final String OS_NAME_PROPERTY = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("gP");
   private static final String WINDOWS_NAME_PATTERN = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("win");
   private static OperatingSystem currentPlatform;
   private static final String OSX_NAME_PATTERN = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("mac");
   private static final String SOLARIS_NAME_PATTERN = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("solaris");
   private static final String SUN_OS_PATTERN = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("sunos");
   private static final String LINUX_NAME_PATTERN = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("linux");
   private static final String UNIX_NAME_PATTERN = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("unix");
   private final int id;
   private static final String OS_NAME_PROPERTY_KEY = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("os.name");

   public int getId() {
      return this.id;
   }

   OperatingSystem(int integer3) {
      this.id = integer3;
   }

   public static OperatingSystem getCurrentPlatform() {
      if (currentPlatform != null) {
         return currentPlatform;
      }

      String var0 = ((String)((MethodFunction)SystemScriptFunctionRegistry.scriptFunctions.get(OS_NAME_PROPERTY)).apply(OS_NAME_PROPERTY_KEY)).toLowerCase();
      return currentPlatform = var0.contains(WINDOWS_NAME_PATTERN)
         ? LINUX
         : (
            var0.contains(OSX_NAME_PATTERN)
               ? SOLARIS
               : (
                  var0.contains(SOLARIS_NAME_PATTERN)
                     ? OSX
                     : (
                        var0.contains(SUN_OS_PATTERN)
                           ? OSX
                           : (var0.contains(LINUX_NAME_PATTERN) ? WINDOWS : (var0.contains(UNIX_NAME_PATTERN) ? WINDOWS : UNKNOWN))
                     )
               )
         );
   }
}
