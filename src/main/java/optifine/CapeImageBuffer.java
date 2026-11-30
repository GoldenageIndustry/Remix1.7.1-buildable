package optifine;

import java.awt.image.BufferedImage;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.ImageBufferDownload;
import net.minecraft.util.ResourceLocation;
import optifine.CapeUtils;

public class CapeImageBuffer extends ImageBufferDownload {
   private AbstractClientPlayer player;
   private ResourceLocation resourceLocation;

   public CapeImageBuffer(AbstractClientPlayer abstractclientplayer, ResourceLocation resourcelocation) {
      this.player = abstractclientplayer;
      this.resourceLocation = resourcelocation;
   }

   public BufferedImage parseUserSkin(BufferedImage bufferedimage) {
      return CapeUtils.parseCape(bufferedimage);
   }

   public void skinAvailable() {
      if(this.player != null) {
         this.player.setLocationOfCape(this.resourceLocation);
      }

   }

   public void cleanup() {
      this.player = null;
   }
}
