package xyz.vladymyr.velix.auth.subscription;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import net.minecraft.entity.Entity;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.auth.SubscriptionResolver;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;

public final class SubscriptionResolverAjP implements SubscriptionResolver {
   private static Entity[] entities;

   public static void setEntities(Entity[] arr) {
      entities = arr;
   }

   public static Entity[] getEntities() {
      return entities;
   }

   @Override
   public SignedCredentials resolve(ScriptFunction aiH) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      return new SignedCredentials("username-home", (String)((MethodFunction)aiH).apply("user.home"));
   }

   @Override
   public String getIdentifier() {
      return "gP";
   }

   static {
      setEntities(new Entity[3]);
   }
}
