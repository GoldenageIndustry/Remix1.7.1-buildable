package shadersmod.uniform;

import shadersmod.uniform.CustomUniform;

public class CustomUniforms {
   private CustomUniform[] uniforms;

   public CustomUniforms(CustomUniform[] acustomuniform) {
      this.uniforms = acustomuniform;
   }

   public void setProgram(int i) {
      for(int j = 0; j < this.uniforms.length; ++j) {
         CustomUniform customuniform = this.uniforms[j];
         customuniform.setProgram(i);
      }

   }

   public void update() {
      for(int i = 0; i < this.uniforms.length; ++i) {
         CustomUniform customuniform = this.uniforms[i];
         customuniform.update();
      }

   }
}
