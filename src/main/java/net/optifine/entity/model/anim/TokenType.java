package net.optifine.entity.model.anim;

public enum TokenType {
   IDENTIFIER("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789_:."),
   NUMBER("0123456789", "0123456789."),
   OPERATOR("+-*/%!&|<>=", "&|="),
   COMMA(","),
   BRACKET_OPEN("("),
   BRACKET_CLOSE(")");

   private String charsFirst;
   private String charsNext;
   public static final TokenType[] VALUES = values();

   private TokenType(String s1) {
      this(s1, "");
   }

   private TokenType(String s1, String s2) {
      this.charsFirst = s1;
      this.charsNext = s2;
   }

   public String getCharsFirst() {
      return this.charsFirst;
   }

   public String getCharsNext() {
      return this.charsNext;
   }

   public static TokenType getTypeByFirstChar(char c0) {
      for(int i = 0; i < VALUES.length; ++i) {
         TokenType tokentype = VALUES[i];
         if(tokentype.getCharsFirst().indexOf(c0) >= 0) {
            return tokentype;
         }
      }

      return null;
   }

   public boolean hasCharNext(char c0) {
      return this.charsNext.indexOf(c0) >= 0;
   }

   private static class Const {
      static final String ALPHAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
      static final String DIGITS = "0123456789";
   }
}
