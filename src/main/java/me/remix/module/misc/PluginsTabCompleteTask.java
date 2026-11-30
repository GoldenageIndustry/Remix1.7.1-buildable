package me.remix.module.misc;

import java.io.Serializable;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.client.ShutdownHookRunnable;

public final class PluginsTabCompleteTask implements Serializable, Runnable {
   @Override
   public void run() {
      RemixClientSecurityBootstrap.INSTANCE.getTuple().getEnabledRunnablePredicate().getFirstValue();
   }

   public PluginsTabCompleteTask(ShutdownHookRunnable cOM9) {
      this();
   }

   private PluginsTabCompleteTask() {
   }
}
