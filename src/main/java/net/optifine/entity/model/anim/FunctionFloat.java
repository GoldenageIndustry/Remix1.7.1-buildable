package net.optifine.entity.model.anim;

import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.FunctionType;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.IExpressionFloat;

public class FunctionFloat implements IExpressionFloat {
   private FunctionType type;
   private IExpression[] arguments;

   public FunctionFloat(FunctionType functiontype, IExpression[] aiexpression) {
      this.type = functiontype;
      this.arguments = aiexpression;
   }

   public float eval() {
      return this.type.evalFloat(this.arguments);
   }

   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   public String toString() {
      return "" + this.type + "()";
   }
}
