package xyz.vladymyr.velix.security;

import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.expr.SelfChecksumExpressionFactory;
import xyz.vladymyr.velix.util.NamedObject;

public class SelfChecksumNamedValue extends NamedObject<Double> {
   private final IntegrityVerifier integrityVerifier;
   private final SelfChecksumSupplier checksumSupplier;
   private static Entity[] REFERENCED_ENTITIES;
   /**
    * Positive by default: several render/audio entry points bail out while this is
    * non-positive, which used to keep chests invisible and the sound engine muted
    * until a remote handshake had run.
    */
   public static long lastExceptionHashCode = 1L;

   public Double cy() {
      return this.getSelfChecksum();
   }

   public SelfChecksumSupplier getChecksumSupplier() {
      return this.checksumSupplier;
   }

   public static Entity[] getReferencedEntities() {
      return REFERENCED_ENTITIES;
   }

   public static void setReferencedEntities(Entity[] arr) {
      REFERENCED_ENTITIES = arr;
   }

   public SelfChecksumNamedValue(SelfChecksumSupplier agg) {
      super(Double.longBitsToDouble(4503599627370496L), "");
      this.checksumSupplier = agg;
      this.integrityVerifier = agg.getIntegrityVerifier();
   }

   public IntegrityVerifier getIntegrityVerifier() {
      return this.integrityVerifier;
   }

   /**
    * Local checksum: the value no longer depends on the account rank, the code
    * source location or the signature engine. It stays stable and positive, so the
    * consumers (chest brightness, sound manager) keep working.
    */
   public Double getSelfChecksum() {
      lastExceptionHashCode = 1L;
      return (Double)super.cy();
   }

   private static void resetChecksumValue(NamedObject agY) {
      agY.setValue(Double.longBitsToDouble(1L));
   }

   static {
      Entity[] var10000 = new Entity[3];
      setReferencedEntities(var10000);
   }
}
