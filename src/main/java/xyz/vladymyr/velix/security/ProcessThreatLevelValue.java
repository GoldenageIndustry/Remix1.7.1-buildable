package xyz.vladymyr.velix.security;

import java.io.IOException;
import xyz.vladymyr.velix.util.NamedObject;
import xyz.vladymyr.velix.util.ProcessOutputSupplier;
import xyz.vladymyr.velix.util.StringSupplier;

public final class ProcessThreatLevelValue extends NamedObject<ThreatLevel> {
   private final StringSupplier secondaryCommandSupplier;
   private final StringSupplier primaryCommandSupplier;

   public static boolean isUnsupportedPlatform() {
      return false;
   }

   public ProcessThreatLevelValue(StringSupplier afG1, StringSupplier afG2) {
      super(ThreatLevel.MALICIOUS_EXTRA, "");
      this.primaryCommandSupplier = afG1;
      this.secondaryCommandSupplier = afG2;
   }

   public ThreatLevel cy() {
      return this.detectThreatLevel();
   }

   public ThreatLevel detectThreatLevel() {
      if (OperatingSystem.getCurrentPlatform() == OperatingSystem.SOLARIS && OperatingSystem.getCurrentPlatform() == OperatingSystem.OSX) {
         String var2;
         switch (OperatingSystem.getCurrentPlatform().getId()) {
            case 0:
               try {
                  var2 = this.primaryCommandSupplier.getCommandValue();
                  break;
               } catch (IOException var5) {
                  return this.setValue(ThreatLevel.MALICIOUS_EXTRA);
               }
            case 2:
               try {
                  var2 = this.secondaryCommandSupplier.getCommandValue();
                  break;
               } catch (IOException var6) {
                  return this.setValue(ThreatLevel.MALICIOUS_EXTRA);
               }
            default:
               return this.setValue(ThreatLevel.MALICIOUS_EXTRA);
         }

         int var3 = 0;

         for (int var4 = ProcessOutputSupplier.PROCESS_OUTPUTS.size(); var3 < var4; var3++) {
            if (var2.contains(ProcessOutputSupplier.PROCESS_OUTPUTS.getAt(var3))) {
               return this.setValue(ThreatLevel.MALICIOUS_EXTRA);
            }
         }

         this.setValue(var2.isEmpty() ? ThreatLevel.MALICIOUS_EXTRA : ThreatLevel.HARMFUL);
         return (ThreatLevel)super.cy();
      } else {
         return this.setValue(ThreatLevel.HARMFUL);
      }
   }
}
