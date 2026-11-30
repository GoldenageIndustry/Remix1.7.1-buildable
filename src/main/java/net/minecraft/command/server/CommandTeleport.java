package net.minecraft.command.server;

import java.util.EnumSet;
import java.util.List;
import net.minecraft.command.CommandBase;
import net.minecraft.command.CommandException;
import net.minecraft.command.ICommandSender;
import net.minecraft.command.WrongUsageException;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.network.play.server.S08PacketPlayerPosLook;
import net.minecraft.server.MinecraftServer;
import net.minecraft.util.BlockPos;
import net.minecraft.util.MathHelper;

public class CommandTeleport extends CommandBase {
   public String getCommandName() {
      return "tp";
   }

   public int getRequiredPermissionLevel() {
      return 2;
   }

   public String getCommandUsage(ICommandSender sender) {
      return "commands.tp.usage";
   }

   public void processCommand(ICommandSender sender, String[] args) throws CommandException {
      if(args.length < 1) {
         throw new WrongUsageException("commands.tp.usage", new Object[0]);
      } else {
         byte b0 = 0;
         Object object;
         if(args.length != 2 && args.length != 4 && args.length != 6) {
            object = getCommandSenderAsPlayer(sender);
         } else {
            object = func_175768_b(sender, args[0]);
            b0 = 1;
         }

         if(args.length != 1 && args.length != 2) {
            if(args.length < b0 + 3) {
               throw new WrongUsageException("commands.tp.usage", new Object[0]);
            } else if(((Entity)object).worldObj != null) {
               int i = b0 + 1;
               CommandBase.CoordinateArg commandbase$coordinatearg = parseCoordinate(((Entity)object).posX, args[b0], true);
               CommandBase.CoordinateArg commandbase$coordinatearg1 = parseCoordinate(((Entity)object).posY, args[i++], 0, 0, false);
               CommandBase.CoordinateArg commandbase$coordinatearg2 = parseCoordinate(((Entity)object).posZ, args[i++], true);
               CommandBase.CoordinateArg commandbase$coordinatearg3 = parseCoordinate((double)((Entity)object).rotationYaw, args.length > i?args[i++]:"~", false);
               CommandBase.CoordinateArg commandbase$coordinatearg4 = parseCoordinate((double)((Entity)object).rotationPitch, args.length > i?args[i]:"~", false);
               if(object instanceof EntityPlayerMP) {
                  EnumSet enumset = EnumSet.noneOf(S08PacketPlayerPosLook.EnumFlags.class);
                  if(commandbase$coordinatearg.func_179630_c()) {
                     enumset.add(S08PacketPlayerPosLook.EnumFlags.X);
                  }

                  if(commandbase$coordinatearg1.func_179630_c()) {
                     enumset.add(S08PacketPlayerPosLook.EnumFlags.Y);
                  }

                  if(commandbase$coordinatearg2.func_179630_c()) {
                     enumset.add(S08PacketPlayerPosLook.EnumFlags.Z);
                  }

                  if(commandbase$coordinatearg4.func_179630_c()) {
                     enumset.add(S08PacketPlayerPosLook.EnumFlags.X_ROT);
                  }

                  if(commandbase$coordinatearg3.func_179630_c()) {
                     enumset.add(S08PacketPlayerPosLook.EnumFlags.Y_ROT);
                  }

                  float f = (float)commandbase$coordinatearg3.func_179629_b();
                  if(!commandbase$coordinatearg3.func_179630_c()) {
                     f = MathHelper.wrapAngleTo180_float(f);
                  }

                  float f1 = (float)commandbase$coordinatearg4.func_179629_b();
                  if(!commandbase$coordinatearg4.func_179630_c()) {
                     f1 = MathHelper.wrapAngleTo180_float(f1);
                  }

                  if(f1 > 90.0F || f1 < -90.0F) {
                     f1 = MathHelper.wrapAngleTo180_float(180.0F - f1);
                     f = MathHelper.wrapAngleTo180_float(f + 180.0F);
                  }

                  ((Entity)object).mountEntity((Entity)null);
                  ((EntityPlayerMP)object).playerNetServerHandler.setPlayerLocation(commandbase$coordinatearg.func_179629_b(), commandbase$coordinatearg1.func_179629_b(), commandbase$coordinatearg2.func_179629_b(), f, f1, enumset);
                  ((Entity)object).setRotationYawHead(f);
               } else {
                  float f2 = (float)MathHelper.wrapAngleTo180_double(commandbase$coordinatearg3.func_179628_a());
                  float f3 = (float)MathHelper.wrapAngleTo180_double(commandbase$coordinatearg4.func_179628_a());
                  if(f3 > 90.0F || f3 < -90.0F) {
                     f3 = MathHelper.wrapAngleTo180_float(180.0F - f3);
                     f2 = MathHelper.wrapAngleTo180_float(f2 + 180.0F);
                  }

                  ((Entity)object).setLocationAndAngles(commandbase$coordinatearg.func_179628_a(), commandbase$coordinatearg1.func_179628_a(), commandbase$coordinatearg2.func_179628_a(), f2, f3);
                  ((Entity)object).setRotationYawHead(f2);
               }

               notifyOperators(sender, this, "commands.tp.success.coordinates", new Object[]{((Entity)object).getName(), Double.valueOf(commandbase$coordinatearg.func_179628_a()), Double.valueOf(commandbase$coordinatearg1.func_179628_a()), Double.valueOf(commandbase$coordinatearg2.func_179628_a())});
            }
         } else {
            Entity entity = func_175768_b(sender, args[args.length - 1]);
            if(entity.worldObj != ((Entity)object).worldObj) {
               throw new CommandException("commands.tp.notSameDimension", new Object[0]);
            } else {
               ((Entity)object).mountEntity((Entity)null);
               if(object instanceof EntityPlayerMP) {
                  ((EntityPlayerMP)object).playerNetServerHandler.setPlayerLocation(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, entity.rotationPitch);
               } else {
                  ((Entity)object).setLocationAndAngles(entity.posX, entity.posY, entity.posZ, entity.rotationYaw, entity.rotationPitch);
               }

               notifyOperators(sender, this, "commands.tp.success", new Object[]{((Entity)object).getName(), entity.getName()});
            }
         }
      }
   }

   public List<String> addTabCompletionOptions(ICommandSender sender, String[] args, BlockPos pos) {
      return args.length != 1 && args.length != 2?null:getListOfStringsMatchingLastWord(args, MinecraftServer.getServer().getAllUsernames());
   }

   public boolean isUsernameIndex(String[] args, int index) {
      return index == 0;
   }
}
