package xyz.vladymyr.velix.crypto.serialize;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.JsonParseNode;
import xyz.vladymyr.velix.util.RandomGenerator;
import xyz.vladymyr.velix.util.random.MappedByteRandomGenerator;
import xyz.vladymyr.velix.util.random.ParityRandomGenerator;

public class CompoundDelimiterSymbols implements JsonDelimiterSymbols {
   private final List<RandomGenerator> delimiters;
   private final JsonParseNode parseNode;

   @Override
   public String getDelimiterName(boolean boolean1) {
      JsonParseNode.isParsed();
      StringBuilder var3 = new StringBuilder();
      List var4 = this.getDelimiters();
      if (var4.isEmpty()) {
         return var3.toString();
      }

      var3.append('=');
      int var5 = 0;
      boolean var6 = true;
      boolean var7 = false;
      boolean var8 = false;
      boolean var9 = false;
      boolean var10 = false;
      RandomGenerator var12 = (RandomGenerator)var4.get(0);

      while (var12 != null) {
         int var13 = var12.nextInt();
         RandomGenerator var14 = var12.invertGenerator();
         switch (var13) {
            case -1:
               var3.append(';');
               break;
            case 0:
               var3.append(')');
               var6 = true;
               break;
            case 1:
               var3.append('(');
               break;
            case 2:
               MappedByteRandomGenerator var15 = (MappedByteRandomGenerator)var12;
               var3.append('#');
               int var16 = -1;
               int[] var17 = var15.getByteMappings();
               int var18 = var17.length;
               int[] var19 = new int[var18];

               for (int var25 = 0; var25 < var18; var25++) {
                  int var26 = var17[var25];
                  if (var16 == -1) {
                     var16 = var26;
                  } else {
                     var16 -= var26;
                  }

                  var19[var25] = var16;
               }

               var3.append(Arrays.toString(var19));
               break;
            case 3:
            case 4:
               ParityRandomGenerator var11 = (ParityRandomGenerator)var12;
               var9 = var11.isActive();
               var7 = var13 == 4;
               boolean var20 = true;
               if (boolean1) {
                  if (var10 == var9 && var8 == var7 && !var6) {
                     if (!(var14 instanceof ParityRandomGenerator)) {
                        var20 = false;
                     }

                     if (!var20) {
                        if (++var5 != 0) {
                           var3.append(this.getDelimiter(var10, var8));
                           var3.append(var5);
                           var5 = 0;
                        }
                     }
                  } else {
                     if (var5 != 0) {
                        var3.append(this.getDelimiter(var10, var8));
                        var3.append(var5);
                        var5 = 0;
                     }

                     if (var14 instanceof ParityRandomGenerator) {
                        boolean var21 = var14.nextInt() == 4;
                        boolean var22 = ((ParityRandomGenerator)var14).isActive();
                        if (var22 == var9 && var21 == var7) {
                           var20 = false;
                        }
                     }

                     if (var20) {
                        var3.append(this.getDelimiter(var9, var7));
                     }
                  }
               } else {
                  var3.append(this.getDelimiter(var9, var7));
               }

               var6 = false;
               var10 = var9;
               var8 = var7;
            case 5:
            case 6:
         }

         var12 = var14;
      }

      return var3.toString();
   }

   public CompoundDelimiterSymbols(List<RandomGenerator> list, JsonParseNode akQ) {
      this.delimiters = list == null ? Collections.emptyList() : list;
      this.parseNode = akQ;
   }

   @Override
   public JsonParseNode getSymbols() {
      return this.parseNode;
   }

   @Override
   public List<RandomGenerator> getDelimiters() {
      return this.delimiters;
   }
}
