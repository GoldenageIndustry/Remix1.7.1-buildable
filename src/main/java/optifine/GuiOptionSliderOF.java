package optifine;

import net.minecraft.client.gui.GuiOptionSlider;
import net.minecraft.client.settings.GameSettings;
import optifine.IOptionControl;

public class GuiOptionSliderOF extends GuiOptionSlider implements IOptionControl {
   private GameSettings.Options option = null;

   public GuiOptionSliderOF(int i, int j, int k, GameSettings.Options gamesettings$options) {
      super(i, j, k, gamesettings$options);
      this.option = gamesettings$options;
   }

   public GameSettings.Options getOption() {
      return this.option;
   }
}
