package xyz.vladymyr.velix.util.function;

import me.remix.client.RemixClientSecurityBootstrap;

public final class EncryptedStringTripleSupplierAjs implements StringSupplier3 {
   private static final String FIRST_STRING = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("9D5ED678FE57BCCA610140957AFAB571");
   private static final String SECOND_STRING = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("ARCFOUR");
   private static final String THIRD_STRING = RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("JiEAqFTa3TeTptES");

   public static String getThirdString() {
      return THIRD_STRING;
   }

   public static String getSecondString() {
      return SECOND_STRING;
   }

   @Override
   public String getFirst() {
      return FIRST_STRING;
   }
}
