package me.remix.input;

import me.remix.module.ToggleableModule;
import me.remix.util.InputButtonType;
import xyz.vladymyr.velix.security.input.InputBinding;
import xyz.vladymyr.velix.security.input.PredicateKeybindAction;

public final class ModuleToggleKeybindTask extends InputBinding<ToggleableModule> {
   private static int[] pressedKeyCodes;

   public ModuleToggleKeybindTask(ToggleableModule c, InputButtonType co) {
      super(new PredicateKeybindAction<>("toggle_task", c, ModuleToggleKeybindTask::matchesModuleKeybind, ToggleableModule::toggle), co);
      getPressedKeyCodes();
   }

   private static boolean matchesModuleKeybind(ToggleableModule c, Integer integer) {
      return c != null && c.getKeyCode() != 0 && integer != 0 && integer == c.getKeyCode();
   }

   public static void setPressedKeyCodes(int[] arr) {
      pressedKeyCodes = arr;
   }

   public static int[] getPressedKeyCodes() {
      return pressedKeyCodes;
   }
}
