package shadersmod.client;

import shadersmod.client.ShaderOption;
import shadersmod.client.Shaders;

public class ShaderOptionScreen extends ShaderOption {
   public ShaderOptionScreen(String s) {
      super(s, (String)null, (String)null, new String[0], (String)null, (String)null);
   }

   public String getNameText() {
      return Shaders.translate("screen." + this.getName(), this.getName());
   }

   public String getDescriptionText() {
      return Shaders.translate("screen." + this.getName() + ".comment", (String)null);
   }
}
