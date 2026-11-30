package xyz.vladymyr.velix.security;

import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.CodeSource;
import xyz.vladymyr.velix.http.EmptyUriSyntaxException;

public final class CodeSourceLocation {
   private final CodeSource codeSource;

   public CodeSourceLocation(CodeSource codeSource) {
      this.codeSource = codeSource;
   }

   public CodeSource getCodeSource() {
      return this.codeSource;
   }

   public CodeSourceLocation(Class<?> class1) {
      this(new ProtectionDomainInfo(class1.getProtectionDomain()).getCodeSourceLocation().getCodeSource());
      IntegrityVerifier.areChecksEnabled();
   }

   public URI getLocationUri() throws EmptyUriSyntaxException {
      try {
         return this.getLocationUrl().toURI();
      } catch (URISyntaxException var2) {
         throw new EmptyUriSyntaxException();
      }
   }

   public URL getLocationUrl() {
      return this.codeSource.getLocation();
   }

   public String getLocationPath() {
      return this.getLocationUrl().getPath();
   }
}
