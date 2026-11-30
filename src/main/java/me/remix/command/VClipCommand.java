package me.remix.command;

import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import org.apache.commons.lang3.math.NumberUtils;

public final class VClipCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "vclip <amount>";
   }

   private static Boolean executeVClip(String[] arr) {
      TargetCommand.isTargetOnly();
      EntityPlayerSP var2 = mc.thePlayer;
      if (arr.length == 2) {
         String var3 = arr[1];
         if (NumberUtils.isNumber(var3)) {
            double var4 = Double.parseDouble(var3);
            var2.setPosition(var2.posX, var2.posY + var4, var2.posZ);
            return true;
         }
      } else if (arr.length == 3) {
         String var6 = arr[1];
         if (NumberUtils.isNumber(var6)) {
            double var7 = Double.parseDouble(var6);
            var2.setPosition(var2.posX, var2.posY + var7, var2.posZ);
            mc.getNetHandler().addToSendQueueSilent(new C04PacketPlayerPosition(var2.posX, var2.posY, var2.posZ, true));
            mc.getNetHandler().addToSendQueueSilent(new C04PacketPlayerPosition(1.0 / 0.0, 1.0 / 0.0, 1.0 / 0.0, true));
            return true;
         }
      }

      return false;
   }

   public VClipCommand() {
      super("VClip", new String[]{"vclip", "vc"});
      this.addSubcommand(Command.create(2, VClipCommand::executeVClip));
   }
}
