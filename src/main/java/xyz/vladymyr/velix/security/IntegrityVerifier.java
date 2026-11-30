package xyz.vladymyr.velix.security;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.velix.util.EmptySentinel;

public enum IntegrityVerifier {
   INSTANCE;

   private static boolean checksEnabled;
   private static final IntegrityVerifier[] VALUES = new IntegrityVerifier[]{INSTANCE};
   private static String FILE_PROTOCOL = "rsrc:";
   private static String JAR_PROTOCOL = "jar:";
   private static String CLASS_EXTENSION = ".class";

   private void appendDigestHex(MessageDigest messageDigest, StringBuilder stringBuilder) {
      byte[] var4 = messageDigest.digest();
      areChecksEnabled();
      int var5 = 0;

      for (int var6 = var4.length; var5 < var6; var5++) {
         stringBuilder.append(Integer.toString((var4[var5] & 255) + 256, 16).substring(1));
      }
   }

   public static boolean areChecksEnabled() {
      return true;
   }

   public static boolean isRunningFromArchive() {
      initializeChecks();
      Class<EmptySentinel> var1 = EmptySentinel.class;
      URL var2 = var1.getResource(var1.getSimpleName() + CLASS_EXTENSION);
      String var3 = var2 != null ? var2.getProtocol() : "";
      String var4 = var1.getName().replace('.', '/');
      String var5 = var1.getResource("/" + var4 + CLASS_EXTENSION).toString();
      return new File(new CodeSourceLocation(var1).getLocationPath()).isFile()
         || var3.startsWith(JAR_PROTOCOL)
         || var3.startsWith(FILE_PROTOCOL)
         || var5.startsWith(JAR_PROTOCOL);
   }

   public String calculateFileChecksum(File file) throws IOException, NoSuchAlgorithmException {
      if (file == null) {
         return null;
      }

      StringBuilder var3 = new StringBuilder();
      MessageDigest var4 = MessageDigest.getInstance("MD5");

      try (FileInputStream var5 = new FileInputStream(file)) {
         byte[] var7 = new byte[1024];

         int var8;
         while ((var8 = var5.read(var7)) != -1) {
            var4.update(var7, 0, var8);
         }

         this.appendDigestHex(var4, var3);
      }

      return var3.toString();
   }

   public static void setChecksEnabled(boolean boolean1) {
      checksEnabled = boolean1;
   }

   public static boolean initializeChecks() {
      return checksEnabled;
   }

   static {
      setChecksEnabled(false);
   }
}
