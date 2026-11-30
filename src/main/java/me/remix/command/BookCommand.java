package me.remix.command;

import me.remix.module.player.BookControlModule;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;

public final class BookCommand extends AbstractCommand {
   public BookCommand() {
      super("Book", new String[]{"book"});
      this.addSubcommand(Command.create(3, BookCommand::executeBook));
   }

   @Override
   public String getCommandName() {
      return "book <text/hover/command> <display text/hover text/command to execute)";
   }

   private static Boolean executeBook(String[] arr) {
      String var2 = arr[1];
      TargetCommand.hasTargets();
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 2; var4 < arr.length; var4++) {
         var3.append(" ").append(arr[var4]);
      }

      var3 = new StringBuilder(var3.toString().replaceFirst(" ", ""));
      if (var2.equalsIgnoreCase("text")) {
         BookControlModule.HEWOO_CLICK_TEXT = var3.toString();
      } else if (var2.equalsIgnoreCase("hover")) {
         BookControlModule.CLICK_ME_TEXT = var3.toString();
      } else {
         if (!var2.equalsIgnoreCase("command")) {
            return false;
         }

         BookControlModule.SUICIDE_COMMAND = var3.toString();
      }

      if (mc.playerController.isInCreativeMode()) {
         ItemStack var10 = new ItemStack(Items.written_book);
         NBTTagCompound var5 = new NBTTagCompound();
         NBTTagList var6 = new NBTTagList();
         String var7 = " ";

         for (int var8 = 0; var8 < 11; var8++) {
            var7 = var7 + var7;
         }

         var6.appendTag(
            new NBTTagString(
               String.format(
                  "{\"clickEvent\":{\"action\":\"run_command\",\"value\":\"%s\"},\"hoverEvent\":{\"action\":\"show_text\",\"value\":{\"text\":\"%s\"}},\"text\":\"%s\"}",
                  BookControlModule.SUICIDE_COMMAND,
                  BookControlModule.CLICK_ME_TEXT,
                  BookControlModule.HEWOO_CLICK_TEXT + var7
               )
            )
         );

         for (int var11 = 1; var11 < 100; var11++) {
            var6.appendTag(new NBTTagString(String.format("{\"clickEvent\":\"text\":\"%s\"}", BookControlModule.HEWOO_CLICK_TEXT + var7)));
         }

         var5.setTag("pages", var6);
         var5.setString("author", "§4Admin");
         var5.setByte("resolved", (byte)1);
         var5.setString("title", "Game");
         var10.setTagCompound(var5);
         var10.addEnchantment(Enchantment.sharpness, 32767);
         mc.getNetHandler().addToSendQueueSilent(new C10PacketCreativeInventoryAction(36, var10));
         CommandManager.logError("Given you the book in your first slot!");
      } else {
         CommandManager.logError("Done! now get a writable book! (make sure to enable bookcontrol in exploits!)");
      }

      return true;
   }
}
