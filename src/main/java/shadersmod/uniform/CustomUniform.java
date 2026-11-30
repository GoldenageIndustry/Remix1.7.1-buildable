package shadersmod.uniform;

import net.optifine.entity.model.anim.IExpression;
import shadersmod.uniform.ShaderUniformBase;
import shadersmod.uniform.UniformType;

public class CustomUniform {
   private String name;
   private UniformType type;
   private IExpression expression;
   private ShaderUniformBase shaderUniform;

   public CustomUniform(String s, UniformType uniformtype, IExpression iexpression) {
      this.name = s;
      this.type = uniformtype;
      this.expression = iexpression;
      this.shaderUniform = uniformtype.makeShaderUniform(s);
   }

   public void setProgram(int i) {
      this.shaderUniform.setProgram(i);
   }

   public void update() {
      this.type.updateUniform(this.expression, this.shaderUniform);
   }

   public String getName() {
      return this.name;
   }

   public UniformType getType() {
      return this.type;
   }

   public IExpression getExpression() {
      return this.expression;
   }

   public ShaderUniformBase getShaderUniform() {
      return this.shaderUniform;
   }
}
