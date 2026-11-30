package xyz.vladymyr.velix.http;

import java.io.IOException;
import java.net.URLConnection;

public interface ConnectionResponseReader {
   String readResponse(URLConnection var1, boolean var2) throws IOException;
}
