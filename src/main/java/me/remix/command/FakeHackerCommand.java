package me.remix.command;

import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import net.minecraft.entity.player.EntityPlayer;

public final class FakeHackerCommand extends AbstractCommand {
   private static Boolean setFakeHackerTarget(String[] arr) {
      String var1 = arr[1];
      EntityPlayer var2 = null;

      for (EntityPlayer var5 : mc.theWorld.playerEntities) {
         String var6 = var5.getName();
         if (var6.equals(var1)) {
            boolean var3 = var5 == mc.thePlayer || var6.equals(mc.thePlayer.getName());
            if (var3) {
               CommandManager.logError("You can't target yourself! Dummy");
               return true;
            }

            var2 = var5;
            break;
         }
      }

      if (var2 == null) {
         CommandManager.logError("Couldn't find anyone called \"" + var1 + "\" ");
         return false;
      } else {
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.moduleManager.fakeHacker.setTargetPlayer(var2);
         CommandManager.logError("Successfully set fake hacker target to \"" + var1 + "\" ");
         return true;
      }
   }

   @Override
   public String getCommandName() {
      return "fh <name>";
   }

   public FakeHackerCommand() {
      super("FakeHacker", new String[]{"fh"});
      this.addSubcommand(Command.create(2, FakeHackerCommand::setFakeHackerTarget));
   }
}
