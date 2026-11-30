package xyz.vladymyr.velix.expr;

import xyz.vladymyr.velix.util.NamedObject;

public final class SelfChecksumFallbackExpression extends NamedEntityExpression {
   @Override
   public Double evaluate(NamedObject agY) {
      return (Double)agY.setValue(-1022.0);
   }

   public SelfChecksumFallbackExpression() {
      super("");
   }
}
