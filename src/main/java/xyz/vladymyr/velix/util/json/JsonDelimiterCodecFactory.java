package xyz.vladymyr.velix.util.json;

import java.util.List;
import java.util.Random;
import xyz.vladymyr.velix.crypto.serialize.ValueSerializer;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.ObjectSerializer;
import xyz.vladymyr.velix.util.RandomGenerator;
import xyz.vladymyr.velix.util.net.PacketHandlerHolder;

public final class JsonDelimiterCodecFactory<S extends JsonDelimiterSymbols, T> {
   private final Random random;
   private static boolean factoryAvailable;
   private final JsonSerializer<S, T> jsonSerializer;
   private final ObjectSerializer<T> objectSerializer;
   private final boolean includeTypeInfo;
   private final JsonByteWriter<S> jsonByteWriter;
   private final boolean prettyPrint;
   private final List<RandomGenerator> randomGenerators;
   private final int maxDepth;
   private final ValueSerializer<T> valueSerializer;

   public JsonSerializer<S, T> getJsonSerializer() {
      return this.jsonSerializer;
   }

   public List<RandomGenerator> getRandomGenerators() {
      return this.randomGenerators;
   }

   JsonDelimiterCodecFactory(
      ObjectSerializer akN,
      List list,
      ValueSerializer akF,
      JsonSerializer aly,
      JsonByteWriter alB,
      boolean boolean6,
      boolean boolean7,
      int integer,
      Random random,
      PacketHandlerHolder alr
   ) {
      this(akN, list, akF, aly, alB, boolean6, boolean7, integer, random);
   }

   public ObjectSerializer<T> getObjectSerializer() {
      return this.objectSerializer;
   }

   public boolean includesTypeInfo() {
      return this.includeTypeInfo;
   }

   public Random getRandom() {
      return this.random;
   }

   public ValueSerializer<T> getValueSerializer() {
      return this.valueSerializer;
   }

   public static void setFactoryAvailable(boolean boolean1) {
      factoryAvailable = boolean1;
   }

   public static boolean isSupported() {
      return true;
   }

   private JsonDelimiterCodecFactory(
      ObjectSerializer<T> akN,
      List<RandomGenerator> list,
      ValueSerializer<T> akF,
      JsonSerializer<S, T> aly,
      JsonByteWriter<S> alB,
      boolean boolean6,
      boolean boolean7,
      int integer,
      Random random
   ) {
      this.objectSerializer = akN;
      this.randomGenerators = list;
      this.valueSerializer = akF;
      this.jsonSerializer = aly;
      this.jsonByteWriter = alB;
      this.prettyPrint = boolean6;
      this.includeTypeInfo = boolean7;
      this.maxDepth = integer;
      this.random = random;
   }

   public static final <S extends JsonDelimiterSymbols, T> JsonDelimiterCodecBuilder<S, T> newBuilder() {
      return new JsonDelimiterCodecBuilder<>();
   }

   public boolean isPrettyPrint() {
      return this.prettyPrint;
   }

   public JsonByteWriter<S> getJsonByteWriter() {
      return this.jsonByteWriter;
   }

   public int getMaxDepth() {
      return this.maxDepth;
   }

   public static boolean checkRandomGenerators() {
      return factoryAvailable;
   }
}
