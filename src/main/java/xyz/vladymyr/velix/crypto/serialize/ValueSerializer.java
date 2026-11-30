package xyz.vladymyr.velix.crypto.serialize;

import xyz.vladymyr.velix.crypto.ByteReader;
import xyz.vladymyr.velix.crypto.MessageSigner;
import xyz.vladymyr.velix.util.ObjectDeserializer;

public interface ValueSerializer<T> {
   MessageSigner readValue(byte[] var1, ByteReader var2);

   ObjectDeserializer<T> getDeserializer(MessageSigner var1);

   ObjectDeserializer<T> getDefaultDeserializer();

   ObjectDeserializer<T> deserializeBytes(byte[] var1, ByteReader var2);

   MessageSigner getSignerByIndex(int var1);

   ObjectDeserializer<T> getDeserializerByIndex(int var1);

   MessageSigner getDefaultSigner();

   ObjectDeserializer<T> appendSerialized(MessageSigner var1, ObjectDeserializer<T> var2);
}
