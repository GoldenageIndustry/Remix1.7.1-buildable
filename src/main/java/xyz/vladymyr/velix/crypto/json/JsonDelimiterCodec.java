package xyz.vladymyr.velix.crypto.json;

import xyz.vladymyr.velix.crypto.ByteReader;
import xyz.vladymyr.velix.crypto.MessageSigner;
import xyz.vladymyr.velix.crypto.serialize.ValueSerializer;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.ObjectSerializer;
import xyz.vladymyr.velix.util.json.JsonByteWriter;
import xyz.vladymyr.velix.util.json.JsonSerializer;

public interface JsonDelimiterCodec<S extends JsonDelimiterSymbols, T> {
   T parseWithByteReader(S var1, ByteReader var2);

   boolean isPrettyPrint();

   T parseWithOptions(T var1, ByteReader var2);

   T serializeWithOptions(T var1, MessageSigner var2);

   T parseSymbols(S var1);

   T serializeWithSigner(S var1, MessageSigner var2);

   T deserializeWithVersion(T var1, int var2);

   ObjectSerializer<T> getObjectSerializer();

   JsonSerializer<S, T> getJsonSerializer();

   boolean supportsSerialization();

   T parse(S var1, int var2);

   T map(T var1);

   default T decoded(T plainValue) {
      return plainValue;
   }

   ValueSerializer<T> getValueSerializer();

   JsonByteWriter<S> getJsonByteWriter();
}
