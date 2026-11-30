package me.remix.command;

import io.netty.buffer.Unpooled;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.play.client.C17PacketCustomPayload;

public final class AuthmeCommand extends AbstractCommand {
   private static Boolean executeAuthme(String[] arr) {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      DataOutputStream var2 = new DataOutputStream(var1);

      try {
         var2.writeUTF("AutoLogin");
         var2.writeUTF(mc.getSession().getUsername());
      } catch (IOException var4) {
         return false;
      }

      PacketBuffer var3 = new PacketBuffer(Unpooled.buffer());
      var3.writeBytes(var1.toByteArray());
      mc.thePlayer.sendQueue.addToSendQueueSilent(new C17PacketCustomPayload("BAuthMeBridge", var3));
      CommandManager.logError("Done!");
      return true;
   }

   @Override
   public String getCommandName() {
      return "authme";
   }

   public AuthmeCommand() {
      super("Authme", new String[]{"AuthMe", "am"});
      this.addSubcommand(Command.create(1, AuthmeCommand::executeAuthme));
   }
}
