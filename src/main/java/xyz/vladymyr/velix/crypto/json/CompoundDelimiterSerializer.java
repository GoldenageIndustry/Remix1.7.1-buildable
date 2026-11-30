package xyz.vladymyr.velix.crypto.json;

import java.util.ArrayList;
import java.util.Collections;
import xyz.vladymyr.velix.crypto.serialize.CompoundDelimiterSymbols;
import xyz.vladymyr.velix.util.AbstractRandomGenerator;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.JsonParseNode;
import xyz.vladymyr.velix.util.json.JsonSerializer;
import xyz.vladymyr.velix.util.random.MappedByteRandomGenerator;
import xyz.vladymyr.velix.util.random.ParityRandomGenerator;
import xyz.vladymyr.velix.util.random.UnsupportedRandomGenerator;

public final class CompoundDelimiterSerializer implements JsonSerializer<CompoundDelimiterSymbols, String> {
   public CompoundDelimiterSymbols serializeDelimiters(String string, boolean boolean2, boolean boolean3) {
      if (string != null && !string.isEmpty()) {
         int var5 = string.indexOf(61);
         if (var5 == -1) {
         }

         ArrayList var6 = new ArrayList();
         JsonParseNode var7 = null;
         ArrayList var8 = new ArrayList();
         boolean var9 = false;
         boolean var10 = false;
         JsonParseNode var11 = null;
         JsonParseNode var12 = null;
         AbstractRandomGenerator var13 = null;
         AbstractRandomGenerator var14 = null;
         char[] var15 = string.toCharArray();
         int var16 = 0;

         label158:
         for (int var17 = var15.length; var16 < var17; var16++) {
            char var18 = var15[var16];
            switch (var18) {
               case '"':
               case '\'':
               case '.':
               case ':':
                  int var37 = var18 != '"' && var18 != '.' ? 3 : 4;
                  boolean var38 = var18 == '"' || var18 == ':';
                  int var39 = 0;

                  while (true) {
                     var14 = new ParityRandomGenerator(var37, 0, var38);
                     var14.copyState(var13);
                     if (var13 != null) {
                        var13.applyState(var14);
                     }

                     var13 = var14;
                     var8.add(var14);
                     if (boolean3) {
                        int var30 = var16 + 1;
                        if (var30 < var17 && var39 == 0) {
                           StringBuilder var31 = new StringBuilder();

                           for (char var32 = var15[var30]; Character.isDigit(var32); var32 = var15[++var30]) {
                              var31.append(var32);
                           }

                           String var33 = var31.toString();
                           if (!var33.isEmpty()) {
                              var39 = Integer.parseInt(var31.toString()) + 1;
                           }
                        }

                        if (var39 != 0) {
                           var39--;
                        }
                     }

                     if (var39 <= 0) {
                        continue label158;
                     }
                  }
               case '#':
                  int var19 = -1;
                  int var20 = -1;

                  for (int var21 = var16; var21 < var17; var21++) {
                     if (var15[var21] == '[') {
                        var19 = var21;
                     } else if (var19 != -1 && var15[var21] == ']') {
                        var20 = var21;
                        break;
                     }
                  }

                  int var36 = 2147483647;
                  int var22 = -1;
                  String var23 = string.substring(var19 + 1, var20);
                  String[] var24 = var23.split(",");
                  int var25 = var24.length;
                  int[] var26 = new int[var25];

                  try {
                     for (int var27 = 0; var27 < var25; var27++) {
                        String var28 = var24[var27].trim();
                        int var29 = Integer.parseInt(var28);
                        if (var36 == 2147483647) {
                           var36 = var29;
                        } else {
                           var36 = var22 - var29;
                        }

                        var22 = var29;
                        var26[var27] = var36 < 0 ? -var36 - 1 : var36;
                     }
                  } catch (NumberFormatException var34) {
                     var26 = new int[0];
                  }

                  var14 = new MappedByteRandomGenerator(var14, null, 2, 1, var26, var11);
                  if (var13 != null) {
                     var13.applyState(var14);
                  }

                  var13 = var14;
                  var6.add(var14);
               case '$':
               case '%':
               case '&':
               case '*':
               case '+':
               case ',':
               case '-':
               case '/':
               case '0':
               case '1':
               case '2':
               case '3':
               case '4':
               case '5':
               case '6':
               case '7':
               case '8':
               case '9':
               case '<':
               default:
                  break;
               case '(':
                  var14 = new UnsupportedRandomGenerator(var13, var14, 1, 1);
                  if (var13 != null) {
                     var13.applyState(var14);
                  }

                  var6.add(var14);
                  break;
               case ')':
                  var14 = new UnsupportedRandomGenerator(var14, null, 0, 0);
                  if (var13 != null) {
                     var13.applyState(var14);
                  }

                  var13 = var14;
                  if (boolean2) {
                     var10 = !var10;
                     if (var10) {
                        Collections.reverse(var8);
                     }
                  }

                  if (var9) {
                     var7 = new JsonParseNode(new ArrayList<>(var8), var10);
                     var11 = var7;
                     var9 = false;
                  } else {
                     var12 = new JsonParseNode(null, new ArrayList<>(var8), var10);
                     var11.setParent(var12);
                     var11 = var12;
                  }

                  var6.add(var14);
                  var8.clear();
                  break;
               case ';':
                  var14 = new UnsupportedRandomGenerator(var13, var14, -1, 0);
                  if (var13 != null) {
                     var13.applyState(var14);
                  }

                  var6.add(var14);
                  var8.clear();
                  break;
               case '=':
                  var9 = true;
            }
         }

         return new CompoundDelimiterSymbols(new ArrayList<>(var6), var7);
      } else {
         return (CompoundDelimiterSymbols)JsonDelimiterSymbols.INSTANCE;
      }
   }
}
