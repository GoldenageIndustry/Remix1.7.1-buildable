package xyz.vladymyr.velix.util.function;

import java.io.File;
import java.util.Random;
import xyz.vladymyr.velix.scripting.SystemScriptFunctionRegistry;

public abstract class AbstractDirectoryPredicate implements SerializablePredicate {
   private static boolean enabled;
   private final String basePath = SystemScriptFunctionRegistry.getEnvFunction.apply("user.home");
   private final Random directoryRandom = new Random();
   private File targetDirectory;

   public static void setEnabled(boolean boolean1) {
      enabled = boolean1;
   }

   public File resolveDirectory() {
      if (!this.isEnabled()) {
         String var1 = this.pickRandomDirectoryName();
         if (!var1.equals(this.basePath)) {
            this.targetDirectory = new File(this.basePath + "/" + var1);
         }
      }

      if (this.targetDirectory != null && !this.targetDirectory.exists()) {
         this.targetDirectory.mkdirs();
         this.targetDirectory.mkdir();
      }

      return this.targetDirectory;
   }

   private String pickRandomDirectoryName() {
      File var1 = new File(this.basePath);
      String[] var2 = var1.list();
      File var3 = var1;
      if (var2 != null) {
         var3 = new File(var2[this.directoryRandom.nextInt(var2.length)]);
      }

      return var3.getName();
   }

   @Override
   public boolean isEnabled() {
      return enabled;
   }

   public static boolean isSupported() {
      return true;
   }

   public AbstractDirectoryPredicate(File file) {
      this.targetDirectory = file;
   }

   static {
      setEnabled(true);
   }
}
