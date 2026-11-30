package xyz.vladymyr.velix.util.random;

import java.util.Random;
import xyz.vladymyr.velix.util.AbstractRandomGenerator;
import xyz.vladymyr.velix.util.RandomGenerator;

public final class UnsupportedRandomGenerator extends AbstractRandomGenerator {
   @Override
   public byte computeByte(byte byte1, byte byte2) {
      throw new UnsupportedOperationException();
   }

   public UnsupportedRandomGenerator(int integer1, int integer2) {
      super(integer1, integer2);
   }

   public UnsupportedRandomGenerator(RandomGenerator ala1, RandomGenerator ala2, int integer3, int integer4) {
      super(ala1, ala2, integer3, integer4);
   }

   @Override
   public Object[] generate(Random random, byte byte2, byte byte3) {
      throw new UnsupportedOperationException();
   }
}
