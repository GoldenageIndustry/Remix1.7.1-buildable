package shadersmod.client;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import shadersmod.client.ShaderLine;

public class ShaderParser {
   public static Pattern PATTERN_UNIFORM = Pattern.compile("\\s*uniform\\s+\\w+\\s+(\\w+).*");
   public static Pattern PATTERN_ATTRIBUTE = Pattern.compile("\\s*attribute\\s+\\w+\\s+(\\w+).*");
   public static Pattern PATTERN_CONST_INT = Pattern.compile("\\s*const\\s+int\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*");
   public static Pattern PATTERN_CONST_FLOAT = Pattern.compile("\\s*const\\s+float\\s+(\\w+)\\s*=\\s*([-+.\\w]+)\\s*;.*");
   public static Pattern PATTERN_CONST_BOOL = Pattern.compile("\\s*const\\s+bool\\s+(\\w+)\\s*=\\s*(\\w+)\\s*;.*");
   public static Pattern PATTERN_PROPERTY = Pattern.compile("\\s*(/\\*|//)?\\s*([A-Z]+):\\s*(\\w+)\\s*(\\*/.*|\\s*)");
   public static Pattern PATTERN_DEFERRED_FSH = Pattern.compile(".*deferred[0-9]?\\.fsh");
   public static Pattern PATTERN_COMPOSITE_FSH = Pattern.compile(".*composite[0-9]?\\.fsh");
   public static Pattern PATTERN_FINAL_FSH = Pattern.compile(".*final\\.fsh");
   public static Pattern PATTERN_DRAW_BUFFERS = Pattern.compile("[0-7N]*");

   public static ShaderLine parseLine(String s) {
      Matcher matcher = PATTERN_UNIFORM.matcher(s);
      if(matcher.matches()) {
         return new ShaderLine(1, matcher.group(1), "", s);
      } else {
         Matcher matcher1 = PATTERN_ATTRIBUTE.matcher(s);
         if(matcher1.matches()) {
            return new ShaderLine(2, matcher1.group(1), "", s);
         } else {
            Matcher matcher2 = PATTERN_PROPERTY.matcher(s);
            if(matcher2.matches()) {
               return new ShaderLine(6, matcher2.group(2), matcher2.group(3), s);
            } else {
               Matcher matcher3 = PATTERN_CONST_INT.matcher(s);
               if(matcher3.matches()) {
                  return new ShaderLine(3, matcher3.group(1), matcher3.group(2), s);
               } else {
                  Matcher matcher4 = PATTERN_CONST_FLOAT.matcher(s);
                  if(matcher4.matches()) {
                     return new ShaderLine(4, matcher4.group(1), matcher4.group(2), s);
                  } else {
                     Matcher matcher5 = PATTERN_CONST_BOOL.matcher(s);
                     return matcher5.matches()?new ShaderLine(5, matcher5.group(1), matcher5.group(2), s):null;
                  }
               }
            }
         }
      }
   }

   public static int getIndex(String s, String s1, int i, int j) {
      if(s.length() != s1.length() + 1) {
         return -1;
      } else if(!s.startsWith(s1)) {
         return -1;
      } else {
         int k = s.charAt(s1.length()) - 48;
         return k >= i && k <= j?k:-1;
      }
   }

   public static int getShadowDepthIndex(String s) {
      return s.equals("shadow")?0:(s.equals("watershadow")?1:getIndex(s, "shadowtex", 0, 1));
   }

   public static int getShadowColorIndex(String s) {
      return s.equals("shadowcolor")?0:getIndex(s, "shadowcolor", 0, 1);
   }

   public static int getDepthIndex(String s) {
      return getIndex(s, "depthtex", 0, 2);
   }

   public static int getColorIndex(String s) {
      int i = getIndex(s, "gaux", 1, 4);
      return i > 0?i + 3:getIndex(s, "colortex", 4, 7);
   }

   public static boolean isDeferred(String s) {
      return PATTERN_DEFERRED_FSH.matcher(s).matches();
   }

   public static boolean isComposite(String s) {
      return PATTERN_COMPOSITE_FSH.matcher(s).matches();
   }

   public static boolean isFinal(String s) {
      return PATTERN_FINAL_FSH.matcher(s).matches();
   }

   public static boolean isValidDrawBuffers(String s) {
      return PATTERN_DRAW_BUFFERS.matcher(s).matches();
   }
}
