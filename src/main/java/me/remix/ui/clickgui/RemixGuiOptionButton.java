package me.remix.ui.clickgui;

import net.minecraft.client.gui.GuiOptionButton;
import net.minecraft.client.settings.GameSettings.Options;
import optifine.IOptionControl;

public class RemixGuiOptionButton extends GuiOptionButton implements IOptionControl {
   private Options option = null;

   @Override
   public Options getOption() {
      return this.option;
   }

   public RemixGuiOptionButton(int integer1, int integer2, int integer3, Options bu, String string) {
      super(integer1, integer2, integer3, bu, string);
      this.option = bu;
   }
}
