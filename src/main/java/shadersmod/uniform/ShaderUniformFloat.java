package shadersmod.uniform;

import org.lwjgl.opengl.ARBShaderObjects;
import shadersmod.client.Shaders;
import shadersmod.uniform.ShaderUniformBase;

public class ShaderUniformFloat extends ShaderUniformBase {
   private float value = -1.0F;

   public ShaderUniformFloat(String s) {
      super(s);
   }

   protected void onProgramChanged() {
      this.value = -1.0F;
   }

   public void setValue(float f) {
      if(this.getLocation() >= 0) {
         if(this.value != f) {
            ARBShaderObjects.glUniform1fARB(this.getLocation(), f);
            Shaders.checkGLError(this.getName());
            this.value = f;
         }
      }
   }

   public float getValue() {
      return this.value;
   }
}
