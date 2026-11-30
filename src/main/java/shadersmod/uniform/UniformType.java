package shadersmod.uniform;

import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.IExpressionBool;
import net.optifine.entity.model.anim.IExpressionFloat;
import shadersmod.uniform.ShaderUniformBase;
import shadersmod.uniform.ShaderUniformFloat;
import shadersmod.uniform.ShaderUniformInt;

public enum UniformType {
   BOOL,
   INT,
   FLOAT;

   public ShaderUniformBase makeShaderUniform(String s) {
      switch(this) {
      case BOOL:
         return new ShaderUniformInt(s);
      case INT:
         return new ShaderUniformInt(s);
      case FLOAT:
         return new ShaderUniformFloat(s);
      default:
         throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   public void updateUniform(IExpression iexpression, ShaderUniformBase shaderuniformbase) {
      switch(this) {
      case BOOL:
         this.updateUniformBool((IExpressionBool)iexpression, (ShaderUniformInt)shaderuniformbase);
         return;
      case INT:
         this.updateUniformInt((IExpressionFloat)iexpression, (ShaderUniformInt)shaderuniformbase);
         return;
      case FLOAT:
         this.updateUniformFloat((IExpressionFloat)iexpression, (ShaderUniformFloat)shaderuniformbase);
         return;
      default:
         throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   private void updateUniformBool(IExpressionBool iexpressionbool, ShaderUniformInt shaderuniformint) {
      boolean flag = iexpressionbool.eval();
      int i = flag?1:0;
      shaderuniformint.setValue(i);
   }

   private void updateUniformInt(IExpressionFloat iexpressionfloat, ShaderUniformInt shaderuniformint) {
      int i = (int)iexpressionfloat.eval();
      shaderuniformint.setValue(i);
   }

   private void updateUniformFloat(IExpressionFloat iexpressionfloat, ShaderUniformFloat shaderuniformfloat) {
      float f = iexpressionfloat.eval();
      shaderuniformfloat.setValue(f);
   }

   public boolean matchesExpressionType(ExpressionType expressiontype) {
      switch(this) {
      case BOOL:
         return expressiontype == ExpressionType.BOOL;
      case INT:
         return expressiontype == ExpressionType.FLOAT;
      case FLOAT:
         return expressiontype == ExpressionType.FLOAT;
      default:
         throw new RuntimeException("Unknown uniform type: " + this);
      }
   }

   public static UniformType parse(String s) {
      UniformType[] auniformtype = values();

      for(int i = 0; i < auniformtype.length; ++i) {
         UniformType uniformtype = auniformtype[i];
         if(uniformtype.name().toLowerCase().equals(s)) {
            return uniformtype;
         }
      }

      return null;
   }
}
