package xyz.vladymyr.velix.util.random;

import java.util.Random;
import xyz.vladymyr.velix.util.AbstractRandomGenerator;
import xyz.vladymyr.velix.util.RandomGenerator;

public final class ParityRandomGenerator extends AbstractRandomGenerator {
   private final boolean twoStepAdjustment;

   public ParityRandomGenerator(int integer1, int integer2, boolean boolean3) {
      super(integer1, integer2);
      this.twoStepAdjustment = boolean3;
   }

   @Override
   public Object[] generate(Random random, byte byte2, byte byte3) {
      byte var5 = -1;
      AbstractRandomGenerator.initializeState();
      boolean var6 = false;
      boolean var7 = byte2 - 1 < 0;
      boolean var8 = byte2 % 2 == 0;
      boolean var9 = byte2 != 1 && byte2 != 0;
      if (var9) {
         var6 = random.nextBoolean();
         byte2 = (byte)(var6 ? (var7 ? byte2 + 2 : byte2 - 2) : (var7 ? byte2 + 1 : byte2 - 1));
         var5 = (byte)(var7 ? 4 : 3);
      } else if (!var8) {
         byte2--;
         var5 = 3;
         var6 = false;
      }

      return new Object[]{new ParityRandomGenerator(var5, 0, var6), byte2};
   }

   @Override
   public byte computeByte(byte byte1, byte byte2) {
      if (!this.isInitialized()) {
         return byte1;
      }

      switch (this.nextInt()) {
         case 3:
            if (this.twoStepAdjustment) {
               byte1 = (byte)(byte1 + 2);
            } else {
               byte1++;
            }
            break;
         case 4:
            if (this.twoStepAdjustment) {
               byte1 = (byte)(byte1 - 2);
            } else {
               byte1--;
            }
            break;
         default:
            throw new UnsupportedOperationException();
      }

      return byte1;
   }

   public ParityRandomGenerator(RandomGenerator ala1, RandomGenerator ala2, int integer3, int integer4, boolean boolean5) {
      super(ala1, ala2, integer3, integer4);
      this.twoStepAdjustment = boolean5;
   }

   public boolean isActive() {
      return this.twoStepAdjustment;
   }
}
