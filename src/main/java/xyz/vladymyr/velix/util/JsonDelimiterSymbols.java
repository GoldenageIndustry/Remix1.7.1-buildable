package xyz.vladymyr.velix.util;

import java.util.List;
import xyz.vladymyr.velix.crypto.serialize.EmptyDelimiterSymbols;

public interface JsonDelimiterSymbols {
   char DOT = '.';
   char SEMICOLON = ';';
   char EQUALS = '=';
   char DOUBLE_QUOTE = '"';
   char SINGLE_QUOTE = '\'';
   char HASH = '#';
   char OPEN_PAREN = '(';
   char UNDERSCORE = '_';
   char CLOSE_PAREN = ')';
   JsonDelimiterSymbols INSTANCE = new EmptyDelimiterSymbols();
   char COLON = ':';

   JsonParseNode getSymbols();

   default char getDelimiter(boolean boolean1, boolean boolean2) {
      JsonParseNode.isParsed();
      char var4 = '\u0000';
      if (boolean2 && boolean1) {
         var4 = '"';
      } else if (!boolean2 && boolean1) {
         var4 = ':';
      } else if (boolean2) {
         var4 = '.';
      } else {
         var4 = '\'';
      }

      return var4;
   }

   String getDelimiterName(boolean var1);

   List<RandomGenerator> getDelimiters();
}
