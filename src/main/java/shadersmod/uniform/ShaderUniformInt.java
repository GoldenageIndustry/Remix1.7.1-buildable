package shadersmod.uniform;

import org.lwjgl.opengl.ARBShaderObjects;
import shadersmod.client.Shaders;
import shadersmod.uniform.ShaderUniformBase;

public class ShaderUniformInt extends ShaderUniformBase {
   private int value = -1;

   public ShaderUniformInt(String s) {
      super(s);
   }

   protected void onProgramChanged() {
      this.value = -1;
   }

   public void setValue(int i) {
      if(this.getLocation() >= 0) {
         if(this.value != i) {
            ARBShaderObjects.glUniform1iARB(this.getLocation(), i);
            Shaders.checkGLError(this.getName());
            this.value = i;
         }
      }
   }

   public int getValue() {
      return this.value;
   }
}
