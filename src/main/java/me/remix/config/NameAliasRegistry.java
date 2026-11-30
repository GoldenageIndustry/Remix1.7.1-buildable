package me.remix.config;

import java.util.HashMap;
import java.util.Map;

public final class NameAliasRegistry {
   public static final Map<String, Friend> ALIAS_MAP = new HashMap<>();

   public boolean hasAlias(String string) {
      return ALIAS_MAP.containsKey(string);
   }

   public void registerMapping(String string1, String string2) {
      if (!ALIAS_MAP.containsKey(string1)) {
         ALIAS_MAP.put(string1, new Friend(string1, string2));
      }
   }

   public void removeAlias(String string) {
      ALIAS_MAP.remove(string);
   }

   public void registerAlias(String string) {
      if (!ALIAS_MAP.containsKey(string)) {
         ALIAS_MAP.put(string, new Friend(string, string));
      }
   }

   private NameAliasRegistry() {
   }
}
