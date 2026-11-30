package xyz.vladymyr.velix.util.function;

import me.remix.client.RemixClientSecurityBootstrap;

public final class EncryptedStringTripleSupplierAjk implements StringSupplier3 {
   private static final String FIRST_STRING = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("36B84F8E3FBA5BF993E3BA352D62D146");
   private static final String SECOND_STRING = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("ARCFOUR");
   private static final String THIRD_STRING = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("lCiVQaLdcSUAtfAa");

   public static String getSecondString() {
      return SECOND_STRING;
   }

   public static String getThirdString() {
      return THIRD_STRING;
   }

   @Override
   public String getFirst() {
      return FIRST_STRING;
   }
}
