package xyz.vladymyr.velix.crypto;

import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.Random;
import me.remix.client.RemixClientBootstrap;
import xyz.vladymyr.velix.auth.SecurityPermissionEntry;
import xyz.vladymyr.velix.auth.SubscriptionResolverRegistryImpl;
import xyz.vladymyr.velix.security.AbstractSecurityRequestHandler;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class PublicKeyImportCryptographicOperation implements CryptographicOperation {
   public static CryptographicResult lastResult;

   @Override
   public CryptographicResult encrypt(AbstractSecurityRequestHandler aeU) {
      RemixClientBootstrap.getIdentifierDigits();
      int[] var3 = new int[]{12, 9, 4, 5};
      return CryptographicResult.values()[var3[new Random().nextInt(var3.length)]];
   }

   @Override
   public CryptographicResult encryptWithKey(AbstractSecurityRequestHandler aeU, SignedCryptographicPayload afy) throws NoSuchAlgorithmException, InvalidCryptographicKeyException {
      RemixClientBootstrap.getIdentifierDigits();
      SecurityPermissionEntry var4 = afy.getPayload();
      if (!var4.isAtLimit() && !var4.hasPermissions() && !var4.isFull()) {
         ManagedList var5 = var4.getManagedPermissions();
         SubscriptionResolverRegistryImpl var6 = (SubscriptionResolverRegistryImpl)var4.getSecurityContext().getResolverContext().getResolverRegistry();

         for (int var7 = 0; var7 < var5.size(); var7++) {
            SignedCredentials var8 = var6.getById(var7);
            byte[] var9 = EncodedCredentials.DECODER.decode((String)var5.getAt(var7));
            X509EncodedKeySpec var10 = new X509EncodedKeySpec(var9);
            KeyFactory var11 = KeyFactory.getInstance("RSA");

            PublicKey var12;
            try {
               var12 = var11.generatePublic(var10);
            } catch (InvalidKeySpecException var14) {
               aeU.initialize();
               lastResult = CryptographicResult.INTERRUPTED_2;
               throw new InvalidCryptographicKeyException();
            }

            var8.verifySignature(var12);
            lastResult = CryptographicResult.SUCCESS_1;
         }

         return lastResult != CryptographicResult.INTERRUPTED_2 && lastResult == CryptographicResult.SUCCESS_1 ? CryptographicResult.FAILURE_4 : lastResult;
      } else {
         return CryptographicResult.SUCCESS_4;
      }
   }

   @Override
   public CryptographicResult getLastResult() {
      return lastResult;
   }
}
