package net.optifine.entity.model.anim;

import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.FunctionType;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.IExpressionBool;

public class FunctionBool implements IExpressionBool {
   private FunctionType type;
   private IExpression[] arguments;

   public FunctionBool(FunctionType functiontype, IExpression[] aiexpression) {
      this.type = functiontype;
      this.arguments = aiexpression;
   }

   public boolean eval() {
      return this.type.evalBool(this.arguments);
   }

   public ExpressionType getExpressionType() {
      return ExpressionType.BOOL;
   }

   public String toString() {
      return "" + this.type + "()";
   }
}
