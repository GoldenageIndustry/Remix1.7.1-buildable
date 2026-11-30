package shadersmod.uniform;

import org.lwjgl.opengl.ARBShaderObjects;

public abstract class ShaderUniformBase {
   private String name;
   private int program = -1;
   private int location = -1;

   public ShaderUniformBase(String s) {
      this.name = s;
   }

   public void setProgram(int i) {
      if(this.program != i) {
         this.program = i;
         this.location = ARBShaderObjects.glGetUniformLocationARB(i, (CharSequence)this.name);
         this.onProgramChanged();
      }
   }

   protected abstract void onProgramChanged();

   public String getName() {
      return this.name;
   }

   public int getProgram() {
      return this.program;
   }

   public int getLocation() {
      return this.location;
   }

   public boolean isDefined() {
      return this.location >= 0;
   }
}
