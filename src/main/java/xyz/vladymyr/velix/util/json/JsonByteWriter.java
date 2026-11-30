package xyz.vladymyr.velix.util.json;

import xyz.vladymyr.velix.util.JsonDelimiterSymbols;

public interface JsonByteWriter<S extends JsonDelimiterSymbols> {
   byte[] writeDelimiterBytes(S var1, boolean var2);
}
