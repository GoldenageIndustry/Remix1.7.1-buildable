package shadersmod.client;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import optifine.StrUtils;
import shadersmod.client.ShaderOption;
import shadersmod.client.ShaderOptionVariable;

public class ShaderOptionVariableConst extends ShaderOptionVariable {
   private String type = null;
   private static final Pattern PATTERN_CONST = Pattern.compile("^\\s*const\\s*(float|int)\\s*([A-Za-z0-9_]+)\\s*=\\s*(-?[0-9\\.]+f?F?)\\s*;\\s*(//.*)?$");

   public ShaderOptionVariableConst(String s, String s1, String s2, String s3, String[] astring, String s4) {
      super(s, s2, s3, astring, s4);
      this.type = s1;
   }

   public String getSourceLine() {
      return "const " + this.type + " " + this.getName() + " = " + this.getValue() + "; // Shader option " + this.getValue();
   }

   public boolean matchesLine(String s) {
      Matcher matcher = PATTERN_CONST.matcher(s);
      if(!matcher.matches()) {
         return false;
      } else {
         String s1 = matcher.group(2);
         return s1.matches(this.getName());
      }
   }

   public static ShaderOption parseOption(String s, String s1) {
      Matcher matcher = PATTERN_CONST.matcher(s);
      if(!matcher.matches()) {
         return null;
      } else {
         String s2 = matcher.group(1);
         String s3 = matcher.group(2);
         String s4 = matcher.group(3);
         String s5 = matcher.group(4);
         String s6 = StrUtils.getSegment(s5, "[", "]");
         if(s6 != null && s6.length() > 0) {
            s5 = s5.replace(s6, "").trim();
         }

         String[] astring = parseValues(s4, s6);
         if(s3 != null && s3.length() > 0) {
            s1 = StrUtils.removePrefix(s1, "/shaders/");
            ShaderOptionVariableConst shaderoptionvariableconst = new ShaderOptionVariableConst(s3, s2, s5, s4, astring, s1);
            return shaderoptionvariableconst;
         } else {
            return null;
         }
      }
   }
}
