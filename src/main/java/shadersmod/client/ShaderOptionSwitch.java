package shadersmod.client;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import optifine.Config;
import optifine.Lang;
import optifine.StrUtils;
import shadersmod.client.ShaderOption;

public class ShaderOptionSwitch extends ShaderOption {
   private static final Pattern PATTERN_DEFINE = Pattern.compile("^\\s*(//)?\\s*#define\\s+([A-Za-z0-9_]+)\\s*(//.*)?$");
   private static final Pattern PATTERN_IFDEF = Pattern.compile("^\\s*#if(n)?def\\s+([A-Za-z0-9_]+)(\\s*)?$");

   public ShaderOptionSwitch(String s, String s1, String s2, String s3) {
      super(s, s1, s2, new String[]{"false", "true"}, s2, s3);
   }

   public String getSourceLine() {
      return isTrue(this.getValue())?"#define " + this.getName() + " // Shader option ON":"//#define " + this.getName() + " // Shader option OFF";
   }

   public String getValueText(String s) {
      String s1 = super.getValueText(s);
      return s1 != s?s1:(isTrue(s)?Lang.getOn():Lang.getOff());
   }

   public String getValueColor(String s) {
      return isTrue(s)?"\u00a7a":"\u00a7c";
   }

   public static ShaderOption parseOption(String s, String s1) {
      Matcher matcher = PATTERN_DEFINE.matcher(s);
      if(!matcher.matches()) {
         return null;
      } else {
         String s2 = matcher.group(1);
         String s3 = matcher.group(2);
         String s4 = matcher.group(3);
         if(s3 != null && s3.length() > 0) {
            boolean flag = Config.equals(s2, "//");
            boolean flag1 = !flag;
            s1 = StrUtils.removePrefix(s1, "/shaders/");
            ShaderOptionSwitch shaderoptionswitch = new ShaderOptionSwitch(s3, s4, String.valueOf(flag1), s1);
            return shaderoptionswitch;
         } else {
            return null;
         }
      }
   }

   public boolean matchesLine(String s) {
      Matcher matcher = PATTERN_DEFINE.matcher(s);
      if(!matcher.matches()) {
         return false;
      } else {
         String s1 = matcher.group(2);
         return s1.matches(this.getName());
      }
   }

   public boolean checkUsed() {
      return true;
   }

   public boolean isUsedInLine(String s) {
      Matcher matcher = PATTERN_IFDEF.matcher(s);
      if(matcher.matches()) {
         String s1 = matcher.group(2);
         if(s1.equals(this.getName())) {
            return true;
         }
      }

      return false;
   }

   public static boolean isTrue(String s) {
      return Boolean.valueOf(s).booleanValue();
   }
}
