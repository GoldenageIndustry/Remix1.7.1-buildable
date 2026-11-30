package net.optifine.entity.model.anim;

import java.util.ArrayList;
import java.util.Arrays;
import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.IParameters;

public class ParametersVariable implements IParameters {
   private ExpressionType[] first;
   private ExpressionType[] repeat;
   private ExpressionType[] last;
   private int maxCount;
   private static final ExpressionType[] EMPTY = new ExpressionType[0];

   public ParametersVariable() {
      this((ExpressionType[])null, (ExpressionType[])null, (ExpressionType[])null);
   }

   public ParametersVariable(ExpressionType[] aexpressiontype, ExpressionType[] aexpressiontype1, ExpressionType[] aexpressiontype2) {
      this(aexpressiontype, aexpressiontype1, aexpressiontype2, Integer.MAX_VALUE);
   }

   public ParametersVariable(ExpressionType[] aexpressiontype, ExpressionType[] aexpressiontype1, ExpressionType[] aexpressiontype2, int i) {
      this.maxCount = Integer.MAX_VALUE;
      this.first = normalize(aexpressiontype);
      this.repeat = normalize(aexpressiontype1);
      this.last = normalize(aexpressiontype2);
      this.maxCount = i;
   }

   private static ExpressionType[] normalize(ExpressionType[] aexpressiontype) {
      return aexpressiontype == null?EMPTY:aexpressiontype;
   }

   public ExpressionType[] getFirst() {
      return this.first;
   }

   public ExpressionType[] getRepeat() {
      return this.repeat;
   }

   public ExpressionType[] getLast() {
      return this.last;
   }

   public int getCountRepeat() {
      return this.first == null?0:this.first.length;
   }

   public ExpressionType[] getParameterTypes(IExpression[] aiexpression) {
      int i = this.first.length + this.last.length;
      int j = aiexpression.length - i;
      int k = 0;

      for(int l = 0; l + this.repeat.length <= j && i + l + this.repeat.length <= this.maxCount; l += this.repeat.length) {
         ++k;
      }

      ArrayList arraylist = new ArrayList();
      arraylist.addAll(Arrays.asList(this.first));

      for(int i1 = 0; i1 < k; ++i1) {
         arraylist.addAll(Arrays.asList(this.repeat));
      }

      arraylist.addAll(Arrays.asList(this.last));
      ExpressionType[] aexpressiontype = (ExpressionType[])arraylist.toArray(new ExpressionType[arraylist.size()]);
      return aexpressiontype;
   }

   public ParametersVariable first(ExpressionType... aexpressiontype) {
      return new ParametersVariable(aexpressiontype, this.repeat, this.last);
   }

   public ParametersVariable repeat(ExpressionType... aexpressiontype) {
      return new ParametersVariable(this.first, aexpressiontype, this.last);
   }

   public ParametersVariable last(ExpressionType... aexpressiontype) {
      return new ParametersVariable(this.first, this.repeat, aexpressiontype);
   }

   public ParametersVariable maxCount(int i) {
      return new ParametersVariable(this.first, this.repeat, this.last, i);
   }
}
