package shadersmod.client;

import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.CharArrayReader;
import java.io.CharArrayWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.optifine.entity.model.anim.ExpressionParser;
import net.optifine.entity.model.anim.ExpressionType;
import net.optifine.entity.model.anim.IExpression;
import net.optifine.entity.model.anim.ParseException;
import optifine.Config;
import optifine.StrUtils;
import shadersmod.client.IShaderPack;
import shadersmod.client.ScreenShaderOptions;
import shadersmod.client.ShaderMacros;
import shadersmod.client.ShaderOption;
import shadersmod.client.ShaderOptionProfile;
import shadersmod.client.ShaderOptionRest;
import shadersmod.client.ShaderOptionScreen;
import shadersmod.client.ShaderOptionSwitch;
import shadersmod.client.ShaderOptionSwitchConst;
import shadersmod.client.ShaderOptionVariable;
import shadersmod.client.ShaderOptionVariableConst;
import shadersmod.client.ShaderProfile;
import shadersmod.client.ShaderUtils;
import shadersmod.client.Shaders;
import shadersmod.common.SMCLog;
import shadersmod.uniform.CustomUniform;
import shadersmod.uniform.CustomUniforms;
import shadersmod.uniform.ShaderExpressionResolver;
import shadersmod.uniform.UniformType;

public class ShaderPackParser {
   private static final Pattern PATTERN_VERSION = Pattern.compile("^\\s*#version\\s+.*$");
   private static final Pattern PATTERN_INCLUDE = Pattern.compile("^\\s*#include\\s+\"([A-Za-z0-9_/\\.]+)\".*$");
   private static final Set<String> setConstNames = makeSetConstNames();

   public static ShaderOption[] parseShaderPackOptions(IShaderPack ishaderpack, String[] astring, List<Integer> list) {
      if(ishaderpack == null) {
         return new ShaderOption[0];
      } else {
         HashMap hashmap = new HashMap();
         collectShaderOptions(ishaderpack, "/shaders", astring, hashmap);
         Iterator iterator = list.iterator();

         while(iterator.hasNext()) {
            int i = ((Integer)iterator.next()).intValue();
            String s = "/shaders/world" + i;
            collectShaderOptions(ishaderpack, s, astring, hashmap);
         }

         Collection collection = hashmap.values();
         ShaderOption[] ashaderoption = (ShaderOption[])((ShaderOption[])collection.toArray(new ShaderOption[collection.size()]));
         Comparator comparator = new Comparator<ShaderOption>() {
            public int compare(ShaderOption shaderoption, ShaderOption shaderoption1) {
               return shaderoption.getName().compareToIgnoreCase(shaderoption1.getName());
            }
         };
         Arrays.sort(ashaderoption, comparator);
         return ashaderoption;
      }
   }

   private static void collectShaderOptions(IShaderPack ishaderpack, String s, String[] astring, Map<String, ShaderOption> map) {
      for(int i = 0; i < astring.length; ++i) {
         String s1 = astring[i];
         if(!s1.equals("")) {
            String s2 = s + "/" + s1 + ".vsh";
            String s3 = s + "/" + s1 + ".fsh";
            collectShaderOptions(ishaderpack, s2, map);
            collectShaderOptions(ishaderpack, s3, map);
         }
      }

   }

   private static void collectShaderOptions(IShaderPack ishaderpack, String s, Map<String, ShaderOption> map) {
      String[] astring = getLines(ishaderpack, s);

      for(int i = 0; i < astring.length; ++i) {
         String s1 = astring[i];
         ShaderOption shaderoption = getShaderOption(s1, s);
         if(shaderoption != null && !shaderoption.getName().startsWith(ShaderMacros.getPrefixMacro()) && (!shaderoption.checkUsed() || isOptionUsed(shaderoption, astring))) {
            String s2 = shaderoption.getName();
            ShaderOption shaderoption1 = (ShaderOption)map.get(s2);
            if(shaderoption1 != null) {
               if(!Config.equals(shaderoption1.getValueDefault(), shaderoption.getValueDefault())) {
                  Config.warn("Ambiguous shader option: " + shaderoption.getName());
                  Config.warn(" - in " + Config.arrayToString((Object[])shaderoption1.getPaths()) + ": " + shaderoption1.getValueDefault());
                  Config.warn(" - in " + Config.arrayToString((Object[])shaderoption.getPaths()) + ": " + shaderoption.getValueDefault());
                  shaderoption1.setEnabled(false);
               }

               if(shaderoption1.getDescription() == null || shaderoption1.getDescription().length() <= 0) {
                  shaderoption1.setDescription(shaderoption.getDescription());
               }

               shaderoption1.addPaths(shaderoption.getPaths());
            } else {
               map.put(s2, shaderoption);
            }
         }
      }

   }

   private static boolean isOptionUsed(ShaderOption shaderoption, String[] astring) {
      for(int i = 0; i < astring.length; ++i) {
         String s = astring[i];
         if(shaderoption.isUsedInLine(s)) {
            return true;
         }
      }

      return false;
   }

   private static String[] getLines(IShaderPack ishaderpack, String s) {
      try {
         ArrayList arraylist = new ArrayList();
         String s1 = loadFile(s, ishaderpack, 0, arraylist, 0);
         if(s1 == null) {
            return new String[0];
         } else {
            ByteArrayInputStream bytearrayinputstream = new ByteArrayInputStream(s1.getBytes());
            String[] astring = Config.readLines((InputStream)bytearrayinputstream);
            return astring;
         }
      } catch (IOException ioexception) {
         Config.dbg(ioexception.getClass().getName() + ": " + ioexception.getMessage());
         return new String[0];
      }
   }

   private static ShaderOption getShaderOption(String s, String s1) {
      ShaderOption shaderoption = null;
      if(shaderoption == null) {
         shaderoption = ShaderOptionSwitch.parseOption(s, s1);
      }

      if(shaderoption == null) {
         shaderoption = ShaderOptionVariable.parseOption(s, s1);
      }

      if(shaderoption != null) {
         return shaderoption;
      } else {
         if(shaderoption == null) {
            shaderoption = ShaderOptionSwitchConst.parseOption(s, s1);
         }

         if(shaderoption == null) {
            shaderoption = ShaderOptionVariableConst.parseOption(s, s1);
         }

         return shaderoption != null && setConstNames.contains(shaderoption.getName())?shaderoption:null;
      }
   }

   private static Set<String> makeSetConstNames() {
      HashSet hashset = new HashSet();
      hashset.add("shadowMapResolution");
      hashset.add("shadowMapFov");
      hashset.add("shadowDistance");
      hashset.add("shadowDistanceRenderMul");
      hashset.add("shadowIntervalSize");
      hashset.add("generateShadowMipmap");
      hashset.add("generateShadowColorMipmap");
      hashset.add("shadowHardwareFiltering");
      hashset.add("shadowHardwareFiltering0");
      hashset.add("shadowHardwareFiltering1");
      hashset.add("shadowtex0Mipmap");
      hashset.add("shadowtexMipmap");
      hashset.add("shadowtex1Mipmap");
      hashset.add("shadowcolor0Mipmap");
      hashset.add("shadowColor0Mipmap");
      hashset.add("shadowcolor1Mipmap");
      hashset.add("shadowColor1Mipmap");
      hashset.add("shadowtex0Nearest");
      hashset.add("shadowtexNearest");
      hashset.add("shadow0MinMagNearest");
      hashset.add("shadowtex1Nearest");
      hashset.add("shadow1MinMagNearest");
      hashset.add("shadowcolor0Nearest");
      hashset.add("shadowColor0Nearest");
      hashset.add("shadowColor0MinMagNearest");
      hashset.add("shadowcolor1Nearest");
      hashset.add("shadowColor1Nearest");
      hashset.add("shadowColor1MinMagNearest");
      hashset.add("wetnessHalflife");
      hashset.add("drynessHalflife");
      hashset.add("eyeBrightnessHalflife");
      hashset.add("centerDepthHalflife");
      hashset.add("sunPathRotation");
      hashset.add("ambientOcclusionLevel");
      hashset.add("superSamplingLevel");
      hashset.add("noiseTextureResolution");
      return hashset;
   }

   public static ShaderProfile[] parseProfiles(Properties properties, ShaderOption[] ashaderoption) {
      String s = "profile.";
      ArrayList arraylist = new ArrayList();

      for(String s1 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         if(s1.startsWith(s)) {
            String s2 = s1.substring(s.length());
            properties.getProperty(s1);
            HashSet hashset = new HashSet();
            ShaderProfile shaderprofile = parseProfile(s2, properties, hashset, ashaderoption);
            if(shaderprofile != null) {
               arraylist.add(shaderprofile);
            }
         }
      }

      if(arraylist.size() <= 0) {
         return null;
      } else {
         ShaderProfile[] ashaderprofile = (ShaderProfile[])((ShaderProfile[])arraylist.toArray(new ShaderProfile[arraylist.size()]));
         return ashaderprofile;
      }
   }

   public static Set<String> parseOptionSliders(Properties properties, ShaderOption[] ashaderoption) {
      HashSet hashset = new HashSet();
      String s = properties.getProperty("sliders");
      if(s == null) {
         return hashset;
      } else {
         String[] astring = Config.tokenize(s, " ");

         for(int i = 0; i < astring.length; ++i) {
            String s1 = astring[i];
            ShaderOption shaderoption = ShaderUtils.getShaderOption(s1, ashaderoption);
            if(shaderoption == null) {
               Config.warn("Invalid shader option: " + s1);
            } else {
               hashset.add(s1);
            }
         }

         return hashset;
      }
   }

   private static ShaderProfile parseProfile(String s, Properties properties, Set<String> set, ShaderOption[] ashaderoption) {
      String s1 = "profile.";
      String s2 = s1 + s;
      if(set.contains(s2)) {
         Config.warn("[Shaders] Profile already parsed: " + s);
         return null;
      } else {
         set.add(s);
         ShaderProfile shaderprofile = new ShaderProfile(s);
         String s3 = properties.getProperty(s2);
         String[] astring = Config.tokenize(s3, " ");

         for(int i = 0; i < astring.length; ++i) {
            String s4 = astring[i];
            if(s4.startsWith(s1)) {
               String s5 = s4.substring(s1.length());
               ShaderProfile shaderprofile1 = parseProfile(s5, properties, set, ashaderoption);
               if(shaderprofile != null) {
                  shaderprofile.addOptionValues(shaderprofile1);
                  shaderprofile.addDisabledPrograms(shaderprofile1.getDisabledPrograms());
               }
            } else {
               String[] astring1 = Config.tokenize(s4, ":=");
               if(astring1.length == 1) {
                  String s8 = astring1[0];
                  boolean flag = true;
                  if(s8.startsWith("!")) {
                     flag = false;
                     s8 = s8.substring(1);
                  }

                  String s6 = "program.";
                  if(s8.startsWith(s6)) {
                     String s7 = s8.substring(s6.length());
                     if(!Shaders.isProgramPath(s7)) {
                        Config.warn("Invalid program: " + s7 + " in profile: " + shaderprofile.getName());
                     } else if(flag) {
                        shaderprofile.removeDisabledProgram(s7);
                     } else {
                        shaderprofile.addDisabledProgram(s7);
                     }
                  } else {
                     ShaderOption shaderoption1 = ShaderUtils.getShaderOption(s8, ashaderoption);
                     if(!(shaderoption1 instanceof ShaderOptionSwitch)) {
                        Config.warn("[Shaders] Invalid option: " + s8);
                     } else {
                        shaderprofile.addOptionValue(s8, String.valueOf(flag));
                        shaderoption1.setVisible(true);
                     }
                  }
               } else if(astring1.length != 2) {
                  Config.warn("[Shaders] Invalid option value: " + s4);
               } else {
                  String s9 = astring1[0];
                  String s10 = astring1[1];
                  ShaderOption shaderoption = ShaderUtils.getShaderOption(s9, ashaderoption);
                  if(shaderoption == null) {
                     Config.warn("[Shaders] Invalid option: " + s4);
                  } else if(!shaderoption.isValidValue(s10)) {
                     Config.warn("[Shaders] Invalid value: " + s4);
                  } else {
                     shaderoption.setVisible(true);
                     shaderprofile.addOptionValue(s9, s10);
                  }
               }
            }
         }

         return shaderprofile;
      }
   }

   public static Map<String, ScreenShaderOptions> parseGuiScreens(Properties properties, ShaderProfile[] ashaderprofile, ShaderOption[] ashaderoption) {
      HashMap hashmap = new HashMap();
      parseGuiScreen("screen", properties, hashmap, ashaderprofile, ashaderoption);
      return hashmap.isEmpty()?null:hashmap;
   }

   private static boolean parseGuiScreen(String s, Properties properties, Map<String, ScreenShaderOptions> map, ShaderProfile[] ashaderprofile, ShaderOption[] ashaderoption) {
      String s1 = properties.getProperty(s);
      if(s1 == null) {
         return false;
      } else {
         ArrayList arraylist = new ArrayList();
         HashSet hashset = new HashSet();
         String[] astring = Config.tokenize(s1, " ");

         for(int i = 0; i < astring.length; ++i) {
            String s2 = astring[i];
            if(s2.equals("<empty>")) {
               arraylist.add(null);
            } else if(hashset.contains(s2)) {
               Config.warn("[Shaders] Duplicate option: " + s2 + ", key: " + s);
            } else {
               hashset.add(s2);
               if(s2.equals("<profile>")) {
                  if(ashaderprofile == null) {
                     Config.warn("[Shaders] Option profile can not be used, no profiles defined: " + s2 + ", key: " + s);
                  } else {
                     ShaderOptionProfile shaderoptionprofile = new ShaderOptionProfile(ashaderprofile, ashaderoption);
                     arraylist.add(shaderoptionprofile);
                  }
               } else if(s2.equals("*")) {
                  ShaderOptionRest shaderoptionrest = new ShaderOptionRest("<rest>");
                  arraylist.add(shaderoptionrest);
               } else if(s2.startsWith("[") && s2.endsWith("]")) {
                  String s4 = StrUtils.removePrefixSuffix(s2, "[", "]");
                  if(!s4.matches("^[a-zA-Z0-9_]+$")) {
                     Config.warn("[Shaders] Invalid screen: " + s2 + ", key: " + s);
                  } else if(!parseGuiScreen("screen." + s4, properties, map, ashaderprofile, ashaderoption)) {
                     Config.warn("[Shaders] Invalid screen: " + s2 + ", key: " + s);
                  } else {
                     ShaderOptionScreen shaderoptionscreen = new ShaderOptionScreen(s4);
                     arraylist.add(shaderoptionscreen);
                  }
               } else {
                  ShaderOption shaderoption = ShaderUtils.getShaderOption(s2, ashaderoption);
                  if(shaderoption == null) {
                     Config.warn("[Shaders] Invalid option: " + s2 + ", key: " + s);
                     arraylist.add(null);
                  } else {
                     shaderoption.setVisible(true);
                     arraylist.add(shaderoption);
                  }
               }
            }
         }

         ShaderOption[] ashaderoption1 = (ShaderOption[])((ShaderOption[])arraylist.toArray(new ShaderOption[arraylist.size()]));
         String s3 = properties.getProperty(s + ".columns");
         int j = Config.parseInt(s3, 2);
         ScreenShaderOptions screenshaderoptions = new ScreenShaderOptions(s, ashaderoption1, j);
         map.put(s, screenshaderoptions);
         return true;
      }
   }

   public static BufferedReader resolveIncludes(BufferedReader bufferedreader, String s, IShaderPack ishaderpack, int i, List<String> list, int j) throws IOException {
      String s1 = "/";
      int k = s.lastIndexOf("/");
      if(k >= 0) {
         s1 = s.substring(0, k);
      }

      CharArrayWriter chararraywriter = new CharArrayWriter();
      int l = -1;
      LinkedHashSet linkedhashset = new LinkedHashSet();
      int i1 = 1;

      while(true) {
         String s2 = bufferedreader.readLine();
         if(s2 == null) {
            char[] achar = chararraywriter.toCharArray();
            if(l >= 0 && linkedhashset.size() > 0) {
               StringBuilder stringbuilder = new StringBuilder();

               for(String s8 : (Iterable<String>)(Iterable<?>)linkedhashset) {
                  stringbuilder.append("#define ");
                  stringbuilder.append(s8);
                  stringbuilder.append("\n");
               }

               String s7 = stringbuilder.toString();
               StringBuilder stringbuilder1 = new StringBuilder(new String(achar));
               stringbuilder1.insert(l, s7);
               String s11 = stringbuilder1.toString();
               achar = s11.toCharArray();
            }

            CharArrayReader chararrayreader = new CharArrayReader(achar);
            return new BufferedReader(chararrayreader);
         }

         if(l < 0) {
            Matcher matcher = PATTERN_VERSION.matcher(s2);
            if(matcher.matches()) {
               String s3 = ShaderMacros.getMacroLines();
               String s4 = s2 + "\n" + s3;
               String s5 = "#line " + (i1 + 1) + " " + i;
               s2 = s4 + s5;
               l = chararraywriter.size() + s4.length();
            }
         }

         Matcher matcher1 = PATTERN_INCLUDE.matcher(s2);
         if(matcher1.matches()) {
            String s6 = matcher1.group(1);
            boolean flag = s6.startsWith("/");
            String s9 = flag?"/shaders" + s6:s1 + "/" + s6;
            if(!list.contains(s9)) {
               list.add(s9);
            }

            int j1 = list.indexOf(s9) + 1;
            s2 = loadFile(s9, ishaderpack, j1, list, j);
            if(s2 == null) {
               throw new IOException("Included file not found: " + s);
            }

            if(s2.endsWith("\n")) {
               s2 = s2.substring(0, s2.length() - 1);
            }

            s2 = "#line 1 " + j1 + "\n" + s2 + "\n" + "#line " + (i1 + 1) + " " + i;
         }

         if(l >= 0 && s2.contains(ShaderMacros.getPrefixMacro())) {
            String[] astring = findExtensions(s2, ShaderMacros.getExtensions());

            for(int k1 = 0; k1 < astring.length; ++k1) {
               String s10 = astring[k1];
               linkedhashset.add(s10);
            }
         }

         chararraywriter.write(s2);
         chararraywriter.write("\n");
         ++i1;
      }
   }

   private static String[] findExtensions(String s, String[] astring) {
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < astring.length; ++i) {
         String s1 = astring[i];
         if(s.contains(s1)) {
            arraylist.add(s1);
         }
      }

      String[] astring1 = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
      return astring1;
   }

   private static String loadFile(String s, IShaderPack ishaderpack, int i, List<String> list, int j) throws IOException {
      if(j >= 10) {
         throw new IOException("#include depth exceeded: " + j + ", file: " + s);
      } else {
         ++j;
         InputStream inputstream = ishaderpack.getResourceAsStream(s);
         if(inputstream == null) {
            return null;
         } else {
            InputStreamReader inputstreamreader = new InputStreamReader(inputstream, "ASCII");
            BufferedReader bufferedreader = new BufferedReader(inputstreamreader);
            bufferedreader = resolveIncludes(bufferedreader, s, ishaderpack, i, list, j);
            CharArrayWriter chararraywriter = new CharArrayWriter();

            while(true) {
               String s1 = bufferedreader.readLine();
               if(s1 == null) {
                  return chararraywriter.toString();
               }

               chararraywriter.write(s1);
               chararraywriter.write("\n");
            }
         }
      }
   }

   public static CustomUniforms parseCustomUniforms(Properties properties) {
      String s = "uniform";
      String s1 = "variable";
      String s2 = s + ".";
      String s3 = s1 + ".";
      HashMap hashmap = new HashMap();
      ArrayList arraylist = new ArrayList();

      for(String s4 : (Iterable<String>)(Iterable<?>)properties.keySet()) {
         String[] astring = Config.tokenize(s4, ".");
         if(astring.length == 3) {
            String s5 = astring[0];
            String s6 = astring[1];
            String s7 = astring[2];
            String s8 = properties.getProperty(s4).trim();
            if(hashmap.containsKey(s7)) {
               SMCLog.warning("Expression already defined: " + s7);
            } else if(s5.equals(s) || s5.equals(s1)) {
               SMCLog.info("Custom " + s5 + ": " + s7);
               CustomUniform customuniform = parseCustomUniform(s5, s7, s6, s8, hashmap);
               if(customuniform != null) {
                  hashmap.put(s7, customuniform.getExpression());
                  if(!s5.equals(s1)) {
                     arraylist.add(customuniform);
                  }
               }
            }
         }
      }

      if(arraylist.size() <= 0) {
         return null;
      } else {
         CustomUniform[] acustomuniform = (CustomUniform[])((CustomUniform[])arraylist.toArray(new CustomUniform[arraylist.size()]));
         CustomUniforms customuniforms = new CustomUniforms(acustomuniform);
         return customuniforms;
      }
   }

   private static CustomUniform parseCustomUniform(String s, String s1, String s2, String s3, Map<String, IExpression> map) {
      try {
         UniformType uniformtype = UniformType.parse(s2);
         if(uniformtype == null) {
            SMCLog.warning("Unknown " + s + " type: " + uniformtype);
            return null;
         } else {
            ShaderExpressionResolver shaderexpressionresolver = new ShaderExpressionResolver(map);
            ExpressionParser expressionparser = new ExpressionParser(shaderexpressionresolver);
            IExpression iexpression = expressionparser.parse(s3);
            ExpressionType expressiontype = iexpression.getExpressionType();
            if(!uniformtype.matchesExpressionType(expressiontype)) {
               SMCLog.warning("Expression type does not match " + s + " type, expression: " + expressiontype + ", " + s + ": " + uniformtype + " " + s1);
               return null;
            } else {
               CustomUniform customuniform = new CustomUniform(s1, uniformtype, iexpression);
               return customuniform;
            }
         }
      } catch (ParseException parseexception) {
         SMCLog.warning(parseexception.getClass().getName() + ": " + parseexception.getMessage());
         return null;
      }
   }
}
