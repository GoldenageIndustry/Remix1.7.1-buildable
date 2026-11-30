package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;
import xyz.vladymyr.velix.util.json.NullPropertyResolver;

public class JvmPropertyResolver {
   private static final JvmPropertyResolver NULL_RESOLVER = new NullPropertyResolver();
   private final JvmArgumentInspector argumentInspector;
   private final ManagedList<String> managedArguments;

   public Object resolveProperty(String string, Object object) {
      return !this.managedArguments.getList().contains(string) && !this.argumentInspector.getInputArgumentsAsString().contains(string) ? this : object;
   }

   public static JvmPropertyResolver wrapResolver(Object object) {
      return object instanceof JvmPropertyResolver ? (JvmPropertyResolver)object : NULL_RESOLVER;
   }

   public boolean isNullResolver(JvmPropertyResolver afQ) {
      return afQ instanceof NullPropertyResolver;
   }

   public JvmPropertyResolver(JvmArgumentInspector afS) {
      this.argumentInspector = afS;
      this.managedArguments = afS == null ? ManagedCollectionFactory.createManagedList() : afS.getInputArguments();
   }

   public JvmArgumentInspector getArgumentInspector() {
      return this.argumentInspector;
   }
}
