package optifine;

import java.nio.ByteBuffer;
import java.util.Properties;
import net.minecraft.client.renderer.GLAllocation;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.ITextureObject;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import optifine.TextureAnimationFrame;
import optifine.TextureUtils;
import org.lwjgl.opengl.GL11;

public class TextureAnimation {
   private String srcTex = null;
   private String dstTex = null;
   ResourceLocation dstTexLoc = null;
   private int dstTextId = -1;
   private int dstX = 0;
   private int dstY = 0;
   private int frameWidth = 0;
   private int frameHeight = 0;
   private TextureAnimationFrame[] frames = null;
   private int activeFrame = 0;
   byte[] srcData = null;
   private ByteBuffer imageData = null;

   public TextureAnimation(String s, byte[] abyte, String s1, ResourceLocation resourcelocation, int i, int j, int k, int l, Properties properties, int i1) {
      this.srcTex = s;
      this.dstTex = s1;
      this.dstTexLoc = resourcelocation;
      this.dstX = i;
      this.dstY = j;
      this.frameWidth = k;
      this.frameHeight = l;
      int j1 = k * l * 4;
      if(abyte.length % j1 != 0) {
         Config.warn("Invalid animated texture length: " + abyte.length + ", frameWidth: " + k + ", frameHeight: " + l);
      }

      this.srcData = abyte;
      int k1 = abyte.length / j1;
      if(properties.get("tile.0") != null) {
         for(int l1 = 0; properties.get("tile." + l1) != null; ++l1) {
            k1 = l1 + 1;
         }
      }

      String s4 = (String)properties.get("duration");
      int i2 = Config.parseInt(s4, i1);
      this.frames = new TextureAnimationFrame[k1];

      for(int j2 = 0; j2 < this.frames.length; ++j2) {
         String s2 = (String)properties.get("tile." + j2);
         int k2 = Config.parseInt(s2, j2);
         String s3 = (String)properties.get("duration." + j2);
         int l2 = Config.parseInt(s3, i2);
         TextureAnimationFrame textureanimationframe = new TextureAnimationFrame(k2, l2);
         this.frames[j2] = textureanimationframe;
      }

   }

   public boolean nextFrame() {
      if(this.frames.length <= 0) {
         return false;
      } else {
         if(this.activeFrame >= this.frames.length) {
            this.activeFrame = 0;
         }

         TextureAnimationFrame textureanimationframe = this.frames[this.activeFrame];
         ++textureanimationframe.counter;
         if(textureanimationframe.counter < textureanimationframe.duration) {
            return false;
         } else {
            textureanimationframe.counter = 0;
            ++this.activeFrame;
            if(this.activeFrame >= this.frames.length) {
               this.activeFrame = 0;
            }

            return true;
         }
      }
   }

   public int getActiveFrameIndex() {
      if(this.frames.length <= 0) {
         return 0;
      } else {
         if(this.activeFrame >= this.frames.length) {
            this.activeFrame = 0;
         }

         TextureAnimationFrame textureanimationframe = this.frames[this.activeFrame];
         return textureanimationframe.index;
      }
   }

   public int getFrameCount() {
      return this.frames.length;
   }

   public boolean updateTexture() {
      if(this.dstTextId < 0) {
         ITextureObject itextureobject = TextureUtils.getTexture(this.dstTexLoc);
         if(itextureobject == null) {
            return false;
         }

         this.dstTextId = itextureobject.getGlTextureId();
      }

      if(this.imageData == null) {
         this.imageData = GLAllocation.createDirectByteBuffer(this.srcData.length);
         this.imageData.put(this.srcData);
         this.srcData = null;
      }

      if(!this.nextFrame()) {
         return false;
      } else {
         int k = this.frameWidth * this.frameHeight * 4;
         int i = this.getActiveFrameIndex();
         int j = k * i;
         if(j + k > this.imageData.capacity()) {
            return false;
         } else {
            this.imageData.position(j);
            GlStateManager.bindTexture(this.dstTextId);
            GL11.glTexSubImage2D(3553, 0, this.dstX, this.dstY, this.frameWidth, this.frameHeight, 6408, 5121, (ByteBuffer)this.imageData);
            return true;
         }
      }
   }

   public String getSrcTex() {
      return this.srcTex;
   }

   public String getDstTex() {
      return this.dstTex;
   }

   public ResourceLocation getDstTexLoc() {
      return this.dstTexLoc;
   }
}
