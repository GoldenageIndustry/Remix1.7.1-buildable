package xyz.vladymyr.velix.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;

public final class DirectSubscriptionResolverFive implements SubscriptionResolver {
   @Override
   public SignedCredentials resolve(ScriptFunction aiH) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      return new SignedCredentials("unicode encoding", (String)((MethodFunction)aiH).apply("sun.io.unicode.encoding"));
   }

   @Override
   public String getIdentifier() {
      return "gP";
   }
}
