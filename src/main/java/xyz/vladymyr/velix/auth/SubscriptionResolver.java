package xyz.vladymyr.velix.auth;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.velix.crypto.InvalidSignatureException;
import xyz.vladymyr.velix.crypto.SignedCredentials;
import xyz.vladymyr.velix.scripting.ScriptFunction;

public interface SubscriptionResolver {
   SignedCredentials resolve(ScriptFunction var1) throws InvalidSignatureException, InvalidKeyException, NoSuchAlgorithmException;

   String getIdentifier();
}
