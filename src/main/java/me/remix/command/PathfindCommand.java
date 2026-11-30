package me.remix.command;

import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.WeightedPhasedEventListener;
import me.remix.util.RenderUtils;
import me.remix.util.pathfinding.AStarPathFinder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.util.BlockPos;
import net.minecraft.util.Vec3;

public final class PathfindCommand extends AbstractCommand {
   private double targetZ;
   private double targetX;
   private List<Vec3> pathPoints = new ArrayList<>();
   private double targetY;

   @EventHandler(mc = WeightedPhasedEventListener.class)
   public void onRender3D(WeightedPhasedEventListener hE) {
      if (hE.getEventPhase() == EventPhase.ENUM_VALUES) {
         RenderUtils.disableTexture2D();
         GlStateManager.color(1.0F, 0.0F, 0.0F, 1.0F);
         GlStateManager.translate(-mc.getRenderManager().getViewerPosY(), -mc.getRenderManager().getRenderPosY(), -mc.getRenderManager().getViewerPosZ());
         GlStateManager.setFogStart(1.0F);
         GlStateManager.begin(3);

         for (Vec3 var4 : this.pathPoints) {
            GlStateManager.vertex3d(var4.xCoord, var4.yCoord, var4.zCoord);
         }

         GlStateManager.end();
         RenderUtils.enableLightmap();
      }
   }

   private Boolean stopPath(String[] arr) {
      RemixClientSecurityBootstrap.subscriberRegistry.accept(this);
      return true;
   }

   @Override
   public String getCommandName() {
      return "PathFind <x> <y> <z>";
   }

   public PathfindCommand() {
      super("Pathfind", new String[]{"pathfind", "pf"});
      this.addSubcommand(Command.create(4, this::executePathfind));
      this.registerSubcommand("stop", new String[]{"stop", "s"}, this::stopPath);
   }

   private Boolean executePathfind(String[] arr) {
      RemixClientSecurityBootstrap.subscriberRegistry.accept(this);
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
      this.targetX = Double.parseDouble(arr[1]);
      this.targetY = Double.parseDouble(arr[2]);
      this.targetZ = Double.parseDouble(arr[3]);
      BlockPos var2 = new BlockPos(this.targetX, this.targetY, this.targetZ);
      AStarPathFinder var3 = new AStarPathFinder(new BlockPos(mc.thePlayer), var2);
      var3.findPath();
      this.pathPoints = var3.getPathPoints();
      CommandManager.logError("Done!");
      return true;
   }
}
