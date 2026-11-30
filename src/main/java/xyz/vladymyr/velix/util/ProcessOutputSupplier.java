package xyz.vladymyr.velix.util;

import java.util.Arrays;
import xyz.vladymyr.velix.security.AbstractProcessOutputSupplier;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class ProcessOutputSupplier extends AbstractProcessOutputSupplier<String> {
   public static final ManagedList<String> PROCESS_OUTPUTS = ManagedCollectionFactory.wrapManagedList(
      Arrays.asList(
         "processhacker",
         "wireshark",
         "fiddler",
         "mitmproxy",
         "charles",
         "burpsuitecommunity",
         "tcpviewer",
         "httpanalyzer",
         "socksa",
         "\\u6b63\\u5728\\u6355\\u83b7",
         "procexp"
      )
   );

   public ProcessOutputSupplier(NamedObject<String> agY) {
      super(agY);
   }
}
