package shadersmod.client;

import optifine.Config;
import shadersmod.client.ShaderOption;
import shadersmod.client.ShaderProfile;

public class ShaderUtils {
   public static ShaderOption getShaderOption(String s, ShaderOption[] ashaderoption) {
      if(ashaderoption == null) {
         return null;
      } else {
         for(int i = 0; i < ashaderoption.length; ++i) {
            ShaderOption shaderoption = ashaderoption[i];
            if(shaderoption.getName().equals(s)) {
               return shaderoption;
            }
         }

         return null;
      }
   }

   public static ShaderProfile detectProfile(ShaderProfile[] ashaderprofile, ShaderOption[] ashaderoption, boolean flag) {
      if(ashaderprofile == null) {
         return null;
      } else {
         for(int i = 0; i < ashaderprofile.length; ++i) {
            ShaderProfile shaderprofile = ashaderprofile[i];
            if(matchProfile(shaderprofile, ashaderoption, flag)) {
               return shaderprofile;
            }
         }

         return null;
      }
   }

   public static boolean matchProfile(ShaderProfile shaderprofile, ShaderOption[] ashaderoption, boolean flag) {
      if(shaderprofile == null) {
         return false;
      } else if(ashaderoption == null) {
         return false;
      } else {
         String[] astring = shaderprofile.getOptions();

         for(int i = 0; i < astring.length; ++i) {
            String s = astring[i];
            ShaderOption shaderoption = getShaderOption(s, ashaderoption);
            if(shaderoption != null) {
               String s1 = flag?shaderoption.getValueDefault():shaderoption.getValue();
               String s2 = shaderprofile.getValue(s);
               if(!Config.equals(s1, s2)) {
                  return false;
               }
            }
         }

         return true;
      }
   }
}
