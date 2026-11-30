package shadersmod.client;

import java.util.Arrays;
import java.util.List;
import optifine.Config;
import optifine.StrUtils;
import shadersmod.client.Shaders;

public abstract class ShaderOption {
   private String name = null;
   private String description = null;
   private String value = null;
   private String[] values = null;
   private String valueDefault = null;
   private String[] paths = null;
   private boolean enabled = true;
   private boolean visible = true;
   public static final String COLOR_GREEN = "\u00a7a";
   public static final String COLOR_RED = "\u00a7c";
   public static final String COLOR_BLUE = "\u00a79";

   public ShaderOption(String s, String s1, String s2, String[] astring, String s3, String s4) {
      this.name = s;
      this.description = s1;
      this.value = s2;
      this.values = astring;
      this.valueDefault = s3;
      if(s4 != null) {
         this.paths = new String[]{s4};
      }

   }

   public String getName() {
      return this.name;
   }

   public String getDescription() {
      return this.description;
   }

   public String getDescriptionText() {
      String s = Config.normalize(this.description);
      s = StrUtils.removePrefix(s, "//");
      s = Shaders.translate("option." + this.getName() + ".comment", s);
      return s;
   }

   public void setDescription(String s) {
      this.description = s;
   }

   public String getValue() {
      return this.value;
   }

   public boolean setValue(String s) {
      int i = getIndex(s, this.values);
      if(i < 0) {
         return false;
      } else {
         this.value = s;
         return true;
      }
   }

   public String getValueDefault() {
      return this.valueDefault;
   }

   public void resetValue() {
      this.value = this.valueDefault;
   }

   public void nextValue() {
      int i = getIndex(this.value, this.values);
      if(i >= 0) {
         i = (i + 1) % this.values.length;
         this.value = this.values[i];
      }
   }

   public void prevValue() {
      int i = getIndex(this.value, this.values);
      if(i >= 0) {
         i = (i - 1 + this.values.length) % this.values.length;
         this.value = this.values[i];
      }
   }

   private static int getIndex(String s, String[] astring) {
      for(int i = 0; i < astring.length; ++i) {
         String s1 = astring[i];
         if(s1.equals(s)) {
            return i;
         }
      }

      return -1;
   }

   public String[] getPaths() {
      return this.paths;
   }

   public void addPaths(String[] astring) {
      List list = Arrays.asList(this.paths);

      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         if(!list.contains(s)) {
            this.paths = (String[])((String[])Config.addObjectToArray(this.paths, s));
         }
      }

   }

   public boolean isEnabled() {
      return this.enabled;
   }

   public void setEnabled(boolean flag) {
      this.enabled = flag;
   }

   public boolean isChanged() {
      return !Config.equals(this.value, this.valueDefault);
   }

   public boolean isVisible() {
      return this.visible;
   }

   public void setVisible(boolean flag) {
      this.visible = flag;
   }

   public boolean isValidValue(String s) {
      return getIndex(s, this.values) >= 0;
   }

   public String getNameText() {
      return Shaders.translate("option." + this.name, this.name);
   }

   public String getValueText(String s) {
      return Shaders.translate("value." + this.name + "." + s, s);
   }

   public String getValueColor(String var1) {
      return "";
   }

   public boolean matchesLine(String var1) {
      return false;
   }

   public boolean checkUsed() {
      return false;
   }

   public boolean isUsedInLine(String var1) {
      return false;
   }

   public String getSourceLine() {
      return null;
   }

   public String[] getValues() {
      return (String[])this.values.clone();
   }

   public float getIndexNormalized() {
      if(this.values.length <= 1) {
         return 0.0F;
      } else {
         int i = getIndex(this.value, this.values);
         if(i < 0) {
            return 0.0F;
         } else {
            float f = 1.0F * (float)i / ((float)this.values.length - 1.0F);
            return f;
         }
      }
   }

   public void setIndexNormalized(float f) {
      if(this.values.length > 1) {
         f = Config.limit(f, 0.0F, 1.0F);
         int i = Math.round(f * (float)(this.values.length - 1));
         this.value = this.values[i];
      }
   }

   public String toString() {
      return "" + this.name + ", value: " + this.value + ", valueDefault: " + this.valueDefault + ", paths: " + Config.arrayToString((Object[])this.paths);
   }
}
