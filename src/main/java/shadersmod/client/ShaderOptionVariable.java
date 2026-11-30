package shadersmod.client;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import optifine.Config;
import optifine.StrUtils;
import shadersmod.client.ShaderOption;
import shadersmod.client.Shaders;

public class ShaderOptionVariable extends ShaderOption {
   private static final Pattern PATTERN_VARIABLE = Pattern.compile("^\\s*#define\\s+(\\w+)\\s+(-?[0-9\\.Ff]+|\\w+)\\s*(//.*)?$");

   public ShaderOptionVariable(String s, String s1, String s2, String[] astring, String s3) {
      super(s, s1, s2, astring, s2, s3);
      this.setVisible(this.getValues().length > 1);
   }

   public String getSourceLine() {
      return "#define " + this.getName() + " " + this.getValue() + " // Shader option " + this.getValue();
   }

   public String getValueText(String s) {
      String s1 = Shaders.translate("prefix." + this.getName(), "");
      String s2 = super.getValueText(s);
      String s3 = Shaders.translate("suffix." + this.getName(), "");
      String s4 = s1 + s2 + s3;
      return s4;
   }

   public String getValueColor(String s) {
      String s1 = s.toLowerCase();
      return !s1.equals("false") && !s1.equals("off")?"\u00a7a":"\u00a7c";
   }

   public boolean matchesLine(String s) {
      Matcher matcher = PATTERN_VARIABLE.matcher(s);
      if(!matcher.matches()) {
         return false;
      } else {
         String s1 = matcher.group(1);
         return s1.matches(this.getName());
      }
   }

   public static ShaderOption parseOption(String s, String s1) {
      Matcher matcher = PATTERN_VARIABLE.matcher(s);
      if(!matcher.matches()) {
         return null;
      } else {
         String s2 = matcher.group(1);
         String s3 = matcher.group(2);
         String s4 = matcher.group(3);
         String s5 = StrUtils.getSegment(s4, "[", "]");
         if(s5 != null && s5.length() > 0) {
            s4 = s4.replace(s5, "").trim();
         }

         String[] astring = parseValues(s3, s5);
         if(s2 != null && s2.length() > 0) {
            s1 = StrUtils.removePrefix(s1, "/shaders/");
            ShaderOptionVariable shaderoptionvariable = new ShaderOptionVariable(s2, s4, s3, astring, s1);
            return shaderoptionvariable;
         } else {
            return null;
         }
      }
   }

   public static String[] parseValues(String s, String s1) {
      String[] astring = new String[]{s};
      if(s1 == null) {
         return astring;
      } else {
         s1 = s1.trim();
         s1 = StrUtils.removePrefix(s1, "[");
         s1 = StrUtils.removeSuffix(s1, "]");
         s1 = s1.trim();
         if(s1.length() <= 0) {
            return astring;
         } else {
            String[] astring1 = Config.tokenize(s1, " ");
            if(astring1.length <= 0) {
               return astring;
            } else {
               if(!Arrays.asList(astring1).contains(s)) {
                  astring1 = (String[])((String[])Config.addObjectToArray(astring1, s, 0));
               }

               return astring1;
            }
         }
      }
   }
}
