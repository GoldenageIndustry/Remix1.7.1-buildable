package me.remix.client.security;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.ConfigConsumerRegistry;
import xyz.vladymyr.velix.util.SerializableRunnable;

public class ReloadConfigsAndSaveTokenTask implements SerializableRunnable {
   final RemixClientBootstrap remixClient;

   @Override
   public void invoke() {
      ConfigConsumerRegistry var1 = RemixClientBootstrap.configConsumerRegistry;
      if (var1 != null) {
         var1.reloadAll();
      }

      RemixClientSecurityBootstrap.sessionTokenStore.saveToken();
   }

   public ReloadConfigsAndSaveTokenTask(RemixClientBootstrap ie) {
      this.remixClient = ie;
   }
}
