package shadersmod.client;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import optifine.StrUtils;
import shadersmod.client.ShaderOption;
import shadersmod.client.ShaderOptionSwitch;

public class ShaderOptionSwitchConst extends ShaderOptionSwitch {
   private static final Pattern PATTERN_CONST = Pattern.compile("^\\s*const\\s*bool\\s*([A-Za-z0-9_]+)\\s*=\\s*(true|false)\\s*;\\s*(//.*)?$");

   public ShaderOptionSwitchConst(String s, String s1, String s2, String s3) {
      super(s, s1, s2, s3);
   }

   public String getSourceLine() {
      return "const bool " + this.getName() + " = " + this.getValue() + "; // Shader option " + this.getValue();
   }

   public static ShaderOption parseOption(String s, String s1) {
      Matcher matcher = PATTERN_CONST.matcher(s);
      if(!matcher.matches()) {
         return null;
      } else {
         String s2 = matcher.group(1);
         String s3 = matcher.group(2);
         String s4 = matcher.group(3);
         if(s2 != null && s2.length() > 0) {
            s1 = StrUtils.removePrefix(s1, "/shaders/");
            ShaderOptionSwitchConst shaderoptionswitchconst = new ShaderOptionSwitchConst(s2, s4, s3, s1);
            shaderoptionswitchconst.setVisible(false);
            return shaderoptionswitchconst;
         } else {
            return null;
         }
      }
   }

   public boolean matchesLine(String s) {
      Matcher matcher = PATTERN_CONST.matcher(s);
      if(!matcher.matches()) {
         return false;
      } else {
         String s1 = matcher.group(1);
         return s1.matches(this.getName());
      }
   }

   public boolean checkUsed() {
      return false;
   }
}
