package xyz.vladymyr.velix.util.io;

import java.io.File;

public abstract class AbstractFileConsumer<F> implements FileConsumer<F> {
   public final File file;
   private static int[] STATE_ORDER;

   @Override
   public void reload() {
      if (!this.file.exists()) {
         this.ensureFile(this.file);
      }
   }

   public static void setStateOrder(int[] arr) {
      STATE_ORDER = arr;
   }

   public AbstractFileConsumer(File file) {
      this.file = file;
   }

   public static int[] getStateOrder() {
      return STATE_ORDER;
   }

   public File getFile() {
      return this.file;
   }
}
