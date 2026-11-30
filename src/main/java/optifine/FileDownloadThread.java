package optifine;

import net.minecraft.client.Minecraft;
import optifine.HttpPipeline;
import optifine.IFileDownloadListener;

public class FileDownloadThread extends Thread {
   private String urlString = null;
   private IFileDownloadListener listener = null;

   public FileDownloadThread(String s, IFileDownloadListener ifiledownloadlistener) {
      this.urlString = s;
      this.listener = ifiledownloadlistener;
   }

   public void run() {
      try {
         byte[] abyte = HttpPipeline.get(this.urlString, Minecraft.getMinecraft().getProxy());
         this.listener.fileDownloadFinished(this.urlString, abyte, (Throwable)null);
      } catch (Exception exception) {
         this.listener.fileDownloadFinished(this.urlString, (byte[])null, exception);
      }

   }

   public String getUrlString() {
      return this.urlString;
   }

   public IFileDownloadListener getListener() {
      return this.listener;
   }
}
