package optifine;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.AbstractClientPlayer;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.util.ResourceLocation;
import optifine.CapeImageBuffer;
import org.apache.commons.io.FilenameUtils;

public class CapeUtils {
   public static void downloadCape(AbstractClientPlayer abstractclientplayer) {
      String s = abstractclientplayer.getNameClear();
      if(s != null && !s.isEmpty() && !s.contains("\u0000")) {
         String s1 = "http://s.optifine.net/capes/" + s + ".png";
         String s2 = FilenameUtils.getBaseName(s1);
         ResourceLocation resourcelocation = new ResourceLocation("capeof/" + s2);
         TextureManager texturemanager = Minecraft.getMinecraft().getTextureManager();
         ITextureObject itextureobject = texturemanager.getTexture(resourcelocation);
         if(itextureobject != null && itextureobject instanceof ThreadDownloadImageData) {
            ThreadDownloadImageData threaddownloadimagedata = (ThreadDownloadImageData)itextureobject;
            if(threaddownloadimagedata.imageFound != null) {
               if(threaddownloadimagedata.imageFound.booleanValue()) {
                  abstractclientplayer.setLocationOfCape(resourcelocation);
               }

               return;
            }
         }

         CapeImageBuffer capeimagebuffer = new CapeImageBuffer(abstractclientplayer, resourcelocation);
         ThreadDownloadImageData threaddownloadimagedata1 = new ThreadDownloadImageData((File)null, s1, (ResourceLocation)null, capeimagebuffer);
         threaddownloadimagedata1.pipeline = true;
         texturemanager.loadTexture(resourcelocation, threaddownloadimagedata1);
      }

   }

   public static BufferedImage parseCape(BufferedImage bufferedimage) {
      int i = 64;
      int j = 32;
      int k = bufferedimage.getWidth();

      for(int l = bufferedimage.getHeight(); i < k || j < l; j *= 2) {
         i *= 2;
      }

      BufferedImage bufferedimage1 = new BufferedImage(i, j, 2);
      Graphics graphics = bufferedimage1.getGraphics();
      graphics.drawImage(bufferedimage, 0, 0, (ImageObserver)null);
      graphics.dispose();
      return bufferedimage1;
   }
}
