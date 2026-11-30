package xyz.vladymyr.velix.util.json;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import xyz.vladymyr.velix.crypto.serialize.ValueSerializer;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.ObjectSerializer;
import xyz.vladymyr.velix.util.RandomGenerator;

public class JsonDelimiterCodecBuilder<S extends JsonDelimiterSymbols, T> {
   private ObjectSerializer<T> objectSerializer;
   private JsonByteWriter<S> jsonByteWriter;
   private JsonSerializer<S, T> jsonSerializer = JsonSerializer.DEFAULT_INSTANCE;
   private boolean prettyPrint;
   private int maxDepth;
   private List<RandomGenerator> randomGenerators = new ArrayList<>();
   private Random random;
   private ValueSerializer<T> valueSerializer;
   private boolean includeTypeInfo;

   public JsonDelimiterCodecBuilder<S, T> prettyPrint() {
      this.includeTypeInfo = true;
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> maxDepth(int integer) {
      this.maxDepth = integer;
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> jsonByteWriter(JsonByteWriter<S> alB) {
      this.jsonByteWriter = alB;
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> includeTypeInfo() {
      this.maxDepth = -1;
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> jsonSerializer(JsonSerializer<S, T> aly) {
      this.jsonSerializer = aly;
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> random(Random random) {
      this.random = random;
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> objectSerializer(ObjectSerializer<T> akN) {
      this.objectSerializer = akN;
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> newInstance() {
      this.prettyPrint = true;
      return this;
   }

   public JsonDelimiterCodecFactory<S, T> build() {
      if (this.objectSerializer != null
         && !this.randomGenerators.isEmpty()
         && this.valueSerializer != null
         && this.jsonSerializer != null
         && this.jsonByteWriter != null
         && this.random != null) {
         return new JsonDelimiterCodecFactory<>(
            this.objectSerializer,
            this.randomGenerators,
            this.valueSerializer,
            this.jsonSerializer,
            this.jsonByteWriter,
            this.prettyPrint,
            this.includeTypeInfo,
            this.maxDepth,
            this.random,
            null
         );
      } else {
         throw new IllegalArgumentException();
      }
   }

   public JsonDelimiterCodecBuilder<S, T> valueSerializer(ValueSerializer<T> akF) {
      this.valueSerializer = akF;
      return this;
   }

   protected JsonDelimiterCodecBuilder() {
      this.maxDepth = -1;
   }

   public JsonDelimiterCodecBuilder<S, T> secureRandom() {
      this.random = new SecureRandom();
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> addRandomGenerator(RandomGenerator ala) {
      this.randomGenerators.add(ala);
      return this;
   }

   public JsonDelimiterCodecBuilder<S, T> addRandomGenerators(RandomGenerator... arr) {
      JsonDelimiterCodecFactory.checkRandomGenerators();
      this.randomGenerators.addAll(Arrays.asList(arr));
      return this;
   }
}
