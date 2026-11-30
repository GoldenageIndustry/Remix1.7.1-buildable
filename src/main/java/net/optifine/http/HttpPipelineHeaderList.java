package net.optifine.http;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.remix.util.io.LineFileBuilder;
import xyz.vladymyr.velix.util.io.AbstractFileConsumer;

public class HttpPipelineHeaderList extends ArrayList<LineFileBuilder> {
   public HttpPipelineHeaderList() {
   }

   public LineFileBuilder createEntry() {
      return new LineFileBuilder(this);
   }

   public HttpPipelineHeaderList(List<String> list) {
      AbstractFileConsumer.getStateOrder();
      LineFileBuilder var3 = this.createEntry();
      Iterator var4 = list.iterator();

      while (var4.hasNext()) {
         var3.appendText((String)var4.next());
         var3.registerPartialLine();
         if (var4.hasNext()) {
            var3 = this.createEntry();
         }
      }
   }
}
