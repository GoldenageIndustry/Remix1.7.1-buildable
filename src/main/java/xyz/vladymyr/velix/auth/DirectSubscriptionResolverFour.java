package xyz.vladymyr.velix.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;

public final class DirectSubscriptionResolverFour implements SubscriptionResolver {
   @Override
   public SignedCredentials resolve(ScriptFunction aiH) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      return new SignedCredentials("system processors", (String)((MethodFunction)aiH).apply("NUMBER_OF_PROCESSORS"));
   }

   @Override
   public String getIdentifier() {
      return "gE";
   }
}
