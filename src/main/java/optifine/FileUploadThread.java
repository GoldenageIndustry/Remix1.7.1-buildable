package optifine;

import java.util.Map;
import optifine.HttpUtils;
import optifine.IFileUploadListener;

public class FileUploadThread extends Thread {
   private String urlString;
   private Map headers;
   private byte[] content;
   private IFileUploadListener listener;

   public FileUploadThread(String s, Map map, byte[] abyte, IFileUploadListener ifileuploadlistener) {
      this.urlString = s;
      this.headers = map;
      this.content = abyte;
      this.listener = ifileuploadlistener;
   }

   public void run() {
      try {
         HttpUtils.post(this.urlString, this.headers, this.content);
         this.listener.fileUploadFinished(this.urlString, this.content, (Throwable)null);
      } catch (Exception exception) {
         this.listener.fileUploadFinished(this.urlString, this.content, exception);
      }

   }

   public String getUrlString() {
      return this.urlString;
   }

   public byte[] getContent() {
      return this.content;
   }

   public IFileUploadListener getListener() {
      return this.listener;
   }
}
