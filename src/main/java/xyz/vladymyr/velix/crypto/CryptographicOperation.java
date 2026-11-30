package xyz.vladymyr.velix.crypto;

import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.velix.security.AbstractSecurityRequestHandler;

public interface CryptographicOperation {
   CryptographicResult getLastResult();

   CryptographicResult encrypt(AbstractSecurityRequestHandler var1);

   CryptographicResult encryptWithKey(AbstractSecurityRequestHandler var1, SignedCryptographicPayload var2) throws NoSuchAlgorithmException, InvalidCryptographicKeyException;
}
