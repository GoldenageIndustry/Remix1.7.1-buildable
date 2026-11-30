package me.remix.module.player;

import com.google.common.collect.Lists;
import java.util.List;
import me.remix.event.EventHandler;
import me.remix.event.impl.PacketDirection;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.network.packet.DirectionalPacketEntry;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.pathfinding.AStarPathFinder;
import net.minecraft.network.play.client.C02PacketUseEntity;
import net.minecraft.network.play.client.C07PacketPlayerDigging;
import net.minecraft.network.play.client.C08PacketPlayerBlockPlacement;
import net.minecraft.network.play.client.C03PacketPlayer.C06PacketPlayerPosLook;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.Vec3;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.util.UnusedMarkerInterfaceImpl;

public final class InfiniteModule extends ToggleableModule {
   private BlockPos targetBlockPos;

   public InfiniteModule() {
      super("Infinite", CategoryPanelState.create(ClientModuleCategory.PLAYER));
   }

   @EventHandler(mc = UnusedMarkerInterfaceImpl.class)
   public void onRayTrace(UnusedMarkerInterfaceImpl lpt3) {
      MovingObjectPosition var2 = minecraft.objectMouseOver;
      if (var2.typeOfHit == MovingObjectType.ENTITY) {
         this.targetBlockPos = var2.entityHit.getPosition();
      }

      if (var2.typeOfHit == MovingObjectType.BLOCK) {
         this.targetBlockPos = var2.getBlockPos().up(1);
      }
   }

   @EventHandler(mc = DirectionalPacketEntry.class)
   public void onPacket(DirectionalPacketEntry iq) {
      if (iq.getPacketDirection() != PacketDirection.RECEIVED
         && this.targetBlockPos != null
         && (
            iq.getPacket() instanceof C02PacketUseEntity
               || iq.getPacket() instanceof C08PacketPlayerBlockPlacement
               || iq.getPacket() instanceof C07PacketPlayerDigging
         )) {
         AStarPathFinder var3 = new AStarPathFinder(new BlockPos(minecraft.thePlayer), this.targetBlockPos);
         var3.findPath();
         List var4 = var3.getPathPoints();
         if (iq.getPacketDirection() == PacketDirection.SENT) {
            for (Object _o6 : var4) {
         Vec3 var6 = (Vec3)_o6;
               this.onKeyInput(
                  new C06PacketPlayerPosLook(var6.xCoord, var6.yCoord, var6.zCoord, minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch, true)
               );
            }
         }

         for (Object _o8 : Lists.reverse(var4)) {
         Vec3 var8 = (Vec3)_o8;
            this.onKeyInput(
               new C06PacketPlayerPosLook(var8.xCoord, var8.yCoord, var8.zCoord, minecraft.thePlayer.rotationYaw, minecraft.thePlayer.rotationPitch, true)
            );
         }
      }
   }
}
