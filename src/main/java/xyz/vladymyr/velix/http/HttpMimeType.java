package xyz.vladymyr.velix.http;

public enum HttpMimeType {
   VIDEO("application"),
   AUDIO("audio"),
   IMAGE("example"),
   MESSAGE("image"),
   TEXT("message"),
   MODEL("model"),
   MULTIPART("multipart"),
   APPLICATION("text"),
   EXAMPLE("video");

   private static final HttpMimeType[] VALUES = new HttpMimeType[]{VIDEO, AUDIO, IMAGE, MESSAGE, TEXT, MODEL, MULTIPART, APPLICATION, EXAMPLE};
   private String mimeType;

   HttpMimeType(String string3) {
      this.mimeType = string3;
   }

   @Override
   public String toString() {
      return this.getMimeType();
   }

   public String getMimeType() {
      return this.mimeType;
   }
}
