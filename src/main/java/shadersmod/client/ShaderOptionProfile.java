package shadersmod.client;

import java.util.ArrayList;
import optifine.Lang;
import shadersmod.client.ShaderOption;
import shadersmod.client.ShaderProfile;
import shadersmod.client.ShaderUtils;
import shadersmod.client.Shaders;

public class ShaderOptionProfile extends ShaderOption {
   private ShaderProfile[] profiles = null;
   private ShaderOption[] options = null;
   private static final String NAME_PROFILE = "<profile>";
   private static final String VALUE_CUSTOM = "<custom>";

   public ShaderOptionProfile(ShaderProfile[] ashaderprofile, ShaderOption[] ashaderoption) {
      super("<profile>", "", detectProfileName(ashaderprofile, ashaderoption), getProfileNames(ashaderprofile), detectProfileName(ashaderprofile, ashaderoption, true), (String)null);
      this.profiles = ashaderprofile;
      this.options = ashaderoption;
   }

   public void nextValue() {
      super.nextValue();
      if(this.getValue().equals("<custom>")) {
         super.nextValue();
      }

      this.applyProfileOptions();
   }

   public void updateProfile() {
      ShaderProfile shaderprofile = this.getProfile(this.getValue());
      if(shaderprofile == null || !ShaderUtils.matchProfile(shaderprofile, this.options, false)) {
         String s = detectProfileName(this.profiles, this.options);
         this.setValue(s);
      }
   }

   private void applyProfileOptions() {
      ShaderProfile shaderprofile = this.getProfile(this.getValue());
      if(shaderprofile != null) {
         String[] astring = shaderprofile.getOptions();

         for(int i = 0; i < astring.length; ++i) {
            String s = astring[i];
            ShaderOption shaderoption = this.getOption(s);
            if(shaderoption != null) {
               String s1 = shaderprofile.getValue(s);
               shaderoption.setValue(s1);
            }
         }

      }
   }

   private ShaderOption getOption(String s) {
      for(int i = 0; i < this.options.length; ++i) {
         ShaderOption shaderoption = this.options[i];
         if(shaderoption.getName().equals(s)) {
            return shaderoption;
         }
      }

      return null;
   }

   private ShaderProfile getProfile(String s) {
      for(int i = 0; i < this.profiles.length; ++i) {
         ShaderProfile shaderprofile = this.profiles[i];
         if(shaderprofile.getName().equals(s)) {
            return shaderprofile;
         }
      }

      return null;
   }

   public String getNameText() {
      return Lang.get("of.shaders.profile");
   }

   public String getValueText(String s) {
      return s.equals("<custom>")?Lang.get("of.general.custom", "<custom>"):Shaders.translate("profile." + s, s);
   }

   public String getValueColor(String s) {
      return s.equals("<custom>")?"\u00a7c":"\u00a7a";
   }

   private static String detectProfileName(ShaderProfile[] ashaderprofile, ShaderOption[] ashaderoption) {
      return detectProfileName(ashaderprofile, ashaderoption, false);
   }

   private static String detectProfileName(ShaderProfile[] ashaderprofile, ShaderOption[] ashaderoption, boolean flag) {
      ShaderProfile shaderprofile = ShaderUtils.detectProfile(ashaderprofile, ashaderoption, flag);
      return shaderprofile == null?"<custom>":shaderprofile.getName();
   }

   private static String[] getProfileNames(ShaderProfile[] ashaderprofile) {
      ArrayList arraylist = new ArrayList();

      for(int i = 0; i < ashaderprofile.length; ++i) {
         ShaderProfile shaderprofile = ashaderprofile[i];
         arraylist.add(shaderprofile.getName());
      }

      arraylist.add("<custom>");
      String[] astring = (String[])((String[])arraylist.toArray(new String[arraylist.size()]));
      return astring;
   }
}
