package me.remix.config;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import me.remix.alt.AltFileHandler;
import me.remix.module.misc.Killsults;
import me.remix.util.io.LineFileBuilder;
import net.optifine.http.HttpPipelineHeaderList;

public final class NameAliasFileHandler extends AbstractLineFileHandler {
   public NameAliasFileHandler(File file) {
      super(file, StandardCharsets.UTF_8);
   }

   public void appendLine(LineFileBuilder lpt4) throws IOException {
      String var2 = lpt4.toString();
      if (!Killsults.activeKillsults.contains(var2)) {
         Killsults.activeKillsults.add(var2);
      }
   }

   public void accept(LineFileBuilder object) throws IOException {
      this.appendLine(object);
   }

   @Override
   public void writeAll(List<LineFileBuilder> list) throws IOException {
      AltFileHandler.getLineSeparators();
      HttpPipelineHeaderList var3 = (HttpPipelineHeaderList)list;

      for (String var6 : Killsults.defaultKillsults) {
         LineFileBuilder var7 = var3.createEntry();
         var7.appendText(var6);
         var7.finishLine();
      }
   }
}
