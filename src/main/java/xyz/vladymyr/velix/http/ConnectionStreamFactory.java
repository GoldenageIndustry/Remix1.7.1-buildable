package xyz.vladymyr.velix.http;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLConnection;

public interface ConnectionStreamFactory {
   InputStream openInputStream(URLConnection var1) throws IOException;
}
