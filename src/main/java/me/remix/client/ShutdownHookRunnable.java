package me.remix.client;

import me.remix.config.ConfigConsumerRegistry;
import me.remix.module.misc.PluginsTabCompleteTask;
import xyz.vladymyr.velix.util.SerializableRunnable;

public class ShutdownHookRunnable implements SerializableRunnable {
   final RemixClientBootstrap outerInstance;

   ShutdownHookRunnable(RemixClientBootstrap ie) {
      this.outerInstance = ie;
   }

   @Override
   public void invoke() {
      Runtime.getRuntime().addShutdownHook(new Thread(new PluginsTabCompleteTask(null)));
      ConfigConsumerRegistry var1 = RemixClientBootstrap.configConsumerRegistry;
      if (var1 != null) {
         var1.initializeAll();
      }
   }
}
