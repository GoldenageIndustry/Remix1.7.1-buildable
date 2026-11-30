package me.remix.command;

import me.remix.util.MovementUtils;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.util.Vec3;
import org.apache.commons.lang3.math.NumberUtils;

public final class HClipCommand extends AbstractCommand {
   private static Boolean executeHorizontalClip(String[] arr) {
      String var1 = arr[1];
      if (NumberUtils.isNumber(var1)) {
         double var2 = Double.parseDouble(var1);
         Vec3 var4 = MovementUtils.offsetByMovementYaw(mc.thePlayer.getPositionVector(), var2);
         mc.thePlayer.setPosition(var4.xCoord, var4.yCoord, var4.zCoord);
         if (arr.length == 3) {
            mc.getNetHandler().addToSendQueueSilent(new C04PacketPlayerPosition(mc.thePlayer.posX, mc.thePlayer.posY - 0.005, mc.thePlayer.posZ, true));
         }
      }

      return true;
   }

   public HClipCommand() {
      super("HClip", new String[]{"hclip", "hc"});
      this.addSubcommand(Command.create(2, HClipCommand::executeHorizontalClip));
   }

   @Override
   public String getCommandName() {
      return "hclip <amount>";
   }
}
