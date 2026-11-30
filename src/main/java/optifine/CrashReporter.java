package optifine;

import java.util.HashMap;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.crash.CrashReport;
import net.minecraft.crash.CrashReportCategory;
import optifine.Config;
import optifine.FileUploadThread;
import optifine.IFileUploadListener;
import shadersmod.client.Shaders;

public class CrashReporter {
   public static void onCrashReport(CrashReport crashreport, CrashReportCategory crashreportcategory) {
      try {
         GameSettings gamesettings = Config.getGameSettings();
         if(gamesettings == null) {
            return;
         }

         if(!gamesettings.snooperEnabled) {
            return;
         }

         Throwable throwable = crashreport.getCrashCause();
         if(throwable == null) {
            return;
         }

         if(throwable.getClass() == Throwable.class) {
            return;
         }

         if(throwable.getClass().getName().contains(".fml.client.SplashProgress")) {
            return;
         }

         extendCrashReport(crashreportcategory);
         String s = "http://optifine.net/crashReport";
         String s1 = makeReport(crashreport);
         byte[] abyte = s1.getBytes("ASCII");
         IFileUploadListener ifileuploadlistener = new IFileUploadListener() {
            public void fileUploadFinished(String var1, byte[] var2, Throwable var3) {
            }
         };
         HashMap hashmap = new HashMap();
         hashmap.put("OF-Version", Config.getVersion());
         hashmap.put("OF-Summary", makeSummary(crashreport));
         FileUploadThread fileuploadthread = new FileUploadThread(s, hashmap, abyte, ifileuploadlistener);
         fileuploadthread.setPriority(10);
         fileuploadthread.start();
         Thread.sleep(1000L);
      } catch (Exception exception) {
         Config.dbg(exception.getClass().getName() + ": " + exception.getMessage());
      }

   }

   private static String makeReport(CrashReport crashreport) {
      StringBuffer stringbuffer = new StringBuffer();
      stringbuffer.append("OptiFineVersion: " + Config.getVersion() + "\n");
      stringbuffer.append("Summary: " + makeSummary(crashreport) + "\n");
      stringbuffer.append("\n");
      stringbuffer.append(crashreport.getCompleteReport());
      stringbuffer.append("\n");
      return stringbuffer.toString();
   }

   private static String makeSummary(CrashReport crashreport) {
      Throwable throwable = crashreport.getCrashCause();
      if(throwable == null) {
         return "Unknown";
      } else {
         StackTraceElement[] astacktraceelement = throwable.getStackTrace();
         String s = "unknown";
         if(astacktraceelement.length > 0) {
            s = astacktraceelement[0].toString().trim();
         }

         String s1 = throwable.getClass().getName() + ": " + throwable.getMessage() + " (" + crashreport.getDescription() + ")" + " [" + s + "]";
         return s1;
      }
   }

   public static void extendCrashReport(CrashReportCategory crashreportcategory) {
      crashreportcategory.addCrashSection("OptiFine Version", Config.getVersion());
      if(Config.getGameSettings() != null) {
         crashreportcategory.addCrashSection("Render Distance Chunks", "" + Config.getChunkViewDistance());
         crashreportcategory.addCrashSection("Mipmaps", "" + Config.getMipmapLevels());
         crashreportcategory.addCrashSection("Anisotropic Filtering", "" + Config.getAnisotropicFilterLevel());
         crashreportcategory.addCrashSection("Antialiasing", "" + Config.getAntialiasingLevel());
         crashreportcategory.addCrashSection("Multitexture", "" + Config.isMultiTexture());
      }

      crashreportcategory.addCrashSection("Shaders", "" + Shaders.getShaderPackName());
      crashreportcategory.addCrashSection("OpenGlVersion", "" + Config.openGlVersion);
      crashreportcategory.addCrashSection("OpenGlRenderer", "" + Config.openGlRenderer);
      crashreportcategory.addCrashSection("OpenGlVendor", "" + Config.openGlVendor);
      crashreportcategory.addCrashSection("CpuCount", "" + Config.getAvailableProcessors());
   }
}
