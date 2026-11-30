package optifine;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.SimpleBakedModel;
import net.minecraft.util.EnumFacing;
import optifine.Config;

public class ModelUtils {
   public static void dbgModel(IBakedModel ibakedmodel) {
      if(ibakedmodel != null) {
         Config.dbg("Model: " + ibakedmodel + ", ao: " + ibakedmodel.isAmbientOcclusion() + ", gui3d: " + ibakedmodel.isGui3d() + ", builtIn: " + ibakedmodel.isBuiltInRenderer() + ", particle: " + ibakedmodel.getParticleTexture());
         EnumFacing[] aenumfacing = EnumFacing.VALUES;

         for(int i = 0; i < aenumfacing.length; ++i) {
            EnumFacing enumfacing = aenumfacing[i];
            List list = ibakedmodel.getFaceQuads(enumfacing);
            dbgQuads(enumfacing.getName(), list, "  ");
         }

         List list1 = ibakedmodel.getGeneralQuads();
         dbgQuads("General", list1, "  ");
      }
   }

   private static void dbgQuads(String s, List list, String s1) {
      for(BakedQuad bakedquad : (Iterable<BakedQuad>)(Iterable<?>)list) {
         dbgQuad(s, bakedquad, s1);
      }

   }

   public static void dbgQuad(String s, BakedQuad bakedquad, String s1) {
      Config.dbg(s1 + "Quad: " + bakedquad.getClass().getName() + ", type: " + s + ", face: " + bakedquad.getFace() + ", tint: " + bakedquad.getTintIndex() + ", sprite: " + bakedquad.getSprite());
      dbgVertexData(bakedquad.getVertexData(), "  " + s1);
   }

   public static void dbgVertexData(int[] aint, String s) {
      int i = aint.length / 4;
      Config.dbg(s + "Length: " + aint.length + ", step: " + i);

      for(int j = 0; j < 4; ++j) {
         int k = j * i;
         float f = Float.intBitsToFloat(aint[k + 0]);
         float f1 = Float.intBitsToFloat(aint[k + 1]);
         float f2 = Float.intBitsToFloat(aint[k + 2]);
         int l = aint[k + 3];
         float f3 = Float.intBitsToFloat(aint[k + 4]);
         float f4 = Float.intBitsToFloat(aint[k + 5]);
         Config.dbg(s + j + " xyz: " + f + "," + f1 + "," + f2 + " col: " + l + " u,v: " + f3 + "," + f4);
      }

   }

   public static IBakedModel duplicateModel(IBakedModel ibakedmodel) {
      List list = duplicateQuadList(ibakedmodel.getGeneralQuads());
      EnumFacing[] aenumfacing = EnumFacing.VALUES;
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < aenumfacing.length; ++i) {
         EnumFacing enumfacing = aenumfacing[i];
         List list1 = ibakedmodel.getFaceQuads(enumfacing);
         List list2 = duplicateQuadList(list1);
         arraylist.add(list2);
      }

      SimpleBakedModel simplebakedmodel = new SimpleBakedModel(list, arraylist, ibakedmodel.isAmbientOcclusion(), ibakedmodel.isGui3d(), ibakedmodel.getParticleTexture(), ibakedmodel.getItemCameraTransforms());
      return simplebakedmodel;
   }

   public static List duplicateQuadList(List list) {
      ArrayList arraylist = new ArrayList();

      for(BakedQuad bakedquad : (Iterable<BakedQuad>)(Iterable<?>)list) {
         BakedQuad bakedquad1 = duplicateQuad(bakedquad);
         arraylist.add(bakedquad1);
      }

      return arraylist;
   }

   public static BakedQuad duplicateQuad(BakedQuad bakedquad) {
      BakedQuad bakedquad1 = new BakedQuad((int[])bakedquad.getVertexData().clone(), bakedquad.getTintIndex(), bakedquad.getFace(), bakedquad.getSprite());
      return bakedquad1;
   }
}
