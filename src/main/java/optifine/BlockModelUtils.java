package optifine;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.BlockFaceUV;
import net.minecraft.client.renderer.block.model.BlockPartFace;
import net.minecraft.client.renderer.block.model.BlockPartRotation;
import net.minecraft.client.renderer.block.model.BreakingFour;
import net.minecraft.client.renderer.block.model.FaceBakery;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.client.resources.model.ModelRotation;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.BlockPos;
import net.minecraft.util.EnumFacing;
import optifine.Config;
import optifine.ModelUtils;
import org.lwjgl.util.vector.Vector3f;

public class BlockModelUtils {
   private static final float VERTEX_COORD_ACCURACY = 1.0E-6F;

   public static IBakedModel makeModelCube(String s, int i) {
      TextureAtlasSprite textureatlassprite = Config.getMinecraft().getTextureMapBlocks().getAtlasSprite(s);
      return makeModelCube(textureatlassprite, i);
   }

   public static IBakedModel makeModelCube(TextureAtlasSprite textureatlassprite, int i) {
      ArrayList arraylist = new ArrayList();
      EnumFacing[] aenumfacing = EnumFacing.VALUES;
      ArrayList arraylist1 = new ArrayList();

      for(int j = 0; j < aenumfacing.length; ++j) {
         EnumFacing enumfacing = aenumfacing[j];
         ArrayList arraylist2 = new ArrayList();
         arraylist2.add(makeBakedQuad(enumfacing, textureatlassprite, i));
         arraylist1.add(arraylist2);
      }

      SimpleBakedModel simplebakedmodel = new SimpleBakedModel(arraylist, arraylist1, true, true, textureatlassprite, ItemCameraTransforms.DEFAULT);
      return simplebakedmodel;
   }

   public static IBakedModel joinModelsCube(IBakedModel ibakedmodel, IBakedModel ibakedmodel1) {
      ArrayList arraylist = new ArrayList();
      arraylist.addAll(ibakedmodel.getGeneralQuads());
      arraylist.addAll(ibakedmodel1.getGeneralQuads());
      EnumFacing[] aenumfacing = EnumFacing.VALUES;
      ArrayList arraylist1 = new ArrayList();

      for(int i = 0; i < aenumfacing.length; ++i) {
         EnumFacing enumfacing = aenumfacing[i];
         ArrayList arraylist2 = new ArrayList();
         arraylist2.addAll(ibakedmodel.getFaceQuads(enumfacing));
         arraylist2.addAll(ibakedmodel1.getFaceQuads(enumfacing));
         arraylist1.add(arraylist2);
      }

      boolean flag = ibakedmodel.isAmbientOcclusion();
      boolean flag1 = ibakedmodel.isBuiltInRenderer();
      TextureAtlasSprite textureatlassprite = ibakedmodel.getParticleTexture();
      ItemCameraTransforms itemcameratransforms = ibakedmodel.getItemCameraTransforms();
      SimpleBakedModel simplebakedmodel = new SimpleBakedModel(arraylist, arraylist1, flag, flag1, textureatlassprite, itemcameratransforms);
      return simplebakedmodel;
   }

   public static BakedQuad makeBakedQuad(EnumFacing enumfacing, TextureAtlasSprite textureatlassprite, int i) {
      Vector3f vector3f = new Vector3f(0.0F, 0.0F, 0.0F);
      Vector3f vector3f1 = new Vector3f(16.0F, 16.0F, 16.0F);
      BlockFaceUV blockfaceuv = new BlockFaceUV(new float[]{0.0F, 0.0F, 16.0F, 16.0F}, 0);
      BlockPartFace blockpartface = new BlockPartFace(enumfacing, i, "#" + enumfacing.getName(), blockfaceuv);
      ModelRotation modelrotation = ModelRotation.X0_Y0;
      Object object = null;
      boolean flag = false;
      boolean flag1 = true;
      FaceBakery facebakery = new FaceBakery();
      BakedQuad bakedquad = facebakery.makeBakedQuad(vector3f, vector3f1, blockpartface, textureatlassprite, enumfacing, modelrotation, (BlockPartRotation)object, flag, flag1);
      return bakedquad;
   }

   public static IBakedModel makeModel(String s, String s1, String s2) {
      TextureMap texturemap = Config.getMinecraft().getTextureMapBlocks();
      TextureAtlasSprite textureatlassprite = texturemap.getSpriteSafe(s1);
      TextureAtlasSprite textureatlassprite1 = texturemap.getSpriteSafe(s2);
      return makeModel(s, textureatlassprite, textureatlassprite1);
   }

   public static IBakedModel makeModel(String s, TextureAtlasSprite textureatlassprite, TextureAtlasSprite textureatlassprite1) {
      if(textureatlassprite != null && textureatlassprite1 != null) {
         ModelManager modelmanager = Config.getModelManager();
         if(modelmanager == null) {
            return null;
         } else {
            ModelResourceLocation modelresourcelocation = new ModelResourceLocation(s, "normal");
            IBakedModel ibakedmodel = modelmanager.getModel(modelresourcelocation);
            if(ibakedmodel != null && ibakedmodel != modelmanager.getMissingModel()) {
               IBakedModel ibakedmodel1 = ModelUtils.duplicateModel(ibakedmodel);
               EnumFacing[] aenumfacing = EnumFacing.VALUES;

               for(int i = 0; i < aenumfacing.length; ++i) {
                  EnumFacing enumfacing = aenumfacing[i];
                  List list = ibakedmodel1.getFaceQuads(enumfacing);
                  replaceTexture(list, textureatlassprite, textureatlassprite1);
               }

               List list1 = ibakedmodel1.getGeneralQuads();
               replaceTexture(list1, textureatlassprite, textureatlassprite1);
               return ibakedmodel1;
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   private static void replaceTexture(List<BakedQuad> list, TextureAtlasSprite textureatlassprite, TextureAtlasSprite textureatlassprite1) {
      ArrayList arraylist = new ArrayList();

      for(BakedQuad bakedquad : list) {
         if(bakedquad.getSprite() != textureatlassprite) {
            arraylist.add(bakedquad);
            break;
         }

         BreakingFour breakingfour = new BreakingFour(bakedquad, textureatlassprite1);
         arraylist.add(breakingfour);
      }

      list.clear();
      list.addAll(arraylist);
   }

   public static void snapVertexPosition(Vector3f vector3f) {
      vector3f.setX(snapVertexCoord(vector3f.getX()));
      vector3f.setY(snapVertexCoord(vector3f.getY()));
      vector3f.setZ(snapVertexCoord(vector3f.getZ()));
   }

   private static float snapVertexCoord(float f) {
      return f > -1.0E-6F && f < 1.0E-6F?0.0F:(f > 0.999999F && f < 1.000001F?1.0F:f);
   }

   public static AxisAlignedBB getOffsetBoundingBox(AxisAlignedBB axisalignedbb, Block.EnumOffsetType block$enumoffsettype, BlockPos blockpos) {
      int i = blockpos.getX();
      int j = blockpos.getZ();
      long k = (long)(i * 3129871) ^ (long)j * 116129781L;
      k = k * k * 42317861L + k * 11L;
      double d0 = ((double)((float)(k >> 16 & 15L) / 15.0F) - 0.5D) * 0.5D;
      double d1 = ((double)((float)(k >> 24 & 15L) / 15.0F) - 0.5D) * 0.5D;
      double d2 = 0.0D;
      if(block$enumoffsettype == Block.EnumOffsetType.XYZ) {
         d2 = ((double)((float)(k >> 20 & 15L) / 15.0F) - 1.0D) * 0.2D;
      }

      return axisalignedbb.offset(d0, d2, d1);
   }
}
