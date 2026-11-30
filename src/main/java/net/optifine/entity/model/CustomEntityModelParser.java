package net.optifine.entity.model;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.util.ResourceLocation;
import net.optifine.entity.model.CustomEntityModel;
import net.optifine.entity.model.CustomEntityRenderer;
import net.optifine.entity.model.CustomModelRenderer;
import net.optifine.entity.model.anim.ModelUpdater;
import net.optifine.entity.model.anim.ModelVariableUpdater;
import optifine.Config;
import optifine.ConnectedParser;
import optifine.Json;
import optifine.PlayerItemParser;

public class CustomEntityModelParser {
   public static final String ENTITY = "entity";
   public static final String TEXTURE = "texture";
   public static final String SHADOW_SIZE = "shadowSize";
   public static final String ITEM_TYPE = "type";
   public static final String ITEM_TEXTURE_SIZE = "textureSize";
   public static final String ITEM_USE_PLAYER_TEXTURE = "usePlayerTexture";
   public static final String ITEM_MODELS = "models";
   public static final String ITEM_ANIMATIONS = "animations";
   public static final String MODEL_ID = "id";
   public static final String MODEL_BASE_ID = "baseId";
   public static final String MODEL_MODEL = "model";
   public static final String MODEL_TYPE = "type";
   public static final String MODEL_PART = "part";
   public static final String MODEL_ATTACH = "attach";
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
   public static final String ENTITY_MODEL = "EntityModel";
   public static final String ENTITY_MODEL_PART = "EntityModelPart";

   public static CustomEntityRenderer parseEntityRender(JsonObject jsonobject, String s) {
      ConnectedParser connectedparser = new ConnectedParser("CustomEntityModels");
      String s1 = connectedparser.parseName(s);
      String s2 = connectedparser.parseBasePath(s);
      String s3 = Json.getString(jsonobject, "texture");
      int[] aint = Json.parseIntArray(jsonobject.get("textureSize"), 2);
      float f = Json.getFloat(jsonobject, "shadowSize", -1.0F);
      JsonArray jsonarray = (JsonArray)jsonobject.get("models");
      checkNull(jsonarray, "Missing models");
      HashMap hashmap = new HashMap();
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < jsonarray.size(); ++i) {
         JsonObject jsonobject1 = (JsonObject)jsonarray.get(i);
         processBaseId(jsonobject1, hashmap);
         processExternalModel(jsonobject1, hashmap, s2);
         processId(jsonobject1, hashmap);
         CustomModelRenderer custommodelrenderer = parseCustomModelRenderer(jsonobject1, aint, s2);
         if(custommodelrenderer != null) {
            arraylist.add(custommodelrenderer);
         }
      }

      CustomModelRenderer[] acustommodelrenderer = (CustomModelRenderer[])((CustomModelRenderer[])arraylist.toArray(new CustomModelRenderer[arraylist.size()]));
      ResourceLocation resourcelocation = null;
      if(s3 != null) {
         resourcelocation = getResourceLocation(s2, s3, ".png");
      }

      CustomEntityRenderer customentityrenderer = new CustomEntityRenderer(s1, s2, resourcelocation, acustommodelrenderer, f);
      return customentityrenderer;
   }

   private static void processBaseId(JsonObject jsonobject, Map map) {
      String s = Json.getString(jsonobject, "baseId");
      if(s != null) {
         JsonObject jsonobject1 = (JsonObject)map.get(s);
         if(jsonobject1 == null) {
            Config.warn("BaseID not found: " + s);
         } else {
            copyJsonElements(jsonobject1, jsonobject);
         }
      }
   }

   private static void processExternalModel(JsonObject jsonobject, Map var1, String s) {
      String s1 = Json.getString(jsonobject, "model");
      if(s1 != null) {
         ResourceLocation resourcelocation = getResourceLocation(s, s1, ".jpm");

         try {
            JsonObject jsonobject1 = loadJson(resourcelocation);
            if(jsonobject1 == null) {
               Config.warn("Model not found: " + resourcelocation);
               return;
            }

            copyJsonElements(jsonobject1, jsonobject);
         } catch (IOException ioexception) {
            Config.error("" + ioexception.getClass().getName() + ": " + ioexception.getMessage());
         } catch (JsonParseException jsonparseexception) {
            Config.error("" + jsonparseexception.getClass().getName() + ": " + jsonparseexception.getMessage());
         } catch (Exception exception) {
            exception.printStackTrace();
         }

      }
   }

   private static void copyJsonElements(JsonObject jsonobject, JsonObject jsonobject1) {
      for(Entry entry : jsonobject.entrySet()) {
         if(!((String)entry.getKey()).equals("id") && !jsonobject1.has((String)entry.getKey())) {
            jsonobject1.add((String)entry.getKey(), (JsonElement)entry.getValue());
         }
      }

   }

   public static ResourceLocation getResourceLocation(String s, String s1, String s2) {
      if(!s1.endsWith(s2)) {
         s1 = s1 + s2;
      }

      if(!s1.contains("/")) {
         s1 = s + "/" + s1;
      } else if(s1.startsWith("./")) {
         s1 = s + "/" + s1.substring(2);
      } else if(s1.startsWith("~/")) {
         s1 = "optifine/" + s1.substring(2);
      }

      return new ResourceLocation(s1);
   }

   private static void processId(JsonObject jsonobject, Map map) {
      String s = Json.getString(jsonobject, "id");
      if(s != null) {
         if(s.length() < 1) {
            Config.warn("Empty model ID: " + s);
         } else if(map.containsKey(s)) {
            Config.warn("Duplicate model ID: " + s);
         } else {
            map.put(s, jsonobject);
         }
      }
   }

   public static CustomModelRenderer parseCustomModelRenderer(JsonObject jsonobject, int[] aint, String s) {
      String s1 = Json.getString(jsonobject, "part");
      checkNull(s1, "Model part not specified, missing \"replace\" or \"attachTo\".");
      boolean flag = Json.getBoolean(jsonobject, "attach", false);
      CustomEntityModel customentitymodel = new CustomEntityModel();
      if(aint != null) {
         customentitymodel.textureWidth = aint[0];
         customentitymodel.textureHeight = aint[1];
      }

      ModelUpdater modelupdater = null;
      JsonArray jsonarray = (JsonArray)jsonobject.get("animations");
      if(jsonarray != null) {
         ArrayList arraylist = new ArrayList();

         for(int i = 0; i < jsonarray.size(); ++i) {
            JsonObject jsonobject1 = (JsonObject)jsonarray.get(i);

            for(Entry entry : jsonobject1.entrySet()) {
               String s2 = (String)entry.getKey();
               String s3 = ((JsonElement)entry.getValue()).getAsString();
               ModelVariableUpdater modelvariableupdater = new ModelVariableUpdater(s2, s3);
               arraylist.add(modelvariableupdater);
            }
         }

         if(arraylist.size() > 0) {
            ModelVariableUpdater[] amodelvariableupdater = (ModelVariableUpdater[])((ModelVariableUpdater[])arraylist.toArray(new ModelVariableUpdater[arraylist.size()]));
            modelupdater = new ModelUpdater(amodelvariableupdater);
         }
      }

      ModelRenderer modelrenderer = PlayerItemParser.parseModelRenderer(jsonobject, customentitymodel, aint, s);
      CustomModelRenderer custommodelrenderer = new CustomModelRenderer(s1, flag, modelrenderer, modelupdater);
      return custommodelrenderer;
   }

   private static void checkNull(Object object, String s) {
      if(object == null) {
         throw new JsonParseException(s);
      }
   }

   public static JsonObject loadJson(ResourceLocation resourcelocation) throws IOException, JsonParseException {
      InputStream inputstream = Config.getResourceStream(resourcelocation);
      if(inputstream == null) {
         return null;
      } else {
         String s = Config.readInputStream(inputstream, "ASCII");
         inputstream.close();
         JsonParser jsonparser = new JsonParser();
         JsonObject jsonobject = (JsonObject)jsonparser.parse(s);
         return jsonobject;
      }
   }
}
