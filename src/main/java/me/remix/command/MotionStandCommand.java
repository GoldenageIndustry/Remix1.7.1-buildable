package me.remix.command;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTUtil;
import net.minecraft.network.play.client.C10PacketCreativeInventoryAction;
import net.minecraft.world.WorldSettings.GameType;

public final class MotionStandCommand extends AbstractCommand {
   public MotionStandCommand() {
      super("MotionStand", new String[]{"motionstand", "ms"});
      this.addSubcommand(Command.create(5, MotionStandCommand::createMotionStand));
   }

   private static Boolean createMotionStand(String[] arr) {
      if (mc.playerController.getCurrentGameType() != GameType.CREATIVE) {
         CommandManager.logError("You must be in creative to execute this command!");
         return true;
      }

      ItemStack var2 = new ItemStack(Items.armor_stand);
      NBTTagCompound var3 = new NBTTagCompound();
      NBTTagList var4 = new NBTTagList();
      NBTTagList var5 = new NBTTagList();
      NBTTagList var6 = new NBTTagList();
      ItemStack var7 = new ItemStack(Items.diamond_sword);
      ItemStack var8 = new ItemStack(Items.diamond_chestplate);
      ItemStack var9 = new ItemStack(Items.diamond_boots);
      ItemStack var10 = new ItemStack(Items.diamond_leggings);
      ItemStack var11 = new ItemStack(Items.skull, 1, 3);
      NBTTagCompound var12 = new NBTTagCompound();
      NBTTagCompound var13 = new NBTTagCompound();
      GameProfile var14 = new GameProfile(null, "Epic Gamer Skull");
      var14.getProperties().put("textures", new Property("Value", "eyJ0ZXh0\u00addXJlcyI6eyJTS0lOIjp7InVybCI6IiJ9fX0="));
      var13.setString("Id", "9d744c33-f3c4-4040-a7fc-73b47c840f0c");
      NBTUtil.writeGameProfile(var13, var14);
      var12.setTag("SkullOwner", var13);
      var12.setBoolean("crash", true);
      var11.stackTagCompound = var12;
      var11.setStackDisplayName("Hold me :D");
      ItemStack var15 = new ItemStack(Items.sign);
      NBTTagCompound var16 = new NBTTagCompound();
      NBTTagCompound var17 = new NBTTagCompound();
      String var18 = "Click me for op";
      String var19 = "/say YOU WAS AT THE CLUB";
      String var20 = "/say BOTTOMS UP WHEN I FIRST MET YOU";
      String var21 = "/say COULDN'T GET ENOUGH";
      String var22 = "/op @p";
      var17.setString("Text1", "{\"text\":\"Click me for op\",\"clickEvent\":{\"action\":\"run_command\",\"value\":\"/say YOU WAS AT THE CLUB\"}}");
      var17.setString("Text2", "{\"text\":\"Click me for op\",\"clickEvent\":{\"action\":\"run_command\",\"value\":\"/say BOTTOMS UP WHEN I FIRST MET YOU\"}}");
      var17.setString("Text3", "{\"text\":\"Click me for op\",\"clickEvent\":{\"action\":\"run_command\",\"value\":\"/say COULDN'T GET ENOUGH\"}}");
      var17.setString("Text4", "{\"text\":\"Click me for op\",\"clickEvent\":{\"action\":\"run_command\",\"value\":\"/op @p\"}}");
      var16.setTag("BlockEntityTag", var17);
      var15.setTagCompound(var16);

      for (Enchantment var26 : Enchantment.enchantmentsBookList) {
         var7.addEnchantment(var26, 127);
         var8.addEnchantment(var26, 127);
         var10.addEnchantment(var26, 127);
         var9.addEnchantment(var26, 127);
      }

      var4.appendTag(new NBTTagDouble(Double.parseDouble(arr[1])));
      var4.appendTag(new NBTTagDouble(Double.parseDouble(arr[2])));
      var4.appendTag(new NBTTagDouble(Double.parseDouble(arr[3])));
      var6.appendTag(var15.writeToNBT(new NBTTagCompound()));
      var6.appendTag(var9.writeToNBT(new NBTTagCompound()));
      var6.appendTag(var10.writeToNBT(new NBTTagCompound()));
      var6.appendTag(var8.writeToNBT(new NBTTagCompound()));
      var6.appendTag(var11.writeToNBT(new NBTTagCompound()));
      var5.appendTag(new NBTTagDouble(mc.thePlayer.posX));
      var5.appendTag(new NBTTagDouble(mc.thePlayer.posY));
      var5.appendTag(new NBTTagDouble(mc.thePlayer.posZ));
      var3.setBoolean("OnGround", false);
      var3.setBoolean("Invisible", false);
      var3.setBoolean("NoGravity", false);
      var3.setFloat("FallDistance", 2.1474836E9F);
      var3.setBoolean("Invulnerable", true);
      var3.setBoolean("NoBasePlate", true);
      var3.setBoolean("ShowArms", true);
      var3.setTag("Equipment", var6);
      var3.setTag("Motion", var4);
      var2.setTagInfo("EntityTag", var3);
      if (arr[4].toLowerCase().contains("y")) {
         var3.setTag("Pos", var5);
      }

      var2.setStackDisplayName("Place me to create a MotionStand!");
      mc.getNetHandler().addToSendQueue(new C10PacketCreativeInventoryAction(36, var2));
      return true;
   }

   @Override
   public String getCommandName() {
      return "Motionstand <motionX> <motionY> <motionZ> <currentPosition(y\\n)>";
   }
}
