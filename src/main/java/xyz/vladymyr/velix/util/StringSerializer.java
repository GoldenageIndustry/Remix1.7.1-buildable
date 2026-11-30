package xyz.vladymyr.velix.util;

import java.nio.charset.Charset;

public interface StringSerializer extends ObjectSerializer<String> {
   static StringSerializer withCharset(Charset charset) {
      return new xyz.vladymyr.velix.crypto.serialize.StringSerializer(charset);
   }

   Charset getCharset();

   default byte[] serialize(String string) {
      Charset var2 = this.getCharset();
      return var2 != null ? string.getBytes(var2) : new byte[0];
   }
}
