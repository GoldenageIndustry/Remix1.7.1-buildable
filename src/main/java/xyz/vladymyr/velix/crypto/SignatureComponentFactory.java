package xyz.vladymyr.velix.crypto;

import xyz.vladymyr.velix.http.HttpConnectionResponse;
import xyz.vladymyr.velix.security.VelixSecurityContext;
import xyz.vladymyr.velix.util.collection.ManagedList;
import xyz.vladymyr.velix.util.function.ListSelector;
import xyz.vladymyr.velix.util.function.SwitchResolver;

public interface SignatureComponentFactory<T extends VelixSecurityContext> {
   SwitchResolver createSigner();

   ManagedList<T> createNamedValue(HttpConnectionResponse var1);

   ListSelector createKeyFactory();
}
