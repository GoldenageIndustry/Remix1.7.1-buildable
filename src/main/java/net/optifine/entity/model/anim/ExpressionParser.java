package net.optifine.entity.model.anim;

import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.optifine.entity.model.anim.ConstantFloat;
import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.FunctionBool;
import net.optifine.entity.model.anim.FunctionFloat;
import net.optifine.entity.model.anim.FunctionType;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.IExpressionBool;
import net.optifine.entity.model.anim.IExpressionFloat;
import net.optifine.entity.model.anim.IExpressionResolver;
import net.optifine.entity.model.anim.ParseException;
import net.optifine.entity.model.anim.Token;
import net.optifine.entity.model.anim.TokenParser;
import net.optifine.entity.model.anim.TokenType;
import optifine.Config;

public class ExpressionParser {
   private IExpressionResolver expressionResolver;

   public ExpressionParser(IExpressionResolver iexpressionresolver) {
      this.expressionResolver = iexpressionresolver;
   }

   public IExpressionFloat parseFloat(String s) throws ParseException {
      IExpression iexpression = this.parse(s);
      if(!(iexpression instanceof IExpressionFloat)) {
         throw new ParseException("Not a float expression: " + iexpression.getExpressionType());
      } else {
         return (IExpressionFloat)iexpression;
      }
   }

   public IExpressionBool parseBool(String s) throws ParseException {
      IExpression iexpression = this.parse(s);
      if(!(iexpression instanceof IExpressionBool)) {
         throw new ParseException("Not a boolean expression: " + iexpression.getExpressionType());
      } else {
         return (IExpressionBool)iexpression;
      }
   }

   public IExpression parse(String s) throws ParseException {
      try {
         Token[] atoken = TokenParser.parse(s);
         if(atoken == null) {
            return null;
         } else {
            ArrayDeque arraydeque = new ArrayDeque(Arrays.asList(atoken));
            return this.parseInfix(arraydeque);
         }
      } catch (IOException ioexception) {
         throw new ParseException(ioexception.getMessage(), ioexception);
      }
   }

   private IExpression parseInfix(Deque<Token> deque) throws ParseException {
      if(deque.isEmpty()) {
         return null;
      } else {
         LinkedList linkedlist = new LinkedList();
         LinkedList linkedlist1 = new LinkedList();
         IExpression iexpression = this.parseExpression(deque);
         checkNull(iexpression, "Missing expression");
         linkedlist.add(iexpression);

         while(true) {
            Token token = (Token)deque.poll();
            if(token == null) {
               return this.makeInfix(linkedlist, linkedlist1);
            }

            if(token.getType() != TokenType.OPERATOR) {
               throw new ParseException("Invalid operator: " + token);
            }

            IExpression iexpression1 = this.parseExpression(deque);
            checkNull(iexpression1, "Missing expression");
            linkedlist1.add(token);
            linkedlist.add(iexpression1);
         }
      }
   }

   private IExpression makeInfix(List<IExpression> list, List<Token> list1) throws ParseException {
      LinkedList linkedlist = new LinkedList();

      for(Token token : list1) {
         FunctionType functiontype = FunctionType.parse(token.getText());
         checkNull(functiontype, "Invalid operator: " + token);
         linkedlist.add(functiontype);
      }

      return this.makeInfixFunc(list, linkedlist);
   }

   private IExpression makeInfixFunc(List<IExpression> list, List<FunctionType> list1) throws ParseException {
      if(list.size() != list1.size() + 1) {
         throw new ParseException("Invalid infix expression, expressions: " + list.size() + ", operators: " + list1.size());
      } else if(list.size() == 1) {
         return (IExpression)list.get(0);
      } else {
         int i = Integer.MAX_VALUE;
         int j = Integer.MIN_VALUE;

         for(FunctionType functiontype : list1) {
            i = Math.min(functiontype.getPrecedence(), i);
            j = Math.max(functiontype.getPrecedence(), j);
         }

         if(j >= i && j - i <= 10) {
            for(int k = j; k >= i; --k) {
               this.mergeOperators(list, list1, k);
            }

            if(list.size() == 1 && list1.size() == 0) {
               return (IExpression)list.get(0);
            } else {
               throw new ParseException("Error merging operators, expressions: " + list.size() + ", operators: " + list1.size());
            }
         } else {
            throw new ParseException("Invalid infix precedence, min: " + i + ", max: " + j);
         }
      }
   }

   private void mergeOperators(List<IExpression> list, List<FunctionType> list1, int i) throws ParseException {
      for(int j = 0; j < list1.size(); ++j) {
         FunctionType functiontype = (FunctionType)list1.get(j);
         if(functiontype.getPrecedence() == i) {
            list1.remove(j);
            IExpression iexpression = (IExpression)list.remove(j);
            IExpression iexpression1 = (IExpression)list.remove(j);
            IExpression iexpression2 = makeFunction(functiontype, new IExpression[]{iexpression, iexpression1});
            list.add(j, iexpression2);
            --j;
         }
      }

   }

   private IExpression parseExpression(Deque<Token> deque) throws ParseException {
      Token token = (Token)deque.poll();
      checkNull(token, "Missing expression");
      switch(token.getType()) {
      case NUMBER:
         return makeConstantFloat(token);
      case IDENTIFIER:
         FunctionType functiontype = this.getFunctionType(token, deque);
         if(functiontype != null) {
            return this.makeFunction(functiontype, deque);
         }

         return this.makeVariable(token);
      case BRACKET_OPEN:
         return this.makeBracketed(token, deque);
      case OPERATOR:
         FunctionType functiontype1 = FunctionType.parse(token.getText());
         checkNull(functiontype1, "Invalid operator: " + token);
         if(functiontype1 == FunctionType.PLUS) {
            return this.parseExpression(deque);
         } else if(functiontype1 == FunctionType.MINUS) {
            IExpression iexpression1 = this.parseExpression(deque);
            return makeFunction(FunctionType.NEG, new IExpression[]{iexpression1});
         } else if(functiontype1 == FunctionType.NOT) {
            IExpression iexpression = this.parseExpression(deque);
            return makeFunction(FunctionType.NOT, new IExpression[]{iexpression});
         }
      default:
         throw new ParseException("Invalid expression: " + token);
      }
   }

   private static IExpression makeConstantFloat(Token token) throws ParseException {
      float f = Config.parseFloat(token.getText(), Float.NaN);
      if(f == Float.NaN) {
         throw new ParseException("Invalid float value: " + token);
      } else {
         return new ConstantFloat(f);
      }
   }

   private FunctionType getFunctionType(Token token, Deque<Token> deque) throws ParseException {
      Token token1 = (Token)deque.peek();
      if(token1 != null && token1.getType() == TokenType.BRACKET_OPEN) {
         FunctionType functiontype1 = FunctionType.parse(token.getText());
         checkNull(functiontype1, "Unknown function: " + token);
         return functiontype1;
      } else {
         FunctionType functiontype = FunctionType.parse(token.getText());
         if(functiontype == null) {
            return null;
         } else if(functiontype.getParameterCount(new IExpression[0]) > 0) {
            throw new ParseException("Missing arguments: " + functiontype);
         } else {
            return functiontype;
         }
      }
   }

   private IExpression makeFunction(FunctionType functiontype, Deque<Token> deque) throws ParseException {
      if(functiontype.getParameterCount(new IExpression[0]) == 0) {
         return makeFunction(functiontype, new IExpression[0]);
      } else {
         Token token = (Token)deque.poll();
         Deque deque1 = getGroup(deque, TokenType.BRACKET_CLOSE, true);
         IExpression[] aiexpression = this.parseExpressions(deque1);
         return makeFunction(functiontype, aiexpression);
      }
   }

   private IExpression[] parseExpressions(Deque<Token> deque) throws ParseException {
      ArrayList arraylist = new ArrayList();

      while(true) {
         Deque deque1 = getGroup(deque, TokenType.COMMA, false);
         IExpression iexpression = this.parseInfix(deque1);
         if(iexpression == null) {
            IExpression[] aiexpression = (IExpression[])((IExpression[])arraylist.toArray(new IExpression[arraylist.size()]));
            return aiexpression;
         }

         arraylist.add(iexpression);
      }
   }

   private static IExpression makeFunction(FunctionType functiontype, IExpression[] aiexpression) throws ParseException {
      ExpressionType[] aexpressiontype = functiontype.getParameterTypes(aiexpression);
      if(aiexpression.length != aexpressiontype.length) {
         throw new ParseException("Invalid number of arguments, function: \"" + functiontype.getName() + "\", count arguments: " + aiexpression.length + ", should be: " + aexpressiontype.length);
      } else {
         for(int i = 0; i < aiexpression.length; ++i) {
            IExpression iexpression = aiexpression[i];
            ExpressionType expressiontype = iexpression.getExpressionType();
            ExpressionType expressiontype1 = aexpressiontype[i];
            if(expressiontype != expressiontype1) {
               throw new ParseException("Invalid argument type, function: \"" + functiontype.getName() + "\", index: " + i + ", type: " + expressiontype + ", should be: " + expressiontype1);
            }
         }

         if(functiontype.getExpressionType() == ExpressionType.FLOAT) {
            return new FunctionFloat(functiontype, aiexpression);
         } else if(functiontype.getExpressionType() == ExpressionType.BOOL) {
            return new FunctionBool(functiontype, aiexpression);
         } else {
            throw new ParseException("Unknown function type: " + functiontype.getExpressionType() + ", function: " + functiontype.getName());
         }
      }
   }

   private IExpression makeVariable(Token token) throws ParseException {
      if(this.expressionResolver == null) {
         throw new ParseException("Model variable not found: " + token);
      } else {
         IExpression iexpression = this.expressionResolver.getExpression(token.getText());
         if(iexpression == null) {
            throw new ParseException("Model variable not found: " + token);
         } else {
            return iexpression;
         }
      }
   }

   private IExpression makeBracketed(Token var1, Deque<Token> deque) throws ParseException {
      Deque deque1 = getGroup(deque, TokenType.BRACKET_CLOSE, true);
      return this.parseInfix(deque1);
   }

   private static Deque<Token> getGroup(Deque<Token> deque, TokenType tokentype, boolean flag) throws ParseException {
      ArrayDeque arraydeque = new ArrayDeque();
      int i = 0;
      Iterator iterator = deque.iterator();

      while(iterator.hasNext()) {
         Token token = (Token)iterator.next();
         iterator.remove();
         if(i == 0 && token.getType() == tokentype) {
            return arraydeque;
         }

         arraydeque.add(token);
         if(token.getType() == TokenType.BRACKET_OPEN) {
            ++i;
         }

         if(token.getType() == TokenType.BRACKET_CLOSE) {
            --i;
         }
      }

      if(flag) {
         throw new ParseException("Missing end token: " + tokentype);
      } else {
         return arraydeque;
      }
   }

   private static void checkNull(Object object, String s) throws ParseException {
      if(object == null) {
         throw new ParseException(s);
      }
   }
}
