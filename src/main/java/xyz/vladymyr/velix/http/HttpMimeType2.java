package xyz.vladymyr.velix.http;

public enum HttpMimeType2 {
   X3D_VRML(HttpMimeType.VIDEO, "atom+xml"),
   MULTIPART_EXAMPLE(HttpMimeType.VIDEO, "ecmascript"),
   MPEG_AUDIO(HttpMimeType.VIDEO, "EDI-X12"),
   XML_APPLICATION(HttpMimeType.VIDEO, "EDIFACT"),
   IMAGE_EXAMPLE(HttpMimeType.VIDEO, "json"),
   VRML(HttpMimeType.VIDEO, "javascript"),
   HTTP(HttpMimeType.VIDEO, "octet-stream"),
   XML_TEXT(HttpMimeType.VIDEO, "ogg"),
   SIGNED(HttpMimeType.VIDEO, "pdf"),
   AVS(HttpMimeType.VIDEO, "postscript"),
   URL_ENCODED(HttpMimeType.VIDEO, "rdf+xml"),
   OGG_VIDEO(HttpMimeType.VIDEO, "rss+xml"),
   ATOM_FEEDS(HttpMimeType.VIDEO, "soap+xml"),
   MODEL_EXAMPLE(HttpMimeType.VIDEO, "font-woff"),
   MP4_AUDIO(HttpMimeType.VIDEO, "xhtml+xml"),
   SVG(HttpMimeType.VIDEO, "xml"),
   IGES(HttpMimeType.VIDEO, "xml-dtd"),
   PLAIN(HttpMimeType.VIDEO, "xop+xml"),
   JPEG(HttpMimeType.VIDEO, "zip"),
   WMV(HttpMimeType.VIDEO, "gzip"),
   MPEG_VIDEO(HttpMimeType.VIDEO, "example"),
   EXAMPLE(HttpMimeType.VIDEO, "x-nacl"),
   AVI(HttpMimeType.VIDEO, "x-www-form-urlencoded"),
   POSTSCRIPT(HttpMimeType.AUDIO, "basic"),
   EDI_X12(HttpMimeType.AUDIO, "L24"),
   SOAP(HttpMimeType.AUDIO, "mp4"),
   FORM_DATA(HttpMimeType.AUDIO, "mpeg"),
   IGS(HttpMimeType.AUDIO, "ogg"),
   BASIC_AUDIO(HttpMimeType.AUDIO, "opus"),
   JSON(HttpMimeType.AUDIO, "vorbis"),
   MP4_VIDEO(HttpMimeType.AUDIO, "vnd.rn-realaudio"),
   RSS(HttpMimeType.AUDIO, "vnd.wave"),
   ABC_MUSIC(HttpMimeType.AUDIO, "webm"),
   X_JPS(HttpMimeType.AUDIO, "example"),
   WEBM_AUDIO(HttpMimeType.IMAGE, ""),
   OPUS(HttpMimeType.MESSAGE, "gif"),
   X3D_BINARY(HttpMimeType.MESSAGE, "jpeg"),
   VORBIS(HttpMimeType.MESSAGE, "pjpeg"),
   VIDEO_EXAMPLE(HttpMimeType.MESSAGE, "x-jps"),
   ENCRYPTED(HttpMimeType.MESSAGE, "png"),
   RDF(HttpMimeType.MESSAGE, "x-quicktime"),
   GZIP(HttpMimeType.MESSAGE, "svg+xml"),
   IMDN(HttpMimeType.MESSAGE, "example"),
   EDIFACT(HttpMimeType.TEXT, "http"),
   MESSAGE_EXAMPLE(HttpMimeType.TEXT, "imdn+xml"),
   X3D(HttpMimeType.TEXT, "partial"),
   FLV(HttpMimeType.TEXT, "rfc882"),
   REALAUDIO(HttpMimeType.TEXT, "example"),
   HTML(HttpMimeType.MODEL, "iges"),
   WEBM_VIDEO(HttpMimeType.MODEL, "iges"),
   PJPEG(HttpMimeType.MODEL, "mesh"),
   JAVASCRIPT_DEPRECATED(HttpMimeType.MODEL, "vrml"),
   L24(HttpMimeType.MODEL, "x3d"),
   X_ZIP(HttpMimeType.MODEL, "x3d+binary"),
   RTF(HttpMimeType.MODEL, "x3d+fastinfoset"),
   FONT_WOFF(HttpMimeType.MODEL, "x3d-vrml"),
   MIXED(HttpMimeType.MODEL, "x3d+xml"),
   ZIP(HttpMimeType.MODEL, "example"),
   QUICKTIME(HttpMimeType.MULTIPART, "mixed"),
   XOP(HttpMimeType.MULTIPART, "alternative"),
   X_QUICKTIME(HttpMimeType.MULTIPART, "related"),
   MPEG_1_VIDEO(HttpMimeType.MULTIPART, "form-data"),
   PNG(HttpMimeType.MULTIPART, "signed"),
   OGG_APPLICATION(HttpMimeType.MULTIPART, "x-zip"),
   WAV(HttpMimeType.MULTIPART, "encrypted"),
   OGG_AUDIO(HttpMimeType.MULTIPART, "example"),
   MESH(HttpMimeType.APPLICATION, "cmd"),
   X3D_XML(HttpMimeType.APPLICATION, "css"),
   DTD(HttpMimeType.APPLICATION, "csv"),
   CSV(HttpMimeType.APPLICATION, "plain"),
   MATROSKA(HttpMimeType.APPLICATION, "x-c"),
   JAVASCRIPT(HttpMimeType.APPLICATION, "example"),
   TEXT_EXAMPLE(HttpMimeType.APPLICATION, "x-script.phyton"),
   PDF(HttpMimeType.APPLICATION, "html"),
   PARTIAL(HttpMimeType.APPLICATION, "javascript"),
   NACL(HttpMimeType.APPLICATION, "plain"),
   MSVIDEO(HttpMimeType.APPLICATION, "rtf"),
   COMMAND(HttpMimeType.APPLICATION, "vcard"),
   GIF(HttpMimeType.APPLICATION, "vnd.abc"),
   ECMASCRIPT(HttpMimeType.APPLICATION, "xml"),
   PLAIN_TEXT(HttpMimeType.EXAMPLE, "avi"),
   X_C(HttpMimeType.EXAMPLE, "example"),
   X3D_FAST_INFOSET(HttpMimeType.EXAMPLE, "mpeg"),
   ALTERNATIVE(HttpMimeType.EXAMPLE, "mpeg"),
   OCTET_STREAM(HttpMimeType.EXAMPLE, "mp4"),
   RELATED(HttpMimeType.EXAMPLE, "ogg"),
   AUDIO_EXAMPLE(HttpMimeType.EXAMPLE, "quicktime"),
   XHTML(HttpMimeType.EXAMPLE, "webm"),
   CSS(HttpMimeType.EXAMPLE, "x-matroska"),
   VCARD(HttpMimeType.EXAMPLE, "msvideo"),
   X_SCRIPT_PHYTON(HttpMimeType.EXAMPLE, "video/x-msvideo"),
   X_MSVIDEO(HttpMimeType.EXAMPLE, "video/avs-video"),
   APPLICATION_EXAMPLE(HttpMimeType.EXAMPLE, "x-ms-wmv"),
   EML(HttpMimeType.EXAMPLE, "x-flv");

   private final String subType;
   private static final HttpMimeType2[] VALUES = new HttpMimeType2[]{
      X3D_VRML,
      MULTIPART_EXAMPLE,
      MPEG_AUDIO,
      XML_APPLICATION,
      IMAGE_EXAMPLE,
      VRML,
      HTTP,
      XML_TEXT,
      SIGNED,
      AVS,
      URL_ENCODED,
      OGG_VIDEO,
      ATOM_FEEDS,
      MODEL_EXAMPLE,
      MP4_AUDIO,
      SVG,
      IGES,
      PLAIN,
      JPEG,
      WMV,
      MPEG_VIDEO,
      EXAMPLE,
      AVI,
      POSTSCRIPT,
      EDI_X12,
      SOAP,
      FORM_DATA,
      IGS,
      BASIC_AUDIO,
      JSON,
      MP4_VIDEO,
      RSS,
      ABC_MUSIC,
      X_JPS,
      WEBM_AUDIO,
      OPUS,
      X3D_BINARY,
      VORBIS,
      VIDEO_EXAMPLE,
      ENCRYPTED,
      RDF,
      GZIP,
      IMDN,
      EDIFACT,
      MESSAGE_EXAMPLE,
      X3D,
      FLV,
      REALAUDIO,
      HTML,
      WEBM_VIDEO,
      PJPEG,
      JAVASCRIPT_DEPRECATED,
      L24,
      X_ZIP,
      RTF,
      FONT_WOFF,
      MIXED,
      ZIP,
      QUICKTIME,
      XOP,
      X_QUICKTIME,
      MPEG_1_VIDEO,
      PNG,
      OGG_APPLICATION,
      WAV,
      OGG_AUDIO,
      MESH,
      X3D_XML,
      DTD,
      CSV,
      MATROSKA,
      JAVASCRIPT,
      TEXT_EXAMPLE,
      PDF,
      PARTIAL,
      NACL,
      MSVIDEO,
      COMMAND,
      GIF,
      ECMASCRIPT,
      PLAIN_TEXT,
      X_C,
      X3D_FAST_INFOSET,
      ALTERNATIVE,
      OCTET_STREAM,
      RELATED,
      AUDIO_EXAMPLE,
      XHTML,
      CSS,
      VCARD,
      X_SCRIPT_PHYTON,
      X_MSVIDEO,
      APPLICATION_EXAMPLE,
      EML
   };
   private final HttpMimeType type;
   private final String mimeType;

   HttpMimeType2(HttpMimeType aji, String string4) {
      this.subType = string4;
      this.type = aji;
      this.mimeType = this.getType().getMimeType().concat(!string4.isEmpty() ? "/" : "").concat(string4);
   }

   @Override
   public String toString() {
      return this.getMimeType();
   }

   public HttpMimeType getType() {
      return this.type;
   }

   public String getMimeType() {
      return this.mimeType;
   }

   public static HttpMimeType2 fromMimeType(String string) {
      FormRequestSnapshot.getEntities();
      String var2 = string.replace(";", "");
      if (string.contains(":")) {
         var2 = string.substring(string.indexOf(58));
      }

      for (HttpMimeType2 var6 : values()) {
         if (var6.getMimeType().trim().equalsIgnoreCase(string.trim()) || var6.getMimeType().trim().equalsIgnoreCase(var2.trim())) {
            return var6;
         }
      }

      return null;
   }

   public String getSubType() {
      return this.subType;
   }
}
