package xyz.vladymyr.velix.util.json;

import java.util.List;
import java.util.Random;
import xyz.vladymyr.velix.crypto.serialize.DelimiterCollector;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.ObjectSerializer;
import xyz.vladymyr.velix.util.RandomGenerator;

public abstract class AbstractDelimiterCollector<S extends JsonDelimiterSymbols, T> implements DelimiterCollector<S, T> {
   private static String[] ignoredFieldNames;
   private final boolean includeClassName;
   private final int maxDepth;
   private final ObjectSerializer<T> objectSerializer;
   private final List<RandomGenerator> randomGenerators;
   private final Random random;

   @Override
   public int getMaxDepth() {
      return this.maxDepth;
   }

   @Override
   public List<RandomGenerator> getRandomGenerators() {
      return this.randomGenerators;
   }

   public static String[] getIgnoredFieldNames() {
      return ignoredFieldNames;
   }

   public static void setIgnoredFieldNames(String[] arr) {
      ignoredFieldNames = arr;
   }

   @Override
   public ObjectSerializer<T> getObjectSerializer() {
      return this.objectSerializer;
   }

   @Override
   public boolean includesClassName() {
      return this.includeClassName;
   }

   public AbstractDelimiterCollector(JsonDelimiterCodecFactory<S, T> alq) {
      this.random = alq.getRandom();
      this.objectSerializer = alq.getObjectSerializer();
      this.randomGenerators = alq.getRandomGenerators();
      this.includeClassName = alq.isPrettyPrint();
      this.maxDepth = alq.getMaxDepth();
   }

   @Override
   public Random getRandom() {
      return this.random;
   }
}
