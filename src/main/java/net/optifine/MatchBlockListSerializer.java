package net.optifine;

import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.json.JsonSerializer;

public final class MatchBlockListSerializer implements JsonSerializer {
   @Override
   public JsonDelimiterSymbols serializeDelimiters(Object object, boolean boolean2, boolean boolean3) {
      return JsonDelimiterSymbols.INSTANCE;
   }
}
