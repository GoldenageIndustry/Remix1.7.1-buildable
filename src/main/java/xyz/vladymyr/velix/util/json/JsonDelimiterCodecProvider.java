package xyz.vladymyr.velix.util.json;

import xyz.vladymyr.velix.crypto.serialize.DelimiterCollector;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;

public interface JsonDelimiterCodecProvider<S extends JsonDelimiterSymbols, T> {
   xyz.vladymyr.velix.crypto.json.JsonDelimiterCodec<S, T> getCodec();

   JsonDelimiterCodecFactory getFactory();

   DelimiterCollector<S, T> getCollector();
}
