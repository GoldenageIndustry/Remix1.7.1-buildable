package xyz.vladymyr.velix.util.io;

import java.io.File;
import java.io.IOException;
import java.util.List;

public interface FileConsumer<F> {
   void accept(F var1) throws IOException;

   void initialize();

   void writeAll(List<F> var1) throws IOException;

   void reload();

   default void ensureFile(File file) {
      try {
         file.getParentFile().mkdirs();
         file.createNewFile();
      } catch (IOException var3) {
         var3.printStackTrace();
      }
   }
}
