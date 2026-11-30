package xyz.vladymyr.velix.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import me.remix.client.RemixClientSecurityBootstrap;
import xyz.vladymyr.security.indirection.MethodFunction;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;

public final class SubscriptionResolverAkt implements SubscriptionResolver {
   @Override
   public SignedCredentials resolve(ScriptFunction aiH) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException {
      return new SignedCredentials("cpu list", (String)((MethodFunction)aiH).apply("sun.cpu.isalist"));
   }

   @Override
   public String getIdentifier() {
      return RemixClientSecurityBootstrap.jsonDelimiterCodecProvider.getCodec().decoded("gP");
   }
}
