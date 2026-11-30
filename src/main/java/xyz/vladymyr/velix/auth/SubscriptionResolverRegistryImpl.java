package xyz.vladymyr.velix.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverAjN;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverAjP;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverAju;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverAjw;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverAjy;
import xyz.vladymyr.velix.auth.subscription.SubscriptionResolverRegistry;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;
import xyz.vladymyr.velix.scripting.SystemScriptFunctionRegistry;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class SubscriptionResolverRegistryImpl implements SubscriptionResolverRegistry {
   private static boolean initialized;
   private static final SubscriptionResolver[] RESOLVERS = new SubscriptionResolver[]{
      new SubscriptionResolverAjP(),
      new SuffixSubscriptionResolver(),
      new DirectSubscriptionResolverFour(),
      new DirectSubscriptionResolverThree(),
      new DirectSubscriptionResolverOne(),
      new SubscriptionResolverAkt(),
      new SubscriptionResolverAkr(),
      new SubscriptionResolverAjw(),
      new SubscriptionResolverAjN(),
      new DirectSubscriptionResolverTwo(),
      new SubscriptionResolverAjy(),
      new SubscriptionResolverAju(),
      new DirectSubscriptionResolverFive()
   };
   public final ManagedMap<String, SignedCredentials> resolverEntries = ManagedCollectionFactory.wrapManagedMap(new LinkedHashMap<>());

   public static boolean isInitialized() {
      return false;
   }

   private static SignedCredentials putIfAbsent(String string, SignedCredentials aid) {
      return null;
   }

   @Override
   public int indexOf(String string) {
      SignedCredentials var2 = this.resolverEntries.get(string);
      return var2 != null ? 1 : -1;
   }

   @Override
   public void put(String string, SignedCredentials aid) {
      if (!this.resolverEntries.containsKey(string)) {
         this.resolverEntries.put(string, aid);
      }
   }

   @Override
   public void clear() {
      this.resolverEntries.get().replaceAll(SubscriptionResolverRegistryImpl::putIfAbsent);
   }

   @Override
   public String normalize(String string) {
      return this.resolverEntries.containsKey(string) ? this.resolverEntries.get(string).getEncodedCredentials().getUsername() : "";
   }

   public static void setInitialized(boolean boolean1) {
      initialized = boolean1;
   }

   @Override
   public void reset() throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      SubscriptionResolver[] var2 = RESOLVERS;
      isInitialized();

      for (SubscriptionResolver var5 : var2) {
         ScriptFunction var6 = SystemScriptFunctionRegistry.scriptFunctions.get(var5.getIdentifier());
         if (var6 != null) {
            SignedCredentials var7 = var5.resolve(var6);
            this.put(var7.getEncodedCredentials().getEncodedCredentials(), var7);
         }
      }
   }

   @Override
   public boolean contains(String string) {
      return this.resolverEntries.containsKey(string) ? this.resolverEntries.remove(string) != null : false;
   }

   @Override
   public SignedCredentials getById(int integer) {
      return new ArrayList<>(this.resolverEntries.get().values()).get(integer);
   }

   @Override
   public int count() {
      ensureInitialized();
      int var2 = 0;

      for (SignedCredentials var4 : this.resolverEntries.values()) {
         var2++;
      }

      return var2;
   }

   @Override
   public void registerResolver(String string, SubscriptionResolver ajE) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      if (!this.resolverEntries.containsKey(string)) {
         ScriptFunction var3 = SystemScriptFunctionRegistry.scriptFunctions.get(ajE.getIdentifier());
         if (var3 != null) {
            SignedCredentials var4 = ajE.resolve(var3);
            this.resolverEntries.put(string, var4);
         }
      }
   }

   public static boolean ensureInitialized() {
      return initialized;
   }

   @Override
   public int size() {
      isInitialized();
      int var2 = 0;

      for (String var4 : this.resolverEntries.keySet()) {
         var2 += this.indexOf(var4);
      }

      return var2;
   }

   @Override
   public String getCurrentKey() {
      ensureInitialized();
      String var2 = null;

      for (SignedCredentials var4 : this.resolverEntries.values()) {
         var2 = var2 + var4.getEncodedCredentials().getUsername();
      }

      return var2;
   }

   static {
      setInitialized(true);
   }
}
