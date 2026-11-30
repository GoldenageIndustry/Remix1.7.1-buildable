package xyz.vladymyr.velix.util.random;

import xyz.vladymyr.velix.util.AbstractRandomGenerator;
import xyz.vladymyr.velix.util.RandomGenerator;

public abstract class AbstractBiasedRandomGenerator extends AbstractRandomGenerator {
   public AbstractBiasedRandomGenerator(RandomGenerator ala1, RandomGenerator ala2, int integer3, int integer4) {
      super(ala1, ala2, integer3, integer4);
   }

   public AbstractBiasedRandomGenerator(int integer1, int integer2) {
      super(integer1, integer2);
   }
}
