package me.remix.client.input;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.IntSupplier;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.holder.InputPacketHolder;
import me.remix.input.ModuleToggleKeybindTask;
import me.remix.module.ToggleableModule;
import me.remix.ui.hud.Notification;
import me.remix.util.InputButtonType;
import me.remix.util.render.RenderPriority;
import xyz.vladymyr.velix.security.input.InputBinding;
import xyz.vladymyr.velix.util.event.SubscriberRegistry;

public final class KeybindHandler {
   public static final Map<IntSupplier, List<InputBinding>> KEY_BINDINGS = new HashMap<>();
   public static boolean inputEnabled = true;

   private static int getBindingCount() {
      return 3;
   }

   public void clearBindings() {
      KEY_BINDINGS.clear();
   }

   @EventHandler(mc = InputPacketHolder.class)
   public void onInputPacket(InputPacketHolder im) {
      InputButtonType.getEnumNames();
      int var3 = im.getButtonCode();
      InputButtonType var4 = im.getInputButtonType();
      ArrayList var5 = new ArrayList();

      for (Entry var7 : KEY_BINDINGS.entrySet()) {
         if (((IntSupplier)var7.getKey()).getAsInt() == var3) {
            var5.add(var7.getValue());
         }
      }

      int var13 = 0;

      for (int var14 = var5.size(); var13 < var14; var13++) {
         List var8 = (List)var5.get(var13);
         int var9 = 0;

         for (int var10 = var8.size(); var9 < var10; var9++) {
            InputBinding var11 = (InputBinding)var8.get(var9);
            if (RemixClientSecurityBootstrap.INSTANCE.matchesInputButton(var11, var4, var3)) {
               inputEnabled = false;
               var11.execute();
               if (var11 instanceof ModuleToggleKeybindTask) {
                  ToggleableModule var12 = (ToggleableModule)var11.getKeybindAction().getTargetValue();
                  Notification.register(new Notification(new String[]{"Toggled!", var12.getDescription() + " has been toggled!"}, RenderPriority.LOW, 4000));
               }
            }
         }
      }
   }

   private KeybindHandler(SubscriberRegistry amg) {
      KEY_BINDINGS.put(KeybindHandler::getBindingCount, Collections.singletonList(new FriendKeybindTask(InputButtonType.ENUM_1)));
      amg.unregisterSubscriber(this);
   }
}
