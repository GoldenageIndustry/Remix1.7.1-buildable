package xyz.vladymyr.velix.auth;

import java.util.Arrays;
import xyz.vladymyr.velix.security.NamedSecuredResource;

public abstract class AbstractStringListProvider extends NamedSecuredResource<String> {
   public AbstractStringListProvider(String string, SecurityPermissionMatcher afs, String... arr) {
      super(string, Arrays.asList(arr), afs);
   }
}
