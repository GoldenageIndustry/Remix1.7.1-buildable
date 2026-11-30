package xyz.vladymyr.velix.auth.subscription;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.auth.SubscriptionResolver;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;

public final class SubscriptionResolverAju implements SubscriptionResolver {
   @Override
   public SignedCredentials resolve(ScriptFunction aiH) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      return new SignedCredentials("cpu", (String)((MethodFunction)aiH).apply("sun.cpu.endian"));
   }

   @Override
   public String getIdentifier() {
      return RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("gP");
   }
}
