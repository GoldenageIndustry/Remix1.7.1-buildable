package shadersmod.client;

import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import optifine.Config;
import shadersmod.client.Shaders;
import shadersmod.common.SMCLog;

public class ShadersBuiltIn {
   public static Reader getShaderReader(String s) {
      return s.endsWith("/deferred_last.vsh")?getCompositeShaderReader(true, true):(s.endsWith("/composite_last.vsh")?getCompositeShaderReader(false, true):(s.endsWith("/deferred_last.fsh")?getCompositeShaderReader(true, false):(s.endsWith("/composite_last.fsh")?getCompositeShaderReader(false, false):null)));
   }

   private static Reader getCompositeShaderReader(boolean flag, boolean flag1) {
      if(!hasDeferredPrograms() && !hasSkipClear()) {
         return null;
      } else {
         int[] aint = getLastFlipBuffers(flag);
         if(aint == null) {
            return null;
         } else {
            if(!flag1) {
               String s = flag?"deferred":"composite";
               SMCLog.info("flipped buffers after " + s + ": " + Config.arrayToString(aint));
            }

            String s1;
            if(flag1) {
               s1 = getCompositeVertexShader(aint);
            } else {
               s1 = getCompositeFragmentShader(aint);
            }

            return new StringReader(s1);
         }
      }
   }

   private static Reader getCompositeFragmentShaderReader(boolean flag) {
      if(!hasDeferredPrograms() && !hasSkipClear()) {
         return null;
      } else {
         int[] aint = getLastFlipBuffers(flag);
         if(aint == null) {
            return null;
         } else {
            String s = getCompositeFragmentShader(aint);
            return new StringReader(s);
         }
      }
   }

   private static boolean hasDeferredPrograms() {
      for(int i = 33; i < 41; ++i) {
         if(Shaders.programsID[i] != 0) {
            return true;
         }
      }

      return false;
   }

   private static boolean hasSkipClear() {
      for(int i = 0; i < Shaders.gbuffersClear.length; ++i) {
         if(!Shaders.gbuffersClear[i]) {
            return true;
         }
      }

      return false;
   }

   private static String getCompositeVertexShader(int[] var0) {
      ArrayList arraylist = new ArrayList();
      arraylist.add("#version 120                        ");
      arraylist.add("varying vec2 texcoord;              ");
      arraylist.add("void main()                         ");
      arraylist.add("{                                   ");
      arraylist.add("  gl_Position = ftransform();       ");
      arraylist.add("  texcoord = gl_MultiTexCoord0.xy;  ");
      arraylist.add("}                                   ");
      return Config.listToString(arraylist, "\n");
   }

   private static String getCompositeFragmentShader(int[] aint) {
      ArrayList arraylist = new ArrayList();
      String s = Config.arrayToString(aint, "");
      arraylist.add("#version 120                                           ");

      for(int i = 0; i < aint.length; ++i) {
         arraylist.add("uniform sampler2D colortex" + aint[i] + ";        ");
      }

      arraylist.add("varying vec2 texcoord;                                 ");
      arraylist.add("/* DRAWBUFFERS:" + s + " */                  ");
      arraylist.add("void main()                                            ");
      arraylist.add("{                                                      ");

      for(int j = 0; j < aint.length; ++j) {
         arraylist.add("  gl_FragData[" + j + "] = texture2D(colortex" + aint[j] + ", texcoord);     ");
      }

      arraylist.add("}                                                      ");
      return Config.listToString(arraylist, "\n");
   }

   private static int[] getLastFlipBuffers(boolean flag) {
      return flag?getLastFlipBuffers(33, 8):getLastFlipBuffers(21, 8);
   }

   private static int[] getLastFlipBuffers(int i, int j) {
      ArrayList arraylist = new ArrayList();
      boolean[] aboolean = new boolean[8];

      for(int k = i; k < i + j; ++k) {
         if(Shaders.programsID[k] != 0) {
            boolean[] aboolean1 = getProgramTogglesTexture(k);

            for(int l = 0; l < aboolean1.length; ++l) {
               boolean flag = aboolean1[l];
               if(flag) {
                  aboolean[l] = !aboolean[l];
               }
            }
         }
      }

      for(int i1 = 0; i1 < aboolean.length; ++i1) {
         boolean flag1 = aboolean[i1];
         if(flag1) {
            arraylist.add(new Integer(i1));
         }
      }

      if(arraylist.isEmpty()) {
         return null;
      } else {
         Integer[] ainteger = (Integer[])arraylist.toArray(new Integer[arraylist.size()]);
         return Config.toPrimitive(ainteger);
      }
   }

   private static boolean[] getProgramTogglesTexture(int i) {
      boolean[] aboolean = new boolean[8];
      String s = Shaders.programsDrawBufSettings[i];
      if(s == null) {
         return aboolean;
      } else {
         for(int j = 0; j < s.length(); ++j) {
            char c0 = s.charAt(j);
            int k = c0 - 48;
            if(k >= 0 && k < aboolean.length) {
               aboolean[k] = true;
            }
         }

         return aboolean;
      }
   }
}
