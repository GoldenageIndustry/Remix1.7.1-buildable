package xyz.vladymyr.velix.crypto;

import java.util.List;
import org.apache.commons.lang3.ArrayUtils;
import xyz.vladymyr.velix.util.collection.IndexedArrayList;

public enum SignatureEncodingFunction {
   INSTANCE;

   private static final SignatureEncodingFunction[] VALUES = new SignatureEncodingFunction[]{INSTANCE};

   String encodeSignature(AbstractSignaturePairFactory ajX, EncodedCredentials aie, boolean boolean3) throws InvalidCryptographicKeyException, InvalidSignatureException {
      IndexedArrayList var5 = ajX.sign((boolean3 ? aie.getPassword() : aie.getExtra()).getBytes());
      List var6 = var5.asList();
      Byte[] var7 = (Byte[])var6.toArray(new Byte[var6.size()]);
      return EncodedCredentials.ENCODER.encodeToString(ArrayUtils.toPrimitive(var7));
   }
}
