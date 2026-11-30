package me.remix.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import xyz.vladymyr.velix.util.JsonObjectListTypeToken;
import xyz.vladymyr.velix.util.io.AbstractFileConsumer;

public abstract class AbstractJsonListFileStore extends AbstractFileConsumer<JsonObject> {
   protected static final Type JSON_OBJECT_TYPE = JsonObject.class;
   protected static final Type JSON_LIST_TYPE = new JsonObjectListTypeToken().getType();
   protected static final Gson GSON = new GsonBuilder().setPrettyPrinting().serializeNulls().create();

   @Override
   public void reload() {
      AbstractFileConsumer.getStateOrder();
      super.reload();

      try (FileWriter var2 = new FileWriter(this.file)) {
         ArrayList var4 = new ArrayList();
         this.writeAll(var4);
         GSON.toJson(var4, var2);
      } catch (IOException var15) {
         var15.printStackTrace();
      }
   }

   public AbstractJsonListFileStore(File file) {
      super(file);
   }

   public Gson getGson() {
      return GSON;
   }

   @Override
   public void initialize() {
      if (!this.file.exists()) {
         this.ensureFile(this.file);
         this.reload();
      } else {
         try (FileReader var2 = new FileReader(this.file)) {
            try {
               List var4 = GSON.fromJson(var2, JSON_LIST_TYPE);
               if (var4 != null) {
                  for (Object _obj_53 : var4) {
                     JsonObject var43 = (JsonObject)_obj_53;
                     this.accept(var43);
                  }
               }
            } catch (Exception var38) {
               var38.printStackTrace();

               try (FileReader var5 = new FileReader(this.file)) {
                  JsonObject var7 = GSON.fromJson(var5, JSON_OBJECT_TYPE);
                  if (var7 != null) {
                     this.accept(var7);
                  }
               } catch (IOException var37) {
                  var37.printStackTrace();
               }
            }
         } catch (IOException var41) {
            var41.printStackTrace();
         }
      }
   }
}
