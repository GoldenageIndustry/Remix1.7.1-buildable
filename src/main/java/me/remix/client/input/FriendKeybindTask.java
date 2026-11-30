package me.remix.client.input;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.command.CommandManager;
import me.remix.config.NameAliasRegistry;
import me.remix.input.ModuleToggleKeybindTask;
import me.remix.util.InputButtonType;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.MovingObjectPosition.MovingObjectType;
import xyz.vladymyr.velix.security.input.InputBinding;
import xyz.vladymyr.velix.security.input.PredicateKeybindAction;

public final class FriendKeybindTask extends InputBinding {
   private static void toggleFriendOnLookedAtPlayer(Object object) {
      ModuleToggleKeybindTask.getPressedKeyCodes();
      Minecraft var2 = Minecraft.getMinecraft();
      if (var2.objectMouseOver.typeOfHit == MovingObjectType.ENTITY) {
         Entity var3 = var2.objectMouseOver.entityHit;
         if (var3 instanceof EntityPlayer && var3 != var2.thePlayer) {
            String var4 = var3.getName();
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            NameAliasRegistry var5 = RemixClientBootstrap.nameAliasRegistry;
            if (!var5.hasAlias(var4)) {
               var5.registerAlias(var4);
               var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               CommandManager.logError(String.format("Added %s as a friend!", var4));
            } else {
               var5.removeAlias(var4);
               var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               CommandManager.logError(String.format("Removed %s from friends!", var4));
            }
         }
      }
   }

   public FriendKeybindTask(InputButtonType co) {
      super(new PredicateKeybindAction<>("friend_task", FriendKeybindTask::canToggleFriend, FriendKeybindTask::toggleFriendOnLookedAtPlayer), co);
   }

   private static boolean canToggleFriend(Object object, Integer integer) {
      return true;
   }
}
