package xyz.vladymyr.velix.util;

import java.util.Random;

public interface RandomGenerator {
   int RESULT_0 = 0;
   int RESULT_1_ALT = 1;
   int NEGATIVE_1 = -1;
   int RESULT_0_ALT = 0;
   int RESULT_2 = 2;
   int NEGATIVE_2 = -2;
   int RESULT_4 = 4;
   int RESULT_1 = 1;
   int RESULT_3 = 3;
   int RESULT_6 = 6;

   byte computeByte(byte var1, byte var2);

   RandomGenerator copyState(RandomGenerator var1);

   void setInitialized(boolean var1);

   boolean isInitialized();

   RandomGenerator copyGenerator();

   RandomGenerator applyState(RandomGenerator var1);

   Object[] generate(Random var1, byte var2, byte var3);

   RandomGenerator invertGenerator();

   int nextInt();

   int getStateLength();
}
