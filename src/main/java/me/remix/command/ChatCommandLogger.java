package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import me.remix.client.RemixClientBootstrap;
import net.minecraft.util.ChatComponentText;
import xyz.vladymyr.velix.util.Logger;

public final class ChatCommandLogger implements Logger {
   @Override
   public void logWarn(String string, Object... arr) {
   }

   @Override
   public void logInfo(String string, Object... arr) {
      AbstractCommand.getRequiredArgumentCount();
      IMinecraftCommand.mc
         .thePlayer
         .addChatMessage(new ChatComponentText("[" + RemixClientBootstrap.DECRYPTED_CLIENT_NAME + ChatFormatting.RESET + "] " + string));
   }

   @Override
   public void logError(String string, Object... arr) {
      if (IMinecraftCommand.mc.thePlayer != null) {
         IMinecraftCommand.mc
            .thePlayer
            .addChatMessage(
               new ChatComponentText(
                  ChatFormatting.DARK_GRAY
                     + "["
                     + ChatFormatting.GREEN
                     + RemixClientBootstrap.DECRYPTED_CLIENT_NAME
                     + ChatFormatting.RESET
                     + ChatFormatting.DARK_GRAY
                     + "] "
                     + ChatFormatting.WHITE
                     + string
               )
            );
      }
   }
}
