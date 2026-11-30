package xyz.vladymyr.velix.auth.subscription;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.velix.auth.SubscriptionResolver;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;

public interface SubscriptionResolverRegistry {
   int NOT_FOUND = -1;
   int FALSE = 0;
   int TRUE = 1;

   void put(String var1, SignedCredentials var2);

   void registerResolver(String var1, SubscriptionResolver var2) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException;

   SignedCredentials getById(int var1);

   String normalize(String var1);

   String getCurrentKey();

   void reset() throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException;

   boolean contains(String var1);

   int indexOf(String var1);

   void clear();

   int size();

   int count();
}
