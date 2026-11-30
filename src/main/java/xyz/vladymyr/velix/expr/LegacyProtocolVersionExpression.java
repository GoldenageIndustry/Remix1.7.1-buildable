package xyz.vladymyr.velix.expr;

import xyz.vladymyr.velix.auth.AbstractStringListProvider;
import xyz.vladymyr.velix.auth.StringListProvider;
import xyz.vladymyr.velix.auth.ValidatedStringListProvider;
import xyz.vladymyr.velix.http.ConnectionHandshakeException;
import xyz.vladymyr.velix.http.NetworkProtocolException;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class LegacyProtocolVersionExpression extends NamedEntityExpression {
   private final AbstractStringListProvider fallbackVersionProvider;
   public static Class resolvedExceptionClass;
   public static boolean fallbackUsed;
   private final AbstractStringListProvider primaryVersionProvider;

   @Override
   public Double evaluate(NamedObject agY) {
      NamedEntityExpression.getEntities();
      ManagedList var3 = this.loadVersionNames();
      String[] var4 = (String[])var3.toArray(new String[var3.size()]);
      int var5 = 0;

      for (int var6 = var4.length; var5 < var6; var5++) {
         if (var4[var5].startsWith("1.7.1") && var4[var5].contains("-") && this.getName().equalsIgnoreCase(var4[var5].split("-")[1])) {
            resolvedExceptionClass = NetworkProtocolException.class;
            return (Double)agY.setValue(Double.longBitsToDouble(98123L));
         }
      }

      resolvedExceptionClass = ConnectionHandshakeException.class;
      long var7 = 8767628153872614537L;
      return (Double)agY.setValue(Double.longBitsToDouble(194815282L));
   }

   private ManagedList<String> loadVersionNames() {
      ManagedList var1;
      try {
         var1 = this.primaryVersionProvider.getAllowedValues();
      } catch (Exception var6) {
         try {
            fallbackUsed = true;
            var1 = this.fallbackVersionProvider.getAllowedValues();
         } catch (Exception var5) {
            var1 = ManagedCollectionFactory.createManagedList();
         }
      }

      if (var1 == null || var1.isEmpty()) {
         try {
            fallbackUsed = true;
            var1 = this.fallbackVersionProvider.getAllowedValues();
         } catch (Exception var4) {
            var1 = ManagedCollectionFactory.createManagedList();
         }
      }

      return var1;
   }

   public LegacyProtocolVersionExpression(String string) {
      super(string);
      NamedEntityExpression.getEntities();
      this.primaryVersionProvider = new ValidatedStringListProvider(null, "Kf7na5sD");
      this.fallbackVersionProvider = new StringListProvider(null, "TJ6id");
   }
}
