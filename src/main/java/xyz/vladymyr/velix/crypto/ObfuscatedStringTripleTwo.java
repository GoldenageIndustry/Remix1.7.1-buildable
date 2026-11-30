package xyz.vladymyr.velix.crypto;

import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.util.function.StringSupplier3;

public final class ObfuscatedStringTripleTwo implements StringSupplier3 {
   private static final String ENCRYPTED_MESSAGE_A = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider
      .getCodec()
      .decoded("4C614360DA93C0A041B22E537DE151EB");
   private static final String ENCRYPTED_MESSAGE_B = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("ARCFOUR");
   private static final String ENCRYPTED_MESSAGE_C = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("stbstVn7Wq231BHY");

   static String getSecond() {
      return ENCRYPTED_MESSAGE_B;
   }

   static String getThird() {
      return ENCRYPTED_MESSAGE_C;
   }

   @Override
   public String getFirst() {
      return ENCRYPTED_MESSAGE_A;
   }
}
