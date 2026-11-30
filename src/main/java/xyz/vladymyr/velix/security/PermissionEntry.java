package xyz.vladymyr.velix.security;

import java.util.Collections;
import java.util.Set;
import java.util.regex.Pattern;

public final class PermissionEntry {
   private final Set<String> entries;
   private final boolean wildcard;
   private final String name;
   public static final PermissionEntry ROOT = new PermissionEntry("root", Collections.singleton("*"));

   public String getName() {
      return this.name;
   }

   public boolean matches(String string) {
      if (!this.wildcard && !this.entries.contains(string) && !string.equals("*")) {
         String[] var3 = string.split(Pattern.quote("."));

         for (String var5 : this.entries) {
            String[] var6 = var5.split(Pattern.quote("."));

            for (int var7 = 0; var7 < var3.length && var7 < var6.length; var7++) {
               String var8 = var3[var7];
               String var9 = var6[var7];
               if (!var8.equals(var9) && !var9.equals("*")) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return true;
      }
   }

   public PermissionEntry(String string, Set<String> set) {
      this.name = string;
      this.entries = set;
      this.wildcard = set.contains("*");
   }

   public Set<String> getEntries() {
      return this.entries;
   }
}
