package xyz.vladymyr.velix.util;

import xyz.vladymyr.velix.crypto.KeyPairGeneratorProvider;
import xyz.vladymyr.velix.crypto.SignatureSigner;

public interface PairFactory {
   KeyPairGeneratorProvider getKeyPairGeneratorProvider();

   SignatureSigner getSignatureSigner();
}
