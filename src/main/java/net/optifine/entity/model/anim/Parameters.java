package net.optifine.entity.model.anim;

import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.IParameters;

public class Parameters implements IParameters {
   private ExpressionType[] parameterTypes;

   public Parameters(ExpressionType[] aexpressiontype) {
      this.parameterTypes = aexpressiontype;
   }

   public ExpressionType[] getParameterTypes(IExpression[] var1) {
      return this.parameterTypes;
   }
}
