package xyz.vladymyr.velix.crypto.json;

import java.util.ArrayList;
import java.util.List;
import xyz.vladymyr.velix.crypto.serialize.CompoundDelimiterSymbols;
import xyz.vladymyr.velix.util.JsonParseNode;
import xyz.vladymyr.velix.util.RandomGenerator;
import xyz.vladymyr.velix.util.json.JsonByteWriter;
import xyz.vladymyr.velix.util.random.MappedByteRandomGenerator;

public final class JsonDelimiterByteWriter implements JsonByteWriter<CompoundDelimiterSymbols> {
   public static int getVersion() {
      return 8;
   }

   public byte[] writeDelimiterBytes(CompoundDelimiterSymbols akR, boolean boolean2) {
      ArrayList var4 = new ArrayList();
      List var5 = akR.getDelimiters();
      JsonParseNode var7 = akR.getSymbols();
      JsonParseNode var8 = null;
      byte var10 = 0;
      getVersion();
      byte var11 = 0;
      byte var12 = 0;
      int var13 = 0;
      int var14 = var5.size();

      while (true) {
         label77: {
            if (var13 < var14) {
               RandomGenerator var15 = (RandomGenerator)var5.get(var13);
               int var16 = var15.nextInt();
               switch (var16) {
                  case -1:
                     break;
                  case 0:
                     if (var10 != 0) {
                        if (boolean2) {
                           var11 = (byte)(var7.isTerminal() ? var11 + var10 : var11 - var10);
                        } else {
                           var11 -= var10;
                        }

                        var10 = 0;
                     }

                     var4.add(var11);
                     var12 = var11;
                     var11 = 0;
                     var8 = var7;
                     var7 = var7.getParent();
                     break label77;
                  case 1:
                     List var6 = var7.getElements();
                     boolean var9 = var7.isTerminal();
                     int var17 = var6.size();
                     if (var9) {
                        int var26 = var17 - 1;

                        while (true) {
                           if (var26 < 0) {
                              break label77;
                           }

                           var11 = ((RandomGenerator)var6.get(var26)).computeByte(var11, var12);
                           var26--;
                        }
                     } else {
                        int var27 = 0;

                        while (true) {
                           if (var27 >= var17) {
                              break label77;
                           }

                           var11 = ((RandomGenerator)var6.get(var27)).computeByte(var11, var12);
                           var27++;
                        }
                     }
                  case 2:
                     MappedByteRandomGenerator var18 = (MappedByteRandomGenerator)var15;
                     int[] var19 = var18.getByteMappings();
                     List var20 = var8.getElements();
                     int var21 = 0;
                     int var22 = var19.length;

                     while (true) {
                        if (var21 >= var22) {
                           break label77;
                        }

                        var10 += ((RandomGenerator)var20.get(var19[var21])).computeByte((byte)1, (byte)0);
                        var21++;
                     }
                  default:
                     throw new IllegalStateException("Unexpected value: " + var16);
               }
            }

            byte[] var23 = new byte[var4.size()];
            var14 = 0;

            for (int var25 = var4.size(); var14 < var25; var14++) {
               var23[var14] = (Byte)var4.get(var14);
            }

            return var23;
         }

         var13++;
      }
   }
}
