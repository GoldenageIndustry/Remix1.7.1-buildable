package me.remix.config;

import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map.Entry;
import me.remix.alt.AltFileHandler;
import me.remix.client.RemixClientBootstrap;

public final class FriendAliasConfigStore extends AbstractJsonListFileStore {
   public void readEntry(JsonObject jsonObject) throws IOException {
      if (!jsonObject.isJsonNull() && jsonObject.has("name")) {
         if (jsonObject.has("alias")) {
            RemixClientBootstrap.nameAliasRegistry.registerMapping(jsonObject.get("name").getAsString(), jsonObject.get("alias").getAsString());
         } else {
            RemixClientBootstrap.nameAliasRegistry.registerAlias(jsonObject.get("name").getAsString());
         }
      }
   }

   public FriendAliasConfigStore(File file) {
      super(file);
   }

   @Override
   public void writeAll(List<JsonObject> list) throws IOException {
      AltFileHandler.getLineSeparators();

      for (Entry var4 : NameAliasRegistry.ALIAS_MAP.entrySet()) {
         Friend var5 = (Friend)var4.getValue();
         JsonObject var6 = new JsonObject();
         var6.addProperty("name", var5.getAlias());
         var6.addProperty("alias", var5.getPlayerName());
         list.add(var6);
      }
   }

   public void accept(JsonObject object) throws IOException {
      this.readEntry(object);
   }
}
