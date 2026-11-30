package net.optifine.entity.model.anim;

import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.IExpressionFloat;

public class ConstantFloat implements IExpressionFloat {
   private float value;

   public ConstantFloat(float f) {
      this.value = f;
   }

   public float eval() {
      return this.value;
   }

   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   public String toString() {
      return "" + this.value;
   }
}
