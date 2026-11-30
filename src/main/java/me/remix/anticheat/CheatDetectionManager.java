package me.remix.anticheat;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import me.remix.command.CommandManager;
import me.remix.module.Module;
import me.remix.module.ModuleKeyBinding;
import me.remix.module.combat.AutoArmorDetectionModule;
import me.remix.module.combat.FlightHoverDetector;
import me.remix.module.combat.ImpossiblePitchModule;
import me.remix.module.combat.NoSlowdownModule;
import me.remix.module.combat.PredictionModule;
import me.remix.module.combat.SprintDirectionDetector;
import me.remix.module.misc.GroundSpoofModule;
import me.remix.setting.Setting;
import net.minecraft.entity.player.EntityPlayer;

public class CheatDetectionManager {
   private static String LOG_PREFIX;
   private final Map<UUID, List<ModuleKeyBinding>> playerKeyBindings;
   private final Map<String, Module> modulesByName;
   private static int detectorKeyCode;

   private Optional<List<ModuleKeyBinding>> getKeyBindings(UUID uUID) {
      return Optional.ofNullable(this.playerKeyBindings.get(uUID));
   }

   public static int nextKeyCode() {
      return detectorKeyCode;
   }

   private CheatDetectionManager() {
      getDefaultKeyCode();
      this.playerKeyBindings = new HashMap<>();
      this.modulesByName = new HashMap<>();
      Module[] var2 = new Module[]{
         new FlightHoverDetector(),
         new PredictionModule(),
         new ImpossiblePitchModule(),
         new SprintDirectionDetector(),
         new GroundSpoofModule(),
         new NoSlowdownModule(),
         new AutoArmorDetectionModule()
      };
      Module[] var3 = var2;
      int var4 = var3.length;
      int var5 = 0;
      if (var5 < var4) {
         Module var6 = var3[var5];
         this.modulesByName.put(var6.getDescription(), var6);
         var5++;
      }
   }

   public static int getDefaultKeyCode() {
      return 81;
   }

   public static void setKeyCode(int integer) {
      detectorKeyCode = integer;
   }

   public void detectModules(EntityPlayer iu, Setting... arr) {
      nextKeyCode();
      ArrayList var4 = new ArrayList();
      Setting[] var5 = arr;
      int var6 = var5.length;
      int var7 = 0;
      if (var7 < var6) {
         Setting var8 = var5[var7];
         if (var8.getBooleanValue()) {
            Module var9 = this.modulesByName.get(var8.getName());
            if (var9 != null) {
               var4.add(var9);
            }
         }

         var7++;
      }

      if (!var4.isEmpty()) {
         for (Object _o15 : var4) {
         Module var15 = (Module)_o15;
            UUID var17 = iu.getUniqueID();
            if (var15.isGroundSpoofing(iu, var17)) {
               int var18 = var15.getModuleId();
               List var19 = this.getKeyBindings(var17).orElse(new ArrayList<>());
               if (var19.isEmpty()) {
                  var19.add(new ModuleKeyBinding(var15, var18));
                  this.playerKeyBindings.put(var17, var19);
               }

               ModuleKeyBinding var11 = null;

               for (Object _obj_105 : var19) {
                  ModuleKeyBinding var13 = (ModuleKeyBinding)_obj_105;
                  if (var13.module.equals(var15)) {
                     var11 = var13;
                     break;
                  }
               }

               if (var11 == null) {
                  var11 = new ModuleKeyBinding(var15, var18);
               }

               var11.keyCode += var18;
               ModuleKeyBinding var10 = var11;
               var19.add(var11);
               this.playerKeyBindings.put(var17, var19);
               CommandManager.logError(String.format("%s flagged %s (vl %s)", iu.getName(), var15.getName(), var10.keyCode));
            }
         }
      }
   }

   static {
      setKeyCode(65);
   }
}
