package xyz.vladymyr.velix.util;

public interface ObjectDeserializer<T> {
   T deserialize(byte[] var1, ObjectSerializer var2);
}
