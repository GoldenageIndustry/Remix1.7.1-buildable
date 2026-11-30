package me.remix.command;

import java.util.List;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.util.pathfinding.AStarPathFinder;
import net.minecraft.network.play.client.C03PacketPlayer.C04PacketPlayerPosition;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public final class TpCommand extends AbstractCommand {
   private double targetY;
   private double targetZ;
   private double targetX;

   @Override
   public boolean handleArgs(String[] arr) {
      if (arr.length != 4 && arr.length != 5) {
         return false;
      }

      this.targetX = Double.parseDouble(arr[1]);
      this.targetY = Double.parseDouble(arr[2]);
      this.targetZ = Double.parseDouble(arr[3]);
      if (arr.length == 5) {
         BlockPos var3 = new BlockPos(this.targetX, this.targetY, this.targetZ);
         if (mc.theWorld.isBlockLoaded(var3)) {
            AStarPathFinder var4 = new AStarPathFinder(new BlockPos(mc.thePlayer), var3);
            var4.findPath();
            List var5 = var4.getPathPoints();
            if (!var5.isEmpty()) {
               for (Object _obj_35 : var5) {
                  Vec3 var7 = (Vec3)_obj_35;
                  mc.getNetHandler().addToSendQueueSilent(new C04PacketPlayerPosition(var7.xCoord, var7.yCoord, var7.zCoord, true));
               }

               mc.thePlayer.setPosition(this.targetX, this.targetY, this.targetZ);
            } else {
               CommandManager.logError("Failed to generate Path!");
            }
         } else {
            CommandManager.logError("That position is not loaded in!");
         }
      } else {
         RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
         mc.getNetHandler().addToSendQueueSilent(new C04PacketPlayerPosition(this.targetX + 11.0, this.targetY + 11.0, this.targetZ + 11.0, true));
      }

      return true;
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() == PacketDirection.RECEIVED && iq.getPacket() instanceof S08PacketPlayerPosLook) {
         mc.getNetHandler().addToSendQueueSilent(new C04PacketPlayerPosition(this.targetX, this.targetY, this.targetZ, true));
         mc.getNetHandler().addToSendQueueSilent(new C04PacketPlayerPosition(this.targetX + 11.0, this.targetY + 11.0, this.targetZ + 11.0, true));
         RemixClientSecurityBootstrap.subscriberRegistry.accept(this);
      }
   }

   public TpCommand() {
      super("Teleport", new String[]{"teleport", "tp"});
   }

   @Override
   public String getCommandName() {
      return "teleport <x> <y> <z>";
   }
}
