package xyz.vladymyr.velix.util;

public abstract class AbstractRandomGenerator implements RandomGenerator {
   private RandomGenerator applySourceGenerator;
   private static int[] STATE_SEED;
   private boolean initialized;
   private final int seedTwo;
   private RandomGenerator copySourceGenerator;
   private final int seedOne;

   @Override
   public boolean isInitialized() {
      return this.initialized;
   }

   @Override
   public int getStateLength() {
      return this.seedTwo;
   }

   public AbstractRandomGenerator(RandomGenerator ala1, RandomGenerator ala2, int integer3, int integer4) {
      initializeState();
      this.applySourceGenerator = ala1;
      if (ala1 != null) {
         ala1.applyState(this);
      }

      this.copySourceGenerator = ala2;
      if (ala2 != null) {
         ala2.copyState(this);
      }

      this.seedOne = integer3;
      this.seedTwo = integer4;
      this.initialized = true;
   }

   @Override
   public int nextInt() {
      return this.seedOne;
   }

   @Override
   public RandomGenerator copyGenerator() {
      return this.applySourceGenerator;
   }

   @Override
   public void setInitialized(boolean boolean1) {
      this.initialized = boolean1;
   }

   @Override
   public RandomGenerator copyState(RandomGenerator ala) {
      this.applySourceGenerator = ala;
      return ala;
   }

   @Override
   public RandomGenerator invertGenerator() {
      return this.copySourceGenerator;
   }

   @Override
   public RandomGenerator applyState(RandomGenerator ala) {
      this.copySourceGenerator = ala;
      return ala;
   }

   public static int[] initializeState() {
      return STATE_SEED;
   }

   public static void setState(int[] arr) {
      STATE_SEED = arr;
   }

   public AbstractRandomGenerator(int integer1, int integer2) {
      this.applySourceGenerator = null;
      this.copySourceGenerator = null;
      this.seedOne = integer1;
      this.seedTwo = integer2;
      this.initialized = true;
   }
}
