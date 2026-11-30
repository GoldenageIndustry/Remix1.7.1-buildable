package shadersmod.client;

import shadersmod.client.ShaderOption;

public class ScreenShaderOptions {
   private String name;
   private ShaderOption[] shaderOptions;
   private int columns;

   public ScreenShaderOptions(String s, ShaderOption[] ashaderoption, int i) {
      this.name = s;
      this.shaderOptions = ashaderoption;
      this.columns = i;
   }

   public String getName() {
      return this.name;
   }

   public ShaderOption[] getShaderOptions() {
      return this.shaderOptions;
   }

   public int getColumns() {
      return this.columns;
   }
}
