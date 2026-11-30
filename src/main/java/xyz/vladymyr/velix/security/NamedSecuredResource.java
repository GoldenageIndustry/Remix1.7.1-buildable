package xyz.vladymyr.velix.security;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import xyz.vladymyr.velix.auth.SecurityPermissionMatcher;
import xyz.vladymyr.velix.http.FormRequestSnapshot;
import xyz.vladymyr.velix.http.HttpConnectionResponse;
import xyz.vladymyr.velix.http.PutFormRequestBuilder;
import xyz.vladymyr.velix.http.TrustAllHttpClient;
import xyz.vladymyr.velix.http.UrlResourceLocator;
import xyz.vladymyr.velix.util.NamedValueEntry2;
import xyz.vladymyr.velix.util.collection.ManagedList;

public abstract class NamedSecuredResource<T> implements NamedValueEntry2 {
   private final String name;
   private final SecurityPermissionMatcher permissionMatcher;
   private final ManagedList<String> allowedValues;
   public static TrustAllHttpClient HTTP_CLIENT;

   @Override
   public SecurityPermissionMatcher getPermissionMatcher() {
      return this.permissionMatcher;
   }

   public static HttpConnectionResponse fetch(UrlResourceLocator aez) throws Exception {
      return SecurityPermissionInterceptor.previousValue
         .interceptResponse(
            aez,
            HTTP_CLIENT.execute(aez.getUrl().toURI(), FormRequestSnapshot.builder().requestBuilder(new PutFormRequestBuilder().toRequestBuilder()).build())
         );
   }

   public NamedSecuredResource(String string, List<String> list, SecurityPermissionMatcher afs) {
      this.name = string;
      this.allowedValues = new ManagedList<>(list);
      this.permissionMatcher = afs;
   }

   public ManagedList<String> getValues() {
      return this.allowedValues;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public abstract ManagedList<T> getAllowedValues() throws Exception;

   static {
      try {
         HTTP_CLIENT = new TrustAllHttpClient();
      } catch (KeyManagementException | NoSuchAlgorithmException var1) {
      }
   }
}
