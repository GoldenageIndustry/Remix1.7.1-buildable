package me.remix.util.io;

import me.remix.config.AbstractLineFileHandler;
import net.optifine.http.HttpPipelineHeaderList;
import xyz.vladymyr.velix.util.io.AbstractFileConsumer;

public class LineFileBuilder {
   private final HttpPipelineHeaderList fileHandler;
   private final StringBuilder lineBuilder;

   public LineFileBuilder(HttpPipelineHeaderList hP) {
      AbstractFileConsumer.getStateOrder();
      this.fileHandler = hP;
      this.lineBuilder = new StringBuilder();
   }

   public void appendKeyValue(String string) {
      this.lineBuilder.append(string);
      this.lineBuilder.append(":");
   }

   @Override
   public String toString() {
      return this.lineBuilder.toString();
   }

   public void registerPartialLine() {
      this.fileHandler.add(this);
   }

   public void appendText(String string) {
      this.lineBuilder.append(string);
   }

   public void finishLine() {
      this.lineBuilder.append(AbstractLineFileHandler.LINE_SEPARATOR);
      this.fileHandler.add(this);
   }
}
