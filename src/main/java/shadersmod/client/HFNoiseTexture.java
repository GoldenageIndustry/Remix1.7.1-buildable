package shadersmod.client;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import shadersmod.client.ICustomTexture;

public class HFNoiseTexture implements ICustomTexture {
   private int texID = GL11.glGenTextures();
   private int textureUnit = 15;

   public HFNoiseTexture(int i, int j) {
      byte[] abyte = this.genHFNoiseImage(i, j);
      ByteBuffer bytebuffer = BufferUtils.createByteBuffer(abyte.length);
      bytebuffer.put(abyte);
      bytebuffer.flip();
      GlStateManager.bindTexture(this.texID);
      GL11.glTexImage2D(3553, 0, 6407, i, j, 0, 6407, 5121, (ByteBuffer)bytebuffer);
      GL11.glTexParameteri(3553, 10242, 10497);
      GL11.glTexParameteri(3553, 10243, 10497);
      GL11.glTexParameteri(3553, 10240, 9729);
      GL11.glTexParameteri(3553, 10241, 9729);
      GlStateManager.bindTexture(0);
   }

   public int getID() {
      return this.texID;
   }

   public void deleteTexture() {
      GlStateManager.deleteTexture(this.texID);
      this.texID = 0;
   }

   private int random(int i) {
      i = i ^ i << 13;
      i = i ^ i >> 17;
      i = i ^ i << 5;
      return i;
   }

   private byte random(int i, int j, int k) {
      int l = (this.random(i) + this.random(j * 19)) * this.random(k * 23) - k;
      return (byte)(this.random(l) % 128);
   }

   private byte[] genHFNoiseImage(int i, int j) {
      byte[] abyte = new byte[i * j * 3];
      int k = 0;

      for(int l = 0; l < j; ++l) {
         for(int i1 = 0; i1 < i; ++i1) {
            for(int j1 = 1; j1 < 4; ++j1) {
               abyte[k++] = this.random(i1, l, j1);
            }
         }
      }

      return abyte;
   }

   public int getTextureId() {
      return this.texID;
   }

   public int getTextureUnit() {
      return this.textureUnit;
   }
}
