package me.remix.config;

import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import me.remix.util.io.LineFileBuilder;
import net.optifine.http.HttpPipelineHeaderList;
import xyz.vladymyr.velix.util.io.AbstractFileConsumer;

public abstract class AbstractLineFileHandler extends AbstractFileConsumer<LineFileBuilder> {
   private final Charset charset;
   public static final String LINE_SEPARATOR = System.lineSeparator();
   protected static final String FIELD_SEPARATOR = ":";

   @Override
   public void reload() {
      AbstractFileConsumer.getStateOrder();
      super.reload();

      try (BufferedWriter var2 = Files.newBufferedWriter(this.file.toPath())) {
         HttpPipelineHeaderList var4 = new HttpPipelineHeaderList();
         this.writeAll(var4);
         int var5 = 0;

         for (int var6 = var4.size(); var5 < var6; var5++) {
            LineFileBuilder var7 = var4.get(var5);
            var2.write(var7.toString());
         }
      } catch (IOException var18) {
         var18.printStackTrace();
      }
   }

   @Override
   public void initialize() {
      if (!this.file.exists()) {
         this.ensureFile(this.file);
         this.reload();
      } else {
         try {
            HttpPipelineHeaderList var2 = new HttpPipelineHeaderList(Files.readAllLines(this.file.toPath()));
            if (!var2.isEmpty()) {
               for (LineFileBuilder var4 : var2) {
                  this.accept(var4);
               }
            }
         } catch (IOException var5) {
            var5.printStackTrace();
         }
      }
   }

   public AbstractLineFileHandler(File file, Charset charset) {
      super(file);
      this.charset = charset;
   }
}
