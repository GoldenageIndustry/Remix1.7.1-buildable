package me.remix.command;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;

public final class HologramCommand extends AbstractCommand {
   private static Boolean executeHologram(String[] arr) {
      if (!mc.playerController.isInCreativeMode()) {
         CommandManager.logError("You must be in creative to execute this command!");
         return true;
      }

      StringBuilder var2 = new StringBuilder();

      for (int var3 = 1; var3 < arr.length; var3++) {
         var2.append(" ").append(arr[var3]);
      }

      String var7 = var2.toString();
      var7 = var7.replaceFirst(" ", "");
      ItemStack var4 = new ItemStack(Items.armor_stand);
      NBTTagCompound var5 = new NBTTagCompound();
      NBTTagList var6 = new NBTTagList();
      var6.appendTag(new NBTTagDouble(mc.thePlayer.posX));
      var6.appendTag(new NBTTagDouble(mc.thePlayer.posY));
      var6.appendTag(new NBTTagDouble(mc.thePlayer.posZ));
      var5.setBoolean("Invisible", true);
      var5.setBoolean("NoGravity", true);
      var5.setBoolean("CustomNameVisible", true);
      var5.setString("CustomName", var7.replaceAll("&", "§"));
      var5.setTag("Pos", var6);
      var4.setTagInfo("EntityTag", var5);
      var4.setStackDisplayName("Place me to create the hologram!");
      mc.getNetHandler().addToSendQueueSilent(new C10PacketCreativeInventoryAction(36, var4));
      CommandManager.logError("Successfully given you the hologram!");
      return true;
   }

   @Override
   public String getCommandName() {
      return "hologram <text>";
   }

   public HologramCommand() {
      super("Hologram", new String[]{"hologram", "hg"});
      this.addSubcommand(Command.create(2, HologramCommand::executeHologram));
   }
}
