package optifine;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;
import net.optifine.entity.model.CustomEntityModelParser;
import optifine.Config;
import optifine.Json;
import optifine.ModelPlayerItem;
import optifine.PlayerItemModel;
import optifine.PlayerItemRenderer;

public class PlayerItemParser {
   private static JsonParser jsonParser = new JsonParser();
   public static final String ITEM_TYPE = "type";
   public static final String ITEM_TEXTURE_SIZE = "textureSize";
   public static final String ITEM_USE_PLAYER_TEXTURE = "usePlayerTexture";
   public static final String ITEM_MODELS = "models";
   public static final String MODEL_ID = "id";
   public static final String MODEL_BASE_ID = "baseId";
   public static final String MODEL_TYPE = "type";
   public static final String MODEL_TEXTURE = "texture";
   public static final String MODEL_TEXTURE_SIZE = "textureSize";
   public static final String MODEL_ATTACH_TO = "attachTo";
   public static final String MODEL_INVERT_AXIS = "invertAxis";
   public static final String MODEL_MIRROR_TEXTURE = "mirrorTexture";
   public static final String MODEL_TRANSLATE = "translate";
   public static final String MODEL_ROTATE = "rotate";
   public static final String MODEL_SCALE = "scale";
   public static final String MODEL_BOXES = "boxes";
   public static final String MODEL_SPRITES = "sprites";
   public static final String MODEL_SUBMODEL = "submodel";
   public static final String MODEL_SUBMODELS = "submodels";
   public static final String BOX_TEXTURE_OFFSET = "textureOffset";
   public static final String BOX_COORDINATES = "coordinates";
   public static final String BOX_SIZE_ADD = "sizeAdd";
   public static final String BOX_UV_DOWN = "uvDown";
   public static final String BOX_UV_UP = "uvUp";
   public static final String BOX_UV_NORTH = "uvNorth";
   public static final String BOX_UV_SOUTH = "uvSouth";
   public static final String BOX_UV_WEST = "uvWest";
   public static final String BOX_UV_EAST = "uvEast";
   public static final String BOX_UV_FRONT = "uvFront";
   public static final String BOX_UV_BACK = "uvBack";
   public static final String BOX_UV_LEFT = "uvLeft";
   public static final String BOX_UV_RIGHT = "uvRight";
   public static final String ITEM_TYPE_MODEL = "PlayerItem";
   public static final String MODEL_TYPE_BOX = "ModelBox";

   public static PlayerItemModel parseItemModel(JsonObject jsonobject) {
      String s = Json.getString(jsonobject, "type");
      if(!Config.equals(s, "PlayerItem")) {
         throw new JsonParseException("Unknown model type: " + s);
      } else {
         int[] aint = Json.parseIntArray(jsonobject.get("textureSize"), 2);
         checkNull(aint, "Missing texture size");
         Dimension dimension = new Dimension(aint[0], aint[1]);
         boolean flag = Json.getBoolean(jsonobject, "usePlayerTexture", false);
         JsonArray jsonarray = (JsonArray)jsonobject.get("models");
         checkNull(jsonarray, "Missing elements");
         HashMap hashmap = new HashMap();
         ArrayList arraylist = new ArrayList();
         new ArrayList();

         for(int i = 0; i < jsonarray.size(); ++i) {
            JsonObject jsonobject1 = (JsonObject)jsonarray.get(i);
            String s1 = Json.getString(jsonobject1, "baseId");
            if(s1 != null) {
               JsonObject jsonobject2 = (JsonObject)hashmap.get(s1);
               if(jsonobject2 == null) {
                  Config.warn("BaseID not found: " + s1);
                  continue;
               }

               for(Entry entry : jsonobject2.entrySet()) {
                  if(!jsonobject1.has((String)entry.getKey())) {
                     jsonobject1.add((String)entry.getKey(), (JsonElement)entry.getValue());
                  }
               }
            }

            String s2 = Json.getString(jsonobject1, "id");
            if(s2 != null) {
               if(!hashmap.containsKey(s2)) {
                  hashmap.put(s2, jsonobject1);
               } else {
                  Config.warn("Duplicate model ID: " + s2);
               }
            }

            PlayerItemRenderer playeritemrenderer = parseItemRenderer(jsonobject1, dimension);
            if(playeritemrenderer != null) {
               arraylist.add(playeritemrenderer);
            }
         }

         PlayerItemRenderer[] aplayeritemrenderer = (PlayerItemRenderer[])((PlayerItemRenderer[])arraylist.toArray(new PlayerItemRenderer[arraylist.size()]));
         return new PlayerItemModel(dimension, flag, aplayeritemrenderer);
      }
   }

   private static void checkNull(Object object, String s) {
      if(object == null) {
         throw new JsonParseException(s);
      }
   }

   private static ResourceLocation makeResourceLocation(String s) {
      int i = s.indexOf(58);
      if(i < 0) {
         return new ResourceLocation(s);
      } else {
         String s1 = s.substring(0, i);
         String s2 = s.substring(i + 1);
         return new ResourceLocation(s1, s2);
      }
   }

   private static int parseAttachModel(String s) {
      if(s == null) {
         return 0;
      } else if(s.equals("body")) {
         return 0;
      } else if(s.equals("head")) {
         return 1;
      } else if(s.equals("leftArm")) {
         return 2;
      } else if(s.equals("rightArm")) {
         return 3;
      } else if(s.equals("leftLeg")) {
         return 4;
      } else if(s.equals("rightLeg")) {
         return 5;
      } else if(s.equals("cape")) {
         return 6;
      } else {
         Config.warn("Unknown attachModel: " + s);
         return 0;
      }
   }

   public static PlayerItemRenderer parseItemRenderer(JsonObject jsonobject, Dimension dimension) {
      String s = Json.getString(jsonobject, "type");
      if(!Config.equals(s, "ModelBox")) {
         Config.warn("Unknown model type: " + s);
         return null;
      } else {
         String s1 = Json.getString(jsonobject, "attachTo");
         int i = parseAttachModel(s1);
         ModelPlayerItem modelplayeritem = new ModelPlayerItem();
         modelplayeritem.textureWidth = dimension.width;
         modelplayeritem.textureHeight = dimension.height;
         ModelRenderer modelrenderer = parseModelRenderer(jsonobject, modelplayeritem, (int[])null, (String)null);
         PlayerItemRenderer playeritemrenderer = new PlayerItemRenderer(i, modelrenderer);
         return playeritemrenderer;
      }
   }

   public static ModelRenderer parseModelRenderer(JsonObject jsonobject, ModelBase modelbase, int[] aint, String s) {
      ModelRenderer modelrenderer = new ModelRenderer(modelbase);
      String s1 = Json.getString(jsonobject, "id");
      modelrenderer.setId(s1);
      float f = Json.getFloat(jsonobject, "scale", 1.0F);
      modelrenderer.scaleX = f;
      modelrenderer.scaleY = f;
      modelrenderer.scaleZ = f;
      String s2 = Json.getString(jsonobject, "texture");
      if(s2 != null) {
         modelrenderer.setTextureLocation(CustomEntityModelParser.getResourceLocation(s, s2, ".png"));
      }

      int[] aint1 = Json.parseIntArray(jsonobject.get("textureSize"), 2);
      if(aint1 == null) {
         aint1 = aint;
      }

      if(aint1 != null) {
         modelrenderer.setTextureSize(aint1[0], aint1[1]);
      }

      String s3 = Json.getString(jsonobject, "invertAxis", "").toLowerCase();
      boolean flag = s3.contains("x");
      boolean flag1 = s3.contains("y");
      boolean flag2 = s3.contains("z");
      float[] afloat = Json.parseFloatArray(jsonobject.get("translate"), 3, new float[3]);
      if(flag) {
         afloat[0] = -afloat[0];
      }

      if(flag1) {
         afloat[1] = -afloat[1];
      }

      if(flag2) {
         afloat[2] = -afloat[2];
      }

      float[] afloat1 = Json.parseFloatArray(jsonobject.get("rotate"), 3, new float[3]);

      for(int i = 0; i < afloat1.length; ++i) {
         afloat1[i] = afloat1[i] / 180.0F * 3.1415927F;
      }

      if(flag) {
         afloat1[0] = -afloat1[0];
      }

      if(flag1) {
         afloat1[1] = -afloat1[1];
      }

      if(flag2) {
         afloat1[2] = -afloat1[2];
      }

      modelrenderer.setRotationPoint(afloat[0], afloat[1], afloat[2]);
      modelrenderer.rotateAngleX = afloat1[0];
      modelrenderer.rotateAngleY = afloat1[1];
      modelrenderer.rotateAngleZ = afloat1[2];
      String s4 = Json.getString(jsonobject, "mirrorTexture", "").toLowerCase();
      boolean flag3 = s4.contains("u");
      boolean flag4 = s4.contains("v");
      if(flag3) {
         modelrenderer.mirror = true;
      }

      if(flag4) {
         modelrenderer.mirrorV = true;
      }

      JsonArray jsonarray = jsonobject.getAsJsonArray("boxes");
      if(jsonarray != null) {
         for(int j = 0; j < jsonarray.size(); ++j) {
            JsonObject jsonobject1 = jsonarray.get(j).getAsJsonObject();
            int[] aint2 = Json.parseIntArray(jsonobject1.get("textureOffset"), 2);
            int[][] aint3 = parseFaceUvs(jsonobject1);
            if(aint2 == null && aint3 == null) {
               throw new JsonParseException("Texture offset not specified");
            }

            float[] afloat2 = Json.parseFloatArray(jsonobject1.get("coordinates"), 6);
            if(afloat2 == null) {
               throw new JsonParseException("Coordinates not specified");
            }

            if(flag) {
               afloat2[0] = -afloat2[0] - afloat2[3];
            }

            if(flag1) {
               afloat2[1] = -afloat2[1] - afloat2[4];
            }

            if(flag2) {
               afloat2[2] = -afloat2[2] - afloat2[5];
            }

            float f1 = Json.getFloat(jsonobject1, "sizeAdd", 0.0F);
            if(aint3 != null) {
               modelrenderer.addBox(aint3, afloat2[0], afloat2[1], afloat2[2], afloat2[3], afloat2[4], afloat2[5], f1);
            } else {
               modelrenderer.setTextureOffset(aint2[0], aint2[1]);
               modelrenderer.addBox(afloat2[0], afloat2[1], afloat2[2], (int)afloat2[3], (int)afloat2[4], (int)afloat2[5], f1);
            }
         }
      }

      JsonArray jsonarray1 = jsonobject.getAsJsonArray("sprites");
      if(jsonarray1 != null) {
         for(int k = 0; k < jsonarray1.size(); ++k) {
            JsonObject jsonobject3 = jsonarray1.get(k).getAsJsonObject();
            int[] aint4 = Json.parseIntArray(jsonobject3.get("textureOffset"), 2);
            if(aint4 == null) {
               throw new JsonParseException("Texture offset not specified");
            }

            float[] afloat3 = Json.parseFloatArray(jsonobject3.get("coordinates"), 6);
            if(afloat3 == null) {
               throw new JsonParseException("Coordinates not specified");
            }

            if(flag) {
               afloat3[0] = -afloat3[0] - afloat3[3];
            }

            if(flag1) {
               afloat3[1] = -afloat3[1] - afloat3[4];
            }

            if(flag2) {
               afloat3[2] = -afloat3[2] - afloat3[5];
            }

            float f2 = Json.getFloat(jsonobject3, "sizeAdd", 0.0F);
            modelrenderer.setTextureOffset(aint4[0], aint4[1]);
            modelrenderer.addSprite(afloat3[0], afloat3[1], afloat3[2], (int)afloat3[3], (int)afloat3[4], (int)afloat3[5], f2);
         }
      }

      JsonObject jsonobject2 = (JsonObject)jsonobject.get("submodel");
      if(jsonobject2 != null) {
         ModelRenderer modelrenderer2 = parseModelRenderer(jsonobject2, modelbase, aint1, s);
         modelrenderer.addChild(modelrenderer2);
      }

      JsonArray jsonarray2 = (JsonArray)jsonobject.get("submodels");
      if(jsonarray2 != null) {
         for(int l = 0; l < jsonarray2.size(); ++l) {
            JsonObject jsonobject4 = (JsonObject)jsonarray2.get(l);
            ModelRenderer modelrenderer3 = parseModelRenderer(jsonobject4, modelbase, aint1, s);
            if(modelrenderer3.getId() != null) {
               ModelRenderer modelrenderer1 = modelrenderer.getChild(modelrenderer3.getId());
               if(modelrenderer1 != null) {
                  Config.warn("Duplicate model ID: " + modelrenderer3.getId());
               }
            }

            modelrenderer.addChild(modelrenderer3);
         }
      }

      return modelrenderer;
   }

   private static int[][] parseFaceUvs(JsonObject jsonobject) {
      int[][] aint = new int[][]{Json.parseIntArray(jsonobject.get("uvDown"), 4), Json.parseIntArray(jsonobject.get("uvUp"), 4), Json.parseIntArray(jsonobject.get("uvNorth"), 4), Json.parseIntArray(jsonobject.get("uvSouth"), 4), Json.parseIntArray(jsonobject.get("uvWest"), 4), Json.parseIntArray(jsonobject.get("uvEast"), 4)};
      if(aint[2] == null) {
         aint[2] = Json.parseIntArray(jsonobject.get("uvFront"), 4);
      }

      if(aint[3] == null) {
         aint[3] = Json.parseIntArray(jsonobject.get("uvBack"), 4);
      }

      if(aint[4] == null) {
         aint[4] = Json.parseIntArray(jsonobject.get("uvLeft"), 4);
      }

      if(aint[5] == null) {
         aint[5] = Json.parseIntArray(jsonobject.get("uvRight"), 4);
      }

      boolean flag = false;

      for(int i = 0; i < aint.length; ++i) {
         if(aint[i] != null) {
            flag = true;
         }
      }

      if(!flag) {
         return (int[][])null;
      } else {
         return aint;
      }
   }
}
