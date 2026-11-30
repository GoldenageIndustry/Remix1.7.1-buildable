package xyz.vladymyr.velix.util.json;

import xyz.vladymyr.velix.security.JvmPropertyResolver;

public class NullPropertyResolver extends JvmPropertyResolver {
   @Override
   public Object resolveProperty(String string, Object object) {
      return object;
   }

   public NullPropertyResolver() {
      super(null);
   }
}
