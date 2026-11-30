package xyz.vladymyr.velix.http;

import java.net.URISyntaxException;

public class EmptyUriSyntaxException extends URISyntaxException {
   public EmptyUriSyntaxException() {
      super("", "", 0);
   }
}
