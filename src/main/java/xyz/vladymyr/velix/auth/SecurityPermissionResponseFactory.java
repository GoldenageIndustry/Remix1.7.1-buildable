package xyz.vladymyr.velix.auth;

import java.util.Collections;
import java.util.List;
import xyz.vladymyr.velix.crypto.CipherKeySpec;
import xyz.vladymyr.velix.crypto.SignatureComponentFactory;
import xyz.vladymyr.velix.http.HttpConnectionResponse;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;
import xyz.vladymyr.velix.util.function.ListSelector;
import xyz.vladymyr.velix.util.function.SwitchResolver;

public class SecurityPermissionResponseFactory implements SignatureComponentFactory {
   private final ListSelector permissionListSelector;
   private static int[] cachedLineOffsets;
   private final SwitchResolver rankResolver;

   @Override
   public ManagedList<SecurityPermissionEntry> createNamedValue(HttpConnectionResponse aeO) {
      getLineOffsets();
      String var3 = aeO.getResponseBody();
      if (!var3.contains("-")) {
         return ManagedCollectionFactory.wrapManagedList(Collections.emptyList());
      }

      ManagedList var4 = ManagedCollectionFactory.createManagedList();
      if (var3.contains("<html")) {
         return ManagedCollectionFactory.wrapManagedList(Collections.emptyList());
      }

      if (var3.contains("This page is no longer available")) {
         return ManagedCollectionFactory.wrapManagedList(Collections.emptyList());
      }

      String[] var5 = var3.split("\n");
      boolean var6 = false;

      for (String var10 : var5) {
         if (var10.contains("-")) {
            String[] var11 = var10.split("-");
            int var12 = var11.length;
            if (var12 == 4) {
               List var13 = this.permissionListSelector.selectMatching(var11[--var12]);
               String var14 = var11[--var12];
               AccountRank var15 = this.rankResolver.resolve(var11[--var12]);
               String var16 = var11[--var12];
               if (((String)var13.get(0)).length() != 1) {
                  try {
                     var4.add(
                        new SecurityPermissionEntry(
                           new RankSecurityContext(new SubscriptionResolverContext2(new CipherKeySpec(var16, true), null, var14), var15), var13
                        )
                     );
                  } catch (Exception var17) {
                  }
               }
            }
         }
      }

      return var4;
   }

   public SecurityPermissionResponseFactory(SwitchResolver ajT, ListSelector akh) {
      this.rankResolver = ajT;
      this.permissionListSelector = akh;
   }

   public static void setLineOffsets(int[] arr) {
      cachedLineOffsets = arr;
   }

   @Override
   public SwitchResolver createSigner() {
      return this.rankResolver;
   }

   public static int[] getLineOffsets() {
      return cachedLineOffsets;
   }

   @Override
   public ListSelector createKeyFactory() {
      return this.permissionListSelector;
   }

   static {
      setLineOffsets(null);
   }
}
