package me.remix.command;

import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.network.packet.DirectionalPacketEntry;
import net.minecraft.network.Packet;
import net.minecraft.network.play.client.C01PacketChatMessage;
import xyz.vladymyr.velix.util.Logger;

public final class CommandPacketHandler extends AbstractCommandHandler {
   private final CommandManager commandManager;

   public CommandPacketHandler(CommandManager lPT5) {
      CommandResult.values();
      this.commandManager = lPT5;
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
   }

   @Override
   public Logger getCommandHandler() {
      return CommandManager.LOGGER;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacketSend(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection().equals(PacketDirection.SENT)) {
         Packet var2 = iq.getPacket();
         if (var2 instanceof C01PacketChatMessage) {
            C01PacketChatMessage var3 = (C01PacketChatMessage)var2;
            CommandResult var4 = this.create(var3.getMessage());
            boolean var5 = var4 == CommandResult.EXECUTED_CORRECTLY;
            if (var4.isSuccess()) {
               if (!var5) {
                  this.getCommandHandler().logError(var4.getMessage());
               }

               iq.toggle();
            }
         }
      }
   }

   @Override
   public ICommandHandler getCommandResult() {
      return this.commandManager.getCommandHandler();
   }
}
