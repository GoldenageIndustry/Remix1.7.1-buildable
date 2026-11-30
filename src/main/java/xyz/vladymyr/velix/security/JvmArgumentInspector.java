package xyz.vladymyr.velix.security;

import java.lang.management.ManagementFactory;
import java.lang.management.RuntimeMXBean;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;

public final class JvmArgumentInspector {
   private final ManagedList<String> inputArguments;
   private final RuntimeMXBean runtimeMxBean;
   private static boolean REFRESHED;

   public JvmArgumentInspector() {
      this(ManagementFactory.getRuntimeMXBean());
   }

   public void refresh() {
      isRefreshed();
      this.inputArguments.clear();
      this.inputArguments.addAll(this.runtimeMxBean.getInputArguments());
   }

   public static boolean isRefreshed() {
      return REFRESHED;
   }

   public RuntimeMXBean getRuntimeMxBean() {
      return this.runtimeMxBean;
   }

   public static void setRefreshed(boolean boolean1) {
      REFRESHED = boolean1;
   }

   public JvmArgumentInspector(RuntimeMXBean runtimeMXBean) {
      this.runtimeMxBean = runtimeMXBean;
      this.inputArguments = ManagedCollectionFactory.wrapManagedList(runtimeMXBean.getInputArguments());
   }

   public String getInputArgumentsAsString() {
      return this.inputArguments.getList().toString();
   }

   public ManagedList<String> getInputArguments() {
      return this.inputArguments;
   }

   public static boolean isSupported() {
      return true;
   }
}
