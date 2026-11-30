package xyz.vladymyr.velix.util.collection;

import xyz.vladymyr.velix.auth.AuthResultCodeSupplier;
import xyz.vladymyr.velix.security.JvmSecurityPropertyValue;

public final class IndexedStringCollection extends IndexedArrayCollection<String> {
   public IndexedStringCollection() {
      super(
         0, new int[]{2}, new String[]{JvmSecurityPropertyValue.FALLBACK_VALUE, JvmSecurityPropertyValue.DEFAULT_VALUE, JvmSecurityPropertyValue.PROPERTY_NAME}
      );
   }

   @Override
   public Class<? extends xyz.vladymyr.velix.util.function.ResultSupplier> getElementType() {
      return AuthResultCodeSupplier.class;
   }
}
