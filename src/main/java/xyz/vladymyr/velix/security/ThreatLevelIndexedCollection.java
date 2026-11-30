package xyz.vladymyr.velix.security;

import xyz.vladymyr.velix.util.collection.IndexedEnumCollection;
import xyz.vladymyr.velix.util.function.ResultSupplier;

public final class ThreatLevelIndexedCollection extends IndexedEnumCollection<ThreatLevel> {
   @Override
   public Class<? extends ResultSupplier> getElementType() {
      return WindowsSystemThreatDetector.class;
   }

   public ThreatLevelIndexedCollection() {
      super(1, new int[]{3, 5}, ThreatLevel.MALICIOUS);
   }
}
