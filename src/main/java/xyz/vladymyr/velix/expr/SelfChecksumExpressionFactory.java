package xyz.vladymyr.velix.expr;

import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import xyz.vladymyr.velix.http.EmptyUriSyntaxException;
import xyz.vladymyr.velix.security.SelfChecksumSupplier;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.function.ConsumerCallback;

public final class SelfChecksumExpressionFactory {
   public static NamedEntityExpression evaluateSelfChecksum(SelfChecksumSupplier agg, NamedObject agY, ConsumerCallback<NamedObject> afY) {
      try {
         return new LegacyProtocolVersionExpression(agg.calculateSelfChecksum());
      } catch (EmptyUriSyntaxException | IOException | NoSuchAlgorithmException var4) {
         afY.accept(agY);
         return new SelfChecksumFallbackExpression();
      }
   }
}
