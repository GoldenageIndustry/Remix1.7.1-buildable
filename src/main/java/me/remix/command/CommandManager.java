package me.remix.command;

import java.util.Arrays;
import xyz.vladymyr.velix.util.Logger;

public final class CommandManager {
   private final CommandResultFactory commandResultFactory;
   private final ICommandHandler commandHandler = new CommandHandler();
   public static final Logger LOGGER = new ChatCommandLogger();

   public CommandResultFactory getCommandResultFactory() {
      return this.commandResultFactory;
   }

   public ICommandHandler getCommandHandler() {
      return this.commandHandler;
   }

   private CommandManager() {
      this.commandHandler
         .getCommands()
         .addAll(
            Arrays.asList(
               new ToggleCommand(),
               new BindCommand(),
               new ClearChatCommand(),
               new PrefixCommand(),
               new SpamCommand(),
               new HelpCommand(),
               new ConfigCommand(),
               new FakeHackerCommand(),
               new BookCommand(),
               new AuthmeCommand(),
               new BindsCommand(),
               new TargetCommand(),
               new PathfindCommand(),
               new PortScanCommand(),
               new VClipCommand(),
               new HClipCommand(),
               new FinalKillCounterCommand(),
               new ClientNameCommand(),
               new NickCommand(),
               new HologramCommand(),
               new MotionStandCommand(),
               new KickAllCommand(),
               new VisibleCommand(),
               new FriendCommand(),
               new SettingCommand(),
               new SayingsCommand(),
               new AutoConfigCommand(),
               new TpCommand(),
               new KillsultsCommand()
            )
         );
      this.commandResultFactory = new CommandPacketHandler(this);
   }

   public static void logError(String string) {
      LOGGER.logError(string);
   }
}
