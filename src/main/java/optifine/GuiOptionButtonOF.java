package optifine;

import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.settings.GameSettings;
import optifine.IOptionControl;

public class GuiOptionButtonOF extends GuiOptionButton implements IOptionControl {
   private GameSettings.Options option = null;

   public GuiOptionButtonOF(int i, int j, int k, GameSettings.Options gamesettings$options, String s) {
      super(i, j, k, gamesettings$options, s);
      this.option = gamesettings$options;
   }

   public GameSettings.Options getOption() {
      return this.option;
   }
}
