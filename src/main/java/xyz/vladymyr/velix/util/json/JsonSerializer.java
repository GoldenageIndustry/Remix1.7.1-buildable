package xyz.vladymyr.velix.util.json;

import net.optifine.MatchBlockListSerializer;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;

public interface JsonSerializer<S extends JsonDelimiterSymbols, T> {
   JsonSerializer DEFAULT_INSTANCE = new MatchBlockListSerializer();

   S serializeDelimiters(T var1, boolean var2, boolean var3);
}
