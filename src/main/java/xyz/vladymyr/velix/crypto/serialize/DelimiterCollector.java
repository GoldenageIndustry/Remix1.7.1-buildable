package xyz.vladymyr.velix.crypto.serialize;

import java.util.List;
import java.util.Random;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.ObjectSerializer;
import xyz.vladymyr.velix.util.RandomGenerator;

public interface DelimiterCollector<S extends JsonDelimiterSymbols, T> {
   void reset();

   int getMaxDepth();

   List<RandomGenerator> getRandomGenerators();

   ObjectSerializer<T> getObjectSerializer();

   S addDelimiter(T var1);

   Random getRandom();

   boolean includesClassName();
}
