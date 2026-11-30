package xyz.vladymyr.velix.auth;

import java.util.Arrays;
import java.util.Iterator;
import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.velix.http.HttpConnectionResponse;
import xyz.vladymyr.velix.http.UrlResourceLocator;
import xyz.vladymyr.velix.scripting.ScriptEngineProvider;
import xyz.vladymyr.velix.util.collection.IndexedArrayList;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class ValidatedStringListProvider extends AbstractStringListProvider {
   @Override
   public ManagedList<String> getAllowedValues() throws Exception {
      RemixClientSecurityBootstrap.getEntityArray();
      IndexedArrayList var2 = new IndexedArrayList();

      for (String var4 : this.getValues().getList()) {
         var2.remove((UrlResourceLocator)ScriptEngineProvider.INSTANCE.getInvoker().invokeFunction("tUrl", this.getName() + var4));
      }

      int var8 = -1;
      IndexedArrayList var9 = new IndexedArrayList();
      Iterator var5 = var2.iterator();

      while (var5.hasNext()) {
         var8++;
         HttpConnectionResponse var6 = fetch((UrlResourceLocator)var5.next());
         var9.remove(var6);
         if (var6.getResponseBody().isEmpty()
            || var6.getResponseBody().contains("This page is no longer available")
            || var6.getResponseBody().contains("<html")
            || !var6.getResponseBody().contains("-")) {
            return ManagedCollectionFactory.createManagedList();
         }
      }

      ManagedList var10 = ManagedCollectionFactory.createManagedList();

      for (Object _obj_42 : var9) {
         HttpConnectionResponse var7 = (HttpConnectionResponse)_obj_42;
         var10.addAll(Arrays.asList(var7.getResponseBody().split("\n")));
      }

      return var10;
   }

   public ValidatedStringListProvider(SecurityPermissionMatcher afs, String... arr) {
      super("https://pastebin.com/raw/", afs, arr);
   }
}
