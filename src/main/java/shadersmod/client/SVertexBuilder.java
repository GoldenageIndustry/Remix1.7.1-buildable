package shadersmod.client;

import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import net.minecraft.util.BlockPos;
import net.minecraft.world.IBlockAccess;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL20;
import shadersmod.client.BlockAliases;
import shadersmod.client.Shaders;

public class SVertexBuilder {
   int vertexSize;
   int offsetNormal;
   int offsetUV;
   int offsetUVCenter;
   boolean hasNormal;
   boolean hasTangent;
   boolean hasUV;
   boolean hasUVCenter;
   long[] entityData = new long[10];
   int entityDataIndex = 0;

   public SVertexBuilder() {
      this.entityData[this.entityDataIndex] = 0L;
   }

   public static void initVertexBuilder(WorldRenderer worldrenderer) {
      worldrenderer.sVertexBuilder = new SVertexBuilder();
   }

   public void pushEntity(long i) {
      ++this.entityDataIndex;
      this.entityData[this.entityDataIndex] = i;
   }

   public void popEntity() {
      this.entityData[this.entityDataIndex] = 0L;
      --this.entityDataIndex;
   }

   public static void pushEntity(IBlockState iblockstate, BlockPos var1, IBlockAccess var2, WorldRenderer worldrenderer) {
      Block block = iblockstate.getBlock();
      int i;
      int j;
      if(iblockstate instanceof BlockStateBase) {
         BlockStateBase blockstatebase = (BlockStateBase)iblockstate;
         i = blockstatebase.getBlockId();
         j = blockstatebase.getMetadata();
      } else {
         i = Block.getIdFromBlock(block);
         j = block.getMetaFromState(iblockstate);
      }

      i = BlockAliases.getMappedBlockId(i, j);
      int i1 = block.getRenderType();
      int k = ((i1 & '\uffff') << 16) + (i & '\uffff');
      int l = j & '\uffff';
      worldrenderer.sVertexBuilder.pushEntity(((long)l << 32) + (long)k);
   }

   public static void popEntity(WorldRenderer worldrenderer) {
      worldrenderer.sVertexBuilder.popEntity();
   }

   public static boolean popEntity(boolean flag, WorldRenderer worldrenderer) {
      worldrenderer.sVertexBuilder.popEntity();
      return flag;
   }

   public static void endSetVertexFormat(WorldRenderer worldrenderer) {
      SVertexBuilder svertexbuilder = worldrenderer.sVertexBuilder;
      VertexFormat vertexformat = worldrenderer.getVertexFormat();
      svertexbuilder.vertexSize = vertexformat.getNextOffset() / 4;
      svertexbuilder.hasNormal = vertexformat.hasNormal();
      svertexbuilder.hasTangent = svertexbuilder.hasNormal;
      svertexbuilder.hasUV = vertexformat.hasUvOffset(0);
      svertexbuilder.offsetNormal = svertexbuilder.hasNormal?vertexformat.getNormalOffset() / 4:0;
      svertexbuilder.offsetUV = svertexbuilder.hasUV?vertexformat.getUvOffsetById(0) / 4:0;
      svertexbuilder.offsetUVCenter = 8;
   }

   public static void beginAddVertex(WorldRenderer worldrenderer) {
      if(worldrenderer.vertexCount == 0) {
         endSetVertexFormat(worldrenderer);
      }

   }

   public static void endAddVertex(WorldRenderer worldrenderer) {
      SVertexBuilder svertexbuilder = worldrenderer.sVertexBuilder;
      if(svertexbuilder.vertexSize == 14) {
         if(worldrenderer.drawMode == 7 && worldrenderer.vertexCount % 4 == 0) {
            svertexbuilder.calcNormal(worldrenderer, worldrenderer.func_181664_j() - 4 * svertexbuilder.vertexSize);
         }

         long i = svertexbuilder.entityData[svertexbuilder.entityDataIndex];
         int j = worldrenderer.func_181664_j() - 14 + 12;
         worldrenderer.rawIntBuffer.put(j, (int)i);
         worldrenderer.rawIntBuffer.put(j + 1, (int)(i >> 32));
      }

   }

   public static void beginAddVertexData(WorldRenderer worldrenderer, int[] aint) {
      if(worldrenderer.vertexCount == 0) {
         endSetVertexFormat(worldrenderer);
      }

      SVertexBuilder svertexbuilder = worldrenderer.sVertexBuilder;
      if(svertexbuilder.vertexSize == 14) {
         long i = svertexbuilder.entityData[svertexbuilder.entityDataIndex];

         for(int j = 12; j + 1 < aint.length; j += 14) {
            aint[j] = (int)i;
            aint[j + 1] = (int)(i >> 32);
         }
      }

   }

   public static void endAddVertexData(WorldRenderer worldrenderer) {
      SVertexBuilder svertexbuilder = worldrenderer.sVertexBuilder;
      if(svertexbuilder.vertexSize == 14 && worldrenderer.drawMode == 7 && worldrenderer.vertexCount % 4 == 0) {
         svertexbuilder.calcNormal(worldrenderer, worldrenderer.func_181664_j() - 4 * svertexbuilder.vertexSize);
      }

   }

   public void calcNormal(WorldRenderer worldrenderer, int i) {
      FloatBuffer floatbuffer = worldrenderer.rawFloatBuffer;
      IntBuffer intbuffer = worldrenderer.rawIntBuffer;
      int j = worldrenderer.func_181664_j();
      float f = floatbuffer.get(i + 0 * this.vertexSize);
      float f1 = floatbuffer.get(i + 0 * this.vertexSize + 1);
      float f2 = floatbuffer.get(i + 0 * this.vertexSize + 2);
      float f3 = floatbuffer.get(i + 0 * this.vertexSize + this.offsetUV);
      float f4 = floatbuffer.get(i + 0 * this.vertexSize + this.offsetUV + 1);
      float f5 = floatbuffer.get(i + 1 * this.vertexSize);
      float f6 = floatbuffer.get(i + 1 * this.vertexSize + 1);
      float f7 = floatbuffer.get(i + 1 * this.vertexSize + 2);
      float f8 = floatbuffer.get(i + 1 * this.vertexSize + this.offsetUV);
      float f9 = floatbuffer.get(i + 1 * this.vertexSize + this.offsetUV + 1);
      float f10 = floatbuffer.get(i + 2 * this.vertexSize);
      float f11 = floatbuffer.get(i + 2 * this.vertexSize + 1);
      float f12 = floatbuffer.get(i + 2 * this.vertexSize + 2);
      float f13 = floatbuffer.get(i + 2 * this.vertexSize + this.offsetUV);
      float f14 = floatbuffer.get(i + 2 * this.vertexSize + this.offsetUV + 1);
      float f15 = floatbuffer.get(i + 3 * this.vertexSize);
      float f16 = floatbuffer.get(i + 3 * this.vertexSize + 1);
      float f17 = floatbuffer.get(i + 3 * this.vertexSize + 2);
      float f18 = floatbuffer.get(i + 3 * this.vertexSize + this.offsetUV);
      float f19 = floatbuffer.get(i + 3 * this.vertexSize + this.offsetUV + 1);
      float f20 = f10 - f;
      float f21 = f11 - f1;
      float f22 = f12 - f2;
      float f23 = f15 - f5;
      float f24 = f16 - f6;
      float f25 = f17 - f7;
      float f30 = f21 * f25 - f24 * f22;
      float f31 = f22 * f23 - f25 * f20;
      float f32 = f20 * f24 - f23 * f21;
      float f33 = f30 * f30 + f31 * f31 + f32 * f32;
      float f34 = (double)f33 != 0.0D?(float)(1.0D / Math.sqrt((double)f33)):1.0F;
      f30 = f30 * f34;
      f31 = f31 * f34;
      f32 = f32 * f34;
      f20 = f5 - f;
      f21 = f6 - f1;
      f22 = f7 - f2;
      float f26 = f8 - f3;
      float f27 = f9 - f4;
      f23 = f10 - f;
      f24 = f11 - f1;
      f25 = f12 - f2;
      float f28 = f13 - f3;
      float f29 = f14 - f4;
      float f35 = f26 * f29 - f28 * f27;
      float f36 = f35 != 0.0F?1.0F / f35:1.0F;
      float f37 = (f29 * f20 - f27 * f23) * f36;
      float f38 = (f29 * f21 - f27 * f24) * f36;
      float f39 = (f29 * f22 - f27 * f25) * f36;
      float f40 = (f26 * f23 - f28 * f20) * f36;
      float f41 = (f26 * f24 - f28 * f21) * f36;
      float f42 = (f26 * f25 - f28 * f22) * f36;
      f33 = f37 * f37 + f38 * f38 + f39 * f39;
      f34 = (double)f33 != 0.0D?(float)(1.0D / Math.sqrt((double)f33)):1.0F;
      f37 = f37 * f34;
      f38 = f38 * f34;
      f39 = f39 * f34;
      f33 = f40 * f40 + f41 * f41 + f42 * f42;
      f34 = (double)f33 != 0.0D?(float)(1.0D / Math.sqrt((double)f33)):1.0F;
      f40 = f40 * f34;
      f41 = f41 * f34;
      f42 = f42 * f34;
      float f43 = f32 * f38 - f31 * f39;
      float f44 = f30 * f39 - f32 * f37;
      float f45 = f31 * f37 - f30 * f38;
      float f46 = f40 * f43 + f41 * f44 + f42 * f45 < 0.0F?-1.0F:1.0F;
      int k = (int)(f30 * 127.0F) & 255;
      int l = (int)(f31 * 127.0F) & 255;
      int i1 = (int)(f32 * 127.0F) & 255;
      int j1 = (i1 << 16) + (l << 8) + k;
      intbuffer.put(i + 0 * this.vertexSize + this.offsetNormal, j1);
      intbuffer.put(i + 1 * this.vertexSize + this.offsetNormal, j1);
      intbuffer.put(i + 2 * this.vertexSize + this.offsetNormal, j1);
      intbuffer.put(i + 3 * this.vertexSize + this.offsetNormal, j1);
      int k1 = ((int)(f37 * 32767.0F) & '\uffff') + (((int)(f38 * 32767.0F) & '\uffff') << 16);
      int l1 = ((int)(f39 * 32767.0F) & '\uffff') + (((int)(f46 * 32767.0F) & '\uffff') << 16);
      intbuffer.put(i + 0 * this.vertexSize + 10, k1);
      intbuffer.put(i + 0 * this.vertexSize + 10 + 1, l1);
      intbuffer.put(i + 1 * this.vertexSize + 10, k1);
      intbuffer.put(i + 1 * this.vertexSize + 10 + 1, l1);
      intbuffer.put(i + 2 * this.vertexSize + 10, k1);
      intbuffer.put(i + 2 * this.vertexSize + 10 + 1, l1);
      intbuffer.put(i + 3 * this.vertexSize + 10, k1);
      intbuffer.put(i + 3 * this.vertexSize + 10 + 1, l1);
      float f47 = (f3 + f8 + f13 + f18) / 4.0F;
      float f48 = (f4 + f9 + f14 + f19) / 4.0F;
      floatbuffer.put(i + 0 * this.vertexSize + 8, f47);
      floatbuffer.put(i + 0 * this.vertexSize + 8 + 1, f48);
      floatbuffer.put(i + 1 * this.vertexSize + 8, f47);
      floatbuffer.put(i + 1 * this.vertexSize + 8 + 1, f48);
      floatbuffer.put(i + 2 * this.vertexSize + 8, f47);
      floatbuffer.put(i + 2 * this.vertexSize + 8 + 1, f48);
      floatbuffer.put(i + 3 * this.vertexSize + 8, f47);
      floatbuffer.put(i + 3 * this.vertexSize + 8 + 1, f48);
   }

   public static void calcNormalChunkLayer(WorldRenderer worldrenderer) {
      if(worldrenderer.getVertexFormat().hasNormal() && worldrenderer.drawMode == 7 && worldrenderer.vertexCount % 4 == 0) {
         SVertexBuilder svertexbuilder = worldrenderer.sVertexBuilder;
         endSetVertexFormat(worldrenderer);
         int i = worldrenderer.vertexCount * svertexbuilder.vertexSize;

         for(int j = 0; j < i; j += svertexbuilder.vertexSize * 4) {
            svertexbuilder.calcNormal(worldrenderer, j);
         }
      }

   }

   public static void drawArrays(int i, int j, int k, WorldRenderer worldrenderer) {
      if(k != 0) {
         VertexFormat vertexformat = worldrenderer.getVertexFormat();
         int l = vertexformat.getNextOffset();
         if(l == 56) {
            ByteBuffer bytebuffer = worldrenderer.getByteBuffer();
            bytebuffer.position(32);
            GL20.glVertexAttribPointer(Shaders.midTexCoordAttrib, 2, 5126, false, l, bytebuffer);
            bytebuffer.position(40);
            GL20.glVertexAttribPointer(Shaders.tangentAttrib, 4, 5122, false, l, bytebuffer);
            bytebuffer.position(48);
            GL20.glVertexAttribPointer(Shaders.entityAttrib, 3, 5122, false, l, bytebuffer);
            bytebuffer.position(0);
            GL20.glEnableVertexAttribArray(Shaders.midTexCoordAttrib);
            GL20.glEnableVertexAttribArray(Shaders.tangentAttrib);
            GL20.glEnableVertexAttribArray(Shaders.entityAttrib);
            GL11.glDrawArrays(i, j, k);
            GL20.glDisableVertexAttribArray(Shaders.midTexCoordAttrib);
            GL20.glDisableVertexAttribArray(Shaders.tangentAttrib);
            GL20.glDisableVertexAttribArray(Shaders.entityAttrib);
         } else {
            GL11.glDrawArrays(i, j, k);
         }
      }

   }
}
