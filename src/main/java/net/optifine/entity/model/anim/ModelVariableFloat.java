package net.optifine.entity.model.anim;

import net.minecraft.client.model.ModelRenderer;
import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.IExpressionFloat;
import net.optifine.entity.model.anim.ModelVariableType;

public class ModelVariableFloat implements IExpressionFloat {
   private String name;
   private ModelRenderer modelRenderer;
   private ModelVariableType enumModelVariable;

   public ModelVariableFloat(String s, ModelRenderer modelrenderer, ModelVariableType modelvariabletype) {
      this.name = s;
      this.modelRenderer = modelrenderer;
      this.enumModelVariable = modelvariabletype;
   }

   public ExpressionType getExpressionType() {
      return ExpressionType.FLOAT;
   }

   public float eval() {
      return this.getValue();
   }

   public float getValue() {
      return this.enumModelVariable.getFloat(this.modelRenderer);
   }

   public void setValue(float f) {
      this.enumModelVariable.setFloat(this.modelRenderer, f);
   }

   public String toString() {
      return this.name;
   }
}
