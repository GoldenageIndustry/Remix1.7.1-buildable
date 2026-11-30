package net.optifine.entity.model.anim;

import net.optifine.entity.model.anim.TokenType;

public class Token {
   private TokenType type;
   private String text;

   public Token(TokenType tokentype, String s) {
      this.type = tokentype;
      this.text = s;
   }

   public TokenType getType() {
      return this.type;
   }

   public String getText() {
      return this.text;
   }

   public String toString() {
      return this.text;
   }
}
