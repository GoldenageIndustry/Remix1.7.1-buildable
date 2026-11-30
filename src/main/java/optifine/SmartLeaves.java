package optifine;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Block;
import net.minecraft.block.BlockNewLeaf;
import net.minecraft.block.BlockOldLeaf;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.resources.model.IBakedModel;
import net.minecraft.client.resources.model.ModelManager;
import net.minecraft.client.resources.model.ModelResourceLocation;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ResourceLocation;
import optifine.Config;
import optifine.ModelUtils;

public class SmartLeaves {
   private static IBakedModel modelLeavesCullAcacia = null;
   private static IBakedModel modelLeavesCullBirch = null;
   private static IBakedModel modelLeavesCullDarkOak = null;
   private static IBakedModel modelLeavesCullJungle = null;
   private static IBakedModel modelLeavesCullOak = null;
   private static IBakedModel modelLeavesCullSpruce = null;
   private static List generalQuadsCullAcacia = null;
   private static List generalQuadsCullBirch = null;
   private static List generalQuadsCullDarkOak = null;
   private static List generalQuadsCullJungle = null;
   private static List generalQuadsCullOak = null;
   private static List generalQuadsCullSpruce = null;
   private static IBakedModel modelLeavesDoubleAcacia = null;
   private static IBakedModel modelLeavesDoubleBirch = null;
   private static IBakedModel modelLeavesDoubleDarkOak = null;
   private static IBakedModel modelLeavesDoubleJungle = null;
   private static IBakedModel modelLeavesDoubleOak = null;
   private static IBakedModel modelLeavesDoubleSpruce = null;

   public static IBakedModel getLeavesModel(IBakedModel ibakedmodel) {
      if(!Config.isTreesSmart()) {
         return ibakedmodel;
      } else {
         List list = ibakedmodel.getGeneralQuads();
         return list == generalQuadsCullAcacia?modelLeavesDoubleAcacia:(list == generalQuadsCullBirch?modelLeavesDoubleBirch:(list == generalQuadsCullDarkOak?modelLeavesDoubleDarkOak:(list == generalQuadsCullJungle?modelLeavesDoubleJungle:(list == generalQuadsCullOak?modelLeavesDoubleOak:(list == generalQuadsCullSpruce?modelLeavesDoubleSpruce:ibakedmodel)))));
      }
   }

   public static boolean isSameLeaves(IBlockState iblockstate, IBlockState iblockstate1) {
      if(iblockstate == iblockstate1) {
         return true;
      } else {
         Block block = iblockstate.getBlock();
         Block block1 = iblockstate1.getBlock();
         return block != block1?false:(block instanceof BlockOldLeaf?iblockstate.getValue(BlockOldLeaf.VARIANT).equals(iblockstate1.getValue(BlockOldLeaf.VARIANT)):(block instanceof BlockNewLeaf?iblockstate.getValue(BlockNewLeaf.VARIANT).equals(iblockstate1.getValue(BlockNewLeaf.VARIANT)):false));
      }
   }

   public static void updateLeavesModels() {
      ArrayList arraylist = new ArrayList();
      modelLeavesCullAcacia = getModelCull("acacia", arraylist);
      modelLeavesCullBirch = getModelCull("birch", arraylist);
      modelLeavesCullDarkOak = getModelCull("dark_oak", arraylist);
      modelLeavesCullJungle = getModelCull("jungle", arraylist);
      modelLeavesCullOak = getModelCull("oak", arraylist);
      modelLeavesCullSpruce = getModelCull("spruce", arraylist);
      generalQuadsCullAcacia = getGeneralQuadsSafe(modelLeavesCullAcacia);
      generalQuadsCullBirch = getGeneralQuadsSafe(modelLeavesCullBirch);
      generalQuadsCullDarkOak = getGeneralQuadsSafe(modelLeavesCullDarkOak);
      generalQuadsCullJungle = getGeneralQuadsSafe(modelLeavesCullJungle);
      generalQuadsCullOak = getGeneralQuadsSafe(modelLeavesCullOak);
      generalQuadsCullSpruce = getGeneralQuadsSafe(modelLeavesCullSpruce);
      modelLeavesDoubleAcacia = getModelDoubleFace(modelLeavesCullAcacia);
      modelLeavesDoubleBirch = getModelDoubleFace(modelLeavesCullBirch);
      modelLeavesDoubleDarkOak = getModelDoubleFace(modelLeavesCullDarkOak);
      modelLeavesDoubleJungle = getModelDoubleFace(modelLeavesCullJungle);
      modelLeavesDoubleOak = getModelDoubleFace(modelLeavesCullOak);
      modelLeavesDoubleSpruce = getModelDoubleFace(modelLeavesCullSpruce);
      if(arraylist.size() > 0) {
         Config.dbg("Enable face culling: " + Config.arrayToString(arraylist.toArray()));
      }

   }

   private static List getGeneralQuadsSafe(IBakedModel ibakedmodel) {
      return ibakedmodel == null?null:ibakedmodel.getGeneralQuads();
   }

   static IBakedModel getModelCull(String s, List list) {
      ModelManager modelmanager = Config.getModelManager();
      if(modelmanager == null) {
         return null;
      } else {
         ResourceLocation resourcelocation = new ResourceLocation("blockstates/" + s + "_leaves.json");
         if(Config.getDefiningResourcePack(resourcelocation) != Config.getDefaultResourcePack()) {
            return null;
         } else {
            ResourceLocation resourcelocation1 = new ResourceLocation("models/block/" + s + "_leaves.json");
            if(Config.getDefiningResourcePack(resourcelocation1) != Config.getDefaultResourcePack()) {
               return null;
            } else {
               ModelResourceLocation modelresourcelocation = new ModelResourceLocation(s + "_leaves", "normal");
               IBakedModel ibakedmodel = modelmanager.getModel(modelresourcelocation);
               if(ibakedmodel != null && ibakedmodel != modelmanager.getMissingModel()) {
                  List list1 = ibakedmodel.getGeneralQuads();
                  if(list1.size() == 0) {
                     return ibakedmodel;
                  } else if(list1.size() != 6) {
                     return null;
                  } else {
                     for(BakedQuad bakedquad : (Iterable<BakedQuad>)(Iterable<?>)list1) {
                        List list2 = ibakedmodel.getFaceQuads(bakedquad.getFace());
                        if(list2.size() > 0) {
                           return null;
                        }

                        list2.add(bakedquad);
                     }

                     list1.clear();
                     list.add(s + "_leaves");
                     return ibakedmodel;
                  }
               } else {
                  return null;
               }
            }
         }
      }
   }

   private static IBakedModel getModelDoubleFace(IBakedModel ibakedmodel) {
      if(ibakedmodel == null) {
         return null;
      } else if(ibakedmodel.getGeneralQuads().size() > 0) {
         Config.warn("SmartLeaves: Model is not cube, general quads: " + ibakedmodel.getGeneralQuads().size() + ", model: " + ibakedmodel);
         return ibakedmodel;
      } else {
         EnumFacing[] aenumfacing = EnumFacing.VALUES;

         for(int i = 0; i < aenumfacing.length; ++i) {
            EnumFacing enumfacing = aenumfacing[i];
            List list = ibakedmodel.getFaceQuads(enumfacing);
            if(list.size() != 1) {
               Config.warn("SmartLeaves: Model is not cube, side: " + enumfacing + ", quads: " + list.size() + ", model: " + ibakedmodel);
               return ibakedmodel;
            }
         }

         IBakedModel ibakedmodel1 = ModelUtils.duplicateModel(ibakedmodel);
         List[] alist = new List[aenumfacing.length];

         for(int k = 0; k < aenumfacing.length; ++k) {
            EnumFacing enumfacing1 = aenumfacing[k];
            List list1 = ibakedmodel1.getFaceQuads(enumfacing1);
            BakedQuad bakedquad = (BakedQuad)list1.get(0);
            BakedQuad bakedquad1 = new BakedQuad((int[])bakedquad.getVertexData().clone(), bakedquad.getTintIndex(), bakedquad.getFace(), bakedquad.getSprite());
            int[] aint = bakedquad1.getVertexData();
            int[] aint1 = (int[])aint.clone();
            int j = aint.length / 4;
            System.arraycopy(aint, 0 * j, aint1, 3 * j, j);
            System.arraycopy(aint, 1 * j, aint1, 2 * j, j);
            System.arraycopy(aint, 2 * j, aint1, 1 * j, j);
            System.arraycopy(aint, 3 * j, aint1, 0 * j, j);
            System.arraycopy(aint1, 0, aint, 0, aint1.length);
            list1.add(bakedquad1);
         }

         return ibakedmodel1;
      }
   }
}
