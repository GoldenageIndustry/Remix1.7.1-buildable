package me.remix.config;

import java.io.File;
import me.remix.alt.AltFileHandler;
import me.remix.alt.ProxyConnectionFileHandler;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.setting.SettingManager;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedList;
import xyz.vladymyr.velix.util.io.FileConsumer;

public final class ConfigConsumerRegistry {
   private final ManagedList<FileConsumer<?>> configConsumers = ManagedCollectionFactory.createManagedList();
   public static final File CONFIG_DIRECTORY = RemixClientSecurityBootstrap.INSTANCE.getTuple().getDirectoryPredicate().resolveDirectory();

   private ConfigConsumerRegistry() {
      this.configConsumers.add(new ClickGuiConfigStore(new File(CONFIG_DIRECTORY, "Panels.json")));
      this.configConsumers.add(new ProxyServerConfigStore(new File(CONFIG_DIRECTORY, "AutoConfig.json")));
      this.configConsumers.add(new AltFileHandler(new File(CONFIG_DIRECTORY, "Accounts.txt")));
      this.configConsumers.add(new KeybindFileHandler(new File(CONFIG_DIRECTORY, "Sayings.txt")));
      this.configConsumers.add(new ModuleConfigStore(new File(CONFIG_DIRECTORY, "Modules.json")));
      this.configConsumers.add(new FriendAliasConfigStore(new File(CONFIG_DIRECTORY, "Friends.json")));
      this.configConsumers.add(new NameAliasFileHandler(new File(CONFIG_DIRECTORY, "Killsults.txt")));
      this.configConsumers.add(new ProxyConnectionFileHandler(new File(CONFIG_DIRECTORY, "Proxies.txt")));
      this.configConsumers.add(new ClientPreferencesConfigStore(new File(CONFIG_DIRECTORY, "Info.json")));
   }

   public void reloadAll() {
      try {
         for (FileConsumer var3 : this.configConsumers.getList()) {
            var3.reload();
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }

   public void initializeByClass(Class<? extends FileConsumer<?>> class1) {
      SettingManager.isEnabled();

      for (FileConsumer var4 : this.configConsumers.getList()) {
         if (var4.getClass() == class1) {
            var4.initialize();
            break;
         }
      }
   }

   public void reloadByClass(Class<? extends FileConsumer<?>> class1) {
      SettingManager.isEnabled();

      for (FileConsumer var4 : this.configConsumers.getList()) {
         if (var4.getClass() == class1) {
            var4.reload();
            break;
         }
      }
   }

   public void initializeAll() {
      try {
         for (FileConsumer var3 : this.configConsumers.getList()) {
            var3.initialize();
         }
      } catch (Exception var4) {
         var4.printStackTrace();
      }
   }
}
