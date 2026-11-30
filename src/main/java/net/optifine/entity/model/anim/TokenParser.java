package net.optifine.entity.model.anim;

import java.io.IOException;
import java.io.PushbackReader;
import java.io.StringReader;
import java.util.ArrayList;
import net.optifine.entity.model.anim.ParseException;
import net.optifine.entity.model.anim.Token;
import net.optifine.entity.model.anim.TokenType;

public class TokenParser {
   public static Token[] parse(String s) throws IOException, ParseException {
      StringReader stringreader = new StringReader(s);
      PushbackReader pushbackreader = new PushbackReader(stringreader);
      ArrayList arraylist = new ArrayList();

      while(true) {
         int i = pushbackreader.read();
         if(i < 0) {
            Token[] atoken = (Token[])((Token[])arraylist.toArray(new Token[arraylist.size()]));
            return atoken;
         }

         char c0 = (char)i;
         if(!Character.isWhitespace(c0)) {
            TokenType tokentype = TokenType.getTypeByFirstChar(c0);
            if(tokentype == null) {
               throw new ParseException("Invalid character: \'" + c0 + "\', in: " + s);
            }

            Token token = readToken(c0, tokentype, pushbackreader);
            arraylist.add(token);
         }
      }
   }

   private static Token readToken(char c0, TokenType tokentype, PushbackReader pushbackreader) throws IOException {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append(c0);

      while(true) {
         int i = pushbackreader.read();
         if(i < 0) {
            break;
         }

         char c1 = (char)i;
         if(!tokentype.hasCharNext(c1)) {
            pushbackreader.unread(c1);
            break;
         }

         stringbuffer.append(c1);
      }

      return new Token(tokentype, stringbuffer.toString());
   }
}
