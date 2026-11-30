package xyz.vladymyr.velix.crypto;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.util.function.StringSupplier3;

public final class ObfuscatedStringTripleOne implements StringSupplier3 {
   private static final String ENCRYPTED_MESSAGE_A = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider
      .getCodec()
      .decoded("F623E75AF30E62BBD73D6DF5B50BB7B5");
   private static final String ENCRYPTED_MESSAGE_B = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("ARCFOUR");
   private static final String ENCRYPTED_MESSAGE_C = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("IQPocArAwdwVlM8W");

   static String getThird() {
      return ENCRYPTED_MESSAGE_C;
   }

   static String getSecond() {
      return ENCRYPTED_MESSAGE_B;
   }

   @Override
   public String getFirst() {
      return ENCRYPTED_MESSAGE_A;
   }
}
