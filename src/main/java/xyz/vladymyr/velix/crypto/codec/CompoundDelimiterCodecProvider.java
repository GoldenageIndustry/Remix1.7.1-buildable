package xyz.vladymyr.velix.crypto.codec;

import xyz.vladymyr.velix.crypto.json.JsonDelimiterCodec;
import xyz.vladymyr.velix.crypto.serialize.CompoundDelimiterSymbols;
import xyz.vladymyr.velix.crypto.serialize.DelimiterCollector;
import xyz.vladymyr.velix.util.json.JsonDelimiterCodecFactory;
import xyz.vladymyr.velix.util.json.JsonDelimiterCodecProvider;

public final class CompoundDelimiterCodecProvider<T> implements JsonDelimiterCodecProvider<CompoundDelimiterSymbols, T> {
   private final JsonDelimiterCodecFactory factory;
   private final JsonDelimiterCodec<CompoundDelimiterSymbols, T> codec;
   private final DelimiterCollector<CompoundDelimiterSymbols, T> collector;

   @Override
   public JsonDelimiterCodecFactory getFactory() {
      return this.factory;
   }

   public CompoundDelimiterCodecProvider(JsonDelimiterCodecFactory alq) {
      this.factory = alq;
      this.codec = new xyz.vladymyr.velix.util.json.JsonDelimiterCodec<>(alq);
      this.collector = new CompoundDelimiterCollector<>(alq);
   }

   @Override
   public DelimiterCollector<CompoundDelimiterSymbols, T> getCollector() {
      return this.collector;
   }

   @Override
   public JsonDelimiterCodec<CompoundDelimiterSymbols, T> getCodec() {
      return this.codec;
   }
}
