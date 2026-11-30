package me.remix.command;

import com.mojang.realmsclient.gui.ChatFormatting;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.IntSupplier;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.client.input.KeybindHandler;
import me.remix.client.input.SayKeybindTask;
import me.remix.config.KeybindFileHandler;
import me.remix.util.InputButtonType;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.security.input.InputBinding;

public final class SayingsCommand extends AbstractCommand {
   private static Boolean listMessageBinds(String[] arr) {
      TargetCommand.hasTargets();
      boolean var2 = false;
      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "Binded messages");
      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");

      for (Entry var4 : KeybindHandler.KEY_BINDINGS.entrySet()) {
         int var5 = ((IntSupplier)var4.getKey()).getAsInt();
         if (var5 != 0) {
            List var6 = (List)var4.getValue();
            if (!var6.isEmpty()) {
               for (Object _obj_31 : var6) {
                  InputBinding var8 = (InputBinding)_obj_31;
                  if (var8 instanceof SayKeybindTask) {
                     String var9 = (String)var8.getKeybindAction().getTargetValue();
                     CommandManager.logError(Keyboard.getKeyName(var5) + " : \"" + var9 + "\"");
                     var2 = true;
                  }
               }
            }
         }
      }

      if (!var2) {
         CommandManager.logError("Seems like you don't have any at the moment");
      }

      CommandManager.logError("" + ChatFormatting.GREEN + ChatFormatting.BOLD + "-------------------");
      return true;
   }

   private static boolean isMessageBinding(InputBinding u) {
      return u instanceof SayKeybindTask;
   }

   private static int getKeyIndex(int integer) {
      return integer;
   }

   @Override
   public String getCommandName() {
      return "saymsg add/remove/list <key> <message>";
   }

   private static Boolean addMessageBind(String[] arr) {
      if (arr.length <= 2) {
         return false;
      }

      if (arr.length == 3) {
         CommandManager.logError("You forgot to add the message to say!");
         return false;
      }

      try {
         String var1 = arr[2].toUpperCase();
         int var2 = Keyboard.getKeyIndex(var1);
         int var3 = arr.length - 3;
         String[] var4 = new String[var3];
         System.arraycopy(arr, 3, var4, 0, var3);
         String var5 = String.join(" ", var4);
         KeybindHandler.KEY_BINDINGS.put(() -> getKeyIndex(var2), Collections.singletonList(new SayKeybindTask(var5, InputButtonType.ENUM_2)));
         CommandManager.logError("Message binded successfully!");
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.configConsumerRegistry.reloadByClass(KeybindFileHandler.class);
      } catch (Exception var6) {
         CommandManager.logError("Error, something went wrong...");
      }

      return true;
   }

   private static Boolean removeMessageBind(String[] arr) {
      if (arr.length <= 2) {
         return false;
      }

      if (arr.length == 3) {
         String var2 = arr[2].toUpperCase();
         int var3 = Keyboard.getKeyIndex(var2);

         try {
            Set var4 = KeybindHandler.KEY_BINDINGS.entrySet();
            Iterator var5 = var4.iterator();

            while (var5.hasNext()) {
               Entry var6 = (Entry)var5.next();
               int var7 = ((IntSupplier)var6.getKey()).getAsInt();
               if (var7 == var3) {
                  List var8 = (List)var6.getValue();
                  if (var8.size() == 1 && var8.get(0) instanceof SayKeybindTask) {
                     System.out
                        .println(
                           "REMOVING: "
                              + ((InputBinding)var8.get(0)).getKeybindAction().getDisplayName()
                              + " "
                              + ((InputBinding)var8.get(0)).getKeybindAction().getTargetValue()
                        );
                     var5.remove();
                  } else {
                     try {
                        var8.removeIf(var9x -> isMessageBinding((InputBinding)var9x));
                     } catch (UnsupportedOperationException var9) {
                     }
                  }
               }
            }

            CommandManager.logError("All messages (if any) binded to " + var2 + " were removed.");
            RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.configConsumerRegistry.reloadByClass(KeybindFileHandler.class);
         } catch (Exception var11) {
            CommandManager.logError("Error, something went wrong...");
            var11.printStackTrace();
         }

         return true;
      } else {
         return false;
      }
   }

   public SayingsCommand() {
      super("Sayings", new String[]{"sayings", "saymsg"});
      this.registerSubcommand("add", 2, new String[]{"add", "plus", "bind"}, SayingsCommand::addMessageBind);
      this.registerSubcommand("remove", 1, new String[]{"remove", "minus", "unbind"}, SayingsCommand::removeMessageBind);
      this.registerSubcommand("list", new String[]{"list", "lt", "show"}, SayingsCommand::listMessageBinds);
   }
}
