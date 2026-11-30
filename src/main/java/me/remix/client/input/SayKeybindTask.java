package me.remix.client.input;

import me.remix.input.ModuleToggleKeybindTask;
import me.remix.util.InputButtonType;
import net.minecraft.client.Minecraft;
import xyz.vladymyr.velix.security.input.InputBinding;
import xyz.vladymyr.velix.security.input.PredicateKeybindAction;

public class SayKeybindTask extends InputBinding<String> {
   private static void sendChatMessage(String string) {
      Minecraft.getMinecraft().thePlayer.sendChatMessage(string);
   }

   private static boolean canSendChatMessage(String string, Integer integer) {
      return string != null && !string.isEmpty() && Minecraft.getMinecraft().thePlayer != null;
   }

   public SayKeybindTask(String string, InputButtonType co) {
      super(new PredicateKeybindAction<>("say_task", string, SayKeybindTask::canSendChatMessage, SayKeybindTask::sendChatMessage), co);
      ModuleToggleKeybindTask.getPressedKeyCodes();
   }
}
