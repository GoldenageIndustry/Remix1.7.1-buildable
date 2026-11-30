package xyz.vladymyr.velix.crypto.codec;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import xyz.vladymyr.velix.crypto.serialize.CompoundDelimiterSymbols;
import xyz.vladymyr.velix.util.JsonParseNode;
import xyz.vladymyr.velix.util.RandomGenerator;
import xyz.vladymyr.velix.util.json.AbstractDelimiterCollector;
import xyz.vladymyr.velix.util.json.JsonDelimiterCodecFactory;
import xyz.vladymyr.velix.util.random.MappedByteRandomGenerator;
import xyz.vladymyr.velix.util.random.UnsupportedRandomGenerator;

public final class CompoundDelimiterCollector<T> extends AbstractDelimiterCollector<CompoundDelimiterSymbols, T> {
   private final List<RandomGenerator> vl = new ArrayList<>();

   @Override
   public void reset() {
      this.vl.clear();
   }

   public CompoundDelimiterCollector(JsonDelimiterCodecFactory<CompoundDelimiterSymbols, T> alq) {
      super(alq);
   }

   public CompoundDelimiterSymbols encode(T object) {
      byte[] var3 = this.getObjectSerializer().serialize(object);
      Random var4 = this.getRandom();
      boolean var5 = this.includesClassName();
      List var6 = this.getRandomGenerators();
      List var7 = this.vl;
      AbstractDelimiterCollector.getIgnoredFieldNames();
      ArrayList var8 = new ArrayList();
      boolean var9 = false;
      byte var11 = 0;
      byte var13 = 0;
      JsonParseNode var14 = null;
      JsonParseNode var15 = null;
      RandomGenerator var17 = null;
      RandomGenerator var18 = null;
      int var20 = 0;

      for (int var21 = var3.length; var20 < var21; var20++) {
         UnsupportedRandomGenerator var22 = new UnsupportedRandomGenerator(var18, var17, 1, 1);
         var18 = var22;
         var7.add(var22);
         byte var12 = var3[var20];
         if (var11 != 0) {
            if (var5) {
               var12 = (byte)(var9 ? var12 + var11 : var12 - var11);
            } else {
               var12 += var11;
            }

            var11 = 0;
         }

         while (var12 != 0) {
            int var10 = var4.nextInt(var6.size());
            RandomGenerator var30 = (RandomGenerator)var6.get(var10);
            Object[] var19 = var30.generate(var4, var12, var13);
            var17 = (RandomGenerator)var19[0];
            var17.copyState(var18);
            var18.applyState(var17);
            var12 = (Byte)var19[1];
            var13 = var12;
            var8.add(var17);
            var18 = var17;
            if (var12 == 0) {
               int var23 = var8.size();
               if (var5) {
                  var9 = !var9;
                  if (var9) {
                     Collections.reverse(var8);
                  }
               }

               if (var15 == null) {
                  var14 = new JsonParseNode(new ArrayList<>(var8), var9);
                  var15 = var14;
               } else {
                  JsonParseNode var16 = new JsonParseNode(null, new ArrayList<>(var8), var9);
                  var15.setParent(var16);
                  var15 = var16;
               }

               var18 = new UnsupportedRandomGenerator(var17, null, 0, 0);
               var7.add(var18);
               if (var20 == var21 - 1) {
                  var18 = new UnsupportedRandomGenerator(var18, null, -1, 0);
               } else {
                  int var24 = this.getMaxDepth();
                  int var25 = var24 == -1 ? var4.nextInt(var23) : var24;
                  int var26 = var23 < var25 ? var23 : var25;
                  int[] var27 = new int[var26];

                  for (int var28 = 0; var28 < var26; var28++) {
                     int var29 = var4.nextInt(var23);
                     var11 += ((RandomGenerator)var8.get(var29)).computeByte((byte)1, (byte)0);
                     var27[var28] = var29;
                  }

                  var18 = new MappedByteRandomGenerator(var18, null, 2, 1, var27, var15);
                  var13 = var12;
               }

               var7.add(var18);
               var8.clear();
            }
         }
      }

      return new CompoundDelimiterSymbols(new ArrayList<>(var7), var14);
   }

   public CompoundDelimiterSymbols addDelimiter(T object) {
      return this.encode(object);
   }
}
