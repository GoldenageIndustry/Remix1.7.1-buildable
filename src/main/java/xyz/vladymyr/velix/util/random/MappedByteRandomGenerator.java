package xyz.vladymyr.velix.util.random;

import java.util.Random;
import xyz.vladymyr.velix.util.AbstractRandomGenerator;
import xyz.vladymyr.velix.util.JsonParseNode;
import xyz.vladymyr.velix.util.RandomGenerator;

public final class MappedByteRandomGenerator extends AbstractRandomGenerator {
   private final JsonParseNode parseNode;
   private final int[] byteMappings;

   @Override
   public Object[] generate(Random random, byte byte2, byte byte3) {
      return new Object[0];
   }

   public MappedByteRandomGenerator(int integer1, int integer2, int[] arr, JsonParseNode akQ) {
      super(integer1, integer2);
      this.byteMappings = arr;
      this.parseNode = akQ;
   }

   public MappedByteRandomGenerator(RandomGenerator ala1, RandomGenerator ala2, int integer3, int integer4, int[] arr, JsonParseNode akQ) {
      super(ala1, ala2, integer3, integer4);
      this.byteMappings = arr;
      this.parseNode = akQ;
   }

   public int[] getByteMappings() {
      return this.byteMappings;
   }

   public JsonParseNode getParseNode() {
      return this.parseNode;
   }

   @Override
   public byte computeByte(byte byte1, byte byte2) {
      return 0;
   }
}
