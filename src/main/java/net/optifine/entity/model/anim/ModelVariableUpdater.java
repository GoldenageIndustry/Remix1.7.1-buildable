package net.optifine.entity.model.anim;

import net.optifine.entity.model.anim.ExpressionParser;
import net.optifine.entity.model.anim.IExpressionFloat;
import net.optifine.entity.model.anim.IModelResolver;
import net.optifine.entity.model.anim.ModelVariableFloat;
import net.optifine.entity.model.anim.ParseException;
import optifine.Config;

public class ModelVariableUpdater {
   private String modelVariableName;
   private String expressionText;
   private ModelVariableFloat modelVariable;
   private IExpressionFloat expression;

   public boolean initialize(IModelResolver imodelresolver) {
      this.modelVariable = imodelresolver.getModelVariable(this.modelVariableName);
      if(this.modelVariable == null) {
         Config.warn("Model variable not found: " + this.modelVariableName);
         return false;
      } else {
         try {
            ExpressionParser expressionparser = new ExpressionParser(imodelresolver);
            this.expression = expressionparser.parseFloat(this.expressionText);
            return true;
         } catch (ParseException parseexception) {
            Config.warn("Error parsing expression: " + this.expressionText);
            Config.warn(parseexception.getClass().getName() + ": " + parseexception.getMessage());
            return false;
         }
      }
   }

   public ModelVariableUpdater(String s, String s1) {
      this.modelVariableName = s;
      this.expressionText = s1;
   }

   public void update() {
      float f = this.expression.eval();
      this.modelVariable.setValue(f);
   }
}
