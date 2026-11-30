package xyz.vladymyr.velix.crypto.serialize;

import java.util.Collections;
import java.util.List;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.JsonParseNode;
import xyz.vladymyr.velix.util.RandomGenerator;

public final class EmptyDelimiterSymbols implements JsonDelimiterSymbols {
   @Override
   public List<RandomGenerator> getDelimiters() {
      return Collections.emptyList();
   }

   @Override
   public String getDelimiterName(boolean boolean1) {
      return "";
   }

   @Override
   public JsonParseNode getSymbols() {
      return new JsonParseNode(Collections.emptyList(), false);
   }
}
