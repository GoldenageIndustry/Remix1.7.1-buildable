package me.remix.command;

import java.util.ArrayList;
import java.util.Map;
import java.util.Map.Entry;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.Friend;
import me.remix.config.FriendAliasConfigStore;
import me.remix.config.NameAliasRegistry;
import me.remix.ui.hud.Notification;
import me.remix.util.render.RenderPriority;

public final class FriendCommand extends AbstractCommand {
   @Override
   public String getCommandName() {
      return "friend <add/remove/list> <name> <alias>";
   }

   private static Boolean removeFriend(String[] arr) {
      TargetCommand.hasTargets();
      String var2 = arr[2];
      NameAliasRegistry var3 = RemixClientBootstrap.nameAliasRegistry;
      if (var3.hasAlias(var2)) {
         var3.removeAlias(var2);
         String var4 = String.format("Removed '%s' from your friends list!", var2);
         Notification.register(new Notification(new String[]{"Removed!", var4}, RenderPriority.LOW, 4000));
         CommandManager.logError(var4);
      } else {
         String var5 = String.format("The player '%s' is not in your friends list!", var2);
         Notification.register(new Notification(new String[]{"Missing!", var5}, RenderPriority.NORMAL, 4000));
         CommandManager.logError(var5);
      }

      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadByClass(FriendAliasConfigStore.class);
      return true;
   }

   private static Boolean clearFriends(String[] arr) {
      NameAliasRegistry.ALIAS_MAP.clear();
      Notification.register(new Notification(new String[]{"Empty!", "You no longer have friends"}, RenderPriority.LOW, 4000));
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadByClass(FriendAliasConfigStore.class);
      return true;
   }

   public FriendCommand() {
      super("Friend", new String[]{"friend", "f", "friends"});
      TargetCommand.isTargetOnly();
      this.registerSubcommand("clear", new String[]{"clean", "c", "empty", "clear"}, FriendCommand::clearFriends);
      this.registerSubcommand("remove", 3, new String[]{"remove", "r", "gone", "delete"}, FriendCommand::removeFriend);
      this.registerSubcommand("add", 4, new String[]{"add", "a", "create"}, FriendCommand::addFriend);
      this.registerSubcommand("list", new String[]{"list", "lt", "show"}, FriendCommand::listFriends);
   }

   private static Boolean listFriends(String[] arr) {
      TargetCommand.hasTargets();
      StringBuilder var2 = new StringBuilder();
      Map var3 = NameAliasRegistry.ALIAS_MAP;
      if (!var3.isEmpty()) {
         ArrayList var4 = new ArrayList(var3.entrySet());
         int var5 = 0;

         for (int var6 = var4.size(); var5 < var6; var5++) {
            Entry var7 = (Entry)var4.get(var5);
            var2.append((String)var7.getKey() + " (" + ((Friend)var7.getValue()).getPlayerName() + ")");
            if (var5 != var6 - 1) {
               var2.append(", ");
            }
         }

         var2.append(".");
         CommandManager.logError("Friends: §f" + var2.toString());
      } else {
         CommandManager.logError("Seems like you don't have friends");
      }

      return true;
   }

   private static Boolean addFriend(String[] arr) {
      String var2 = arr[2];
      TargetCommand.isTargetOnly();
      NameAliasRegistry var3 = RemixClientBootstrap.nameAliasRegistry;
      if (!var3.hasAlias(var2)) {
         if (arr.length >= 4) {
            String var4 = arr[3];
            var3.registerMapping(var2, var4);
            String var5 = String.format("Added '%s' to your friends list as '%s'!", var2, var4);
            Notification.register(new Notification(new String[]{"Added!", var5}, RenderPriority.LOW, 4000));
            CommandManager.logError(var5);
         } else {
            var3.registerAlias(var2);
            String var6 = String.format("Added '%s' to your friends list!", var2);
            Notification.register(new Notification(new String[]{"Added!", var6}, RenderPriority.LOW, 4000));
            CommandManager.logError(var6);
         }

         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.configConsumerRegistry.reloadByClass(FriendAliasConfigStore.class);
      } else {
         Notification.register(new Notification(new String[]{"Already in!", "The player '%s' is already in your friends list!"}, RenderPriority.NORMAL, 4000));
         CommandManager.logError(String.format("The player '%s' is already in your friends list!", var2));
      }

      return true;
   }
}
