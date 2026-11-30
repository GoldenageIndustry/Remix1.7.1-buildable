package xyz.vladymyr.velix.crypto.serialize;

import java.nio.charset.Charset;

public final class StringSerializer implements xyz.vladymyr.velix.util.StringSerializer {
   final Charset charset;

   public byte[] encodeString(String string) {
      return this.serialize(string);
   }

   @Override
   public byte[] serialize(String object) {
      return this.encodeString(object);
   }

   @Override
   public Charset getCharset() {
      return this.charset;
   }

   public StringSerializer(Charset charset) {
      this.charset = charset;
   }
}
