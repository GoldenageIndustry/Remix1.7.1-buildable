package me.remix.module;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import me.remix.module.combat.AimAssist;
import me.remix.module.combat.AntiBot;
import me.remix.module.combat.AutoHeal;
import me.remix.module.combat.BehindModule;
import me.remix.module.combat.BowAimbot;
import me.remix.module.combat.Criticals;
import me.remix.module.combat.FastBow;
import me.remix.module.combat.KillAura;
import me.remix.module.combat.KnockbackPlus;
import me.remix.module.combat.Reach;
import me.remix.module.combat.Regen;
import me.remix.module.combat.TargetStrafe;
import me.remix.module.combat.TpAura;
import me.remix.module.combat.Velocity;
import me.remix.module.misc.AutoHypixel;
import me.remix.module.misc.BanCheckerModule;
import me.remix.module.misc.BuildBattlesModule;
import me.remix.module.misc.ChatBypass;
import me.remix.module.misc.Disabler;
import me.remix.module.misc.HackerDetector;
import me.remix.module.misc.HealthListener;
import me.remix.module.misc.Killsults;
import me.remix.module.misc.PluginsModule;
import me.remix.module.misc.ServerCrasher;
import me.remix.module.misc.Spammer;
import me.remix.module.movement.Blink;
import me.remix.module.movement.Flight;
import me.remix.module.movement.GhostHandModule;
import me.remix.module.movement.HighJump;
import me.remix.module.movement.Jesus;
import me.remix.module.movement.LongJump;
import me.remix.module.movement.NoClip;
import me.remix.module.movement.NoSlow;
import me.remix.module.movement.ParkourModule;
import me.remix.module.movement.Phase;
import me.remix.module.movement.Sneak;
import me.remix.module.movement.Speed;
import me.remix.module.movement.Spider;
import me.remix.module.movement.Sprint;
import me.remix.module.movement.Step;
import me.remix.module.movement.Terrain;
import me.remix.module.movement.Unstuck;
import me.remix.module.player.AntiTrap;
import me.remix.module.player.AutoConfigModule;
import me.remix.module.player.AutoFish;
import me.remix.module.player.AutoMlg;
import me.remix.module.player.AutoRespawnModule;
import me.remix.module.player.AutoTool;
import me.remix.module.player.BookControlModule;
import me.remix.module.player.ChestAura;
import me.remix.module.player.ChestStealer;
import me.remix.module.player.CreativeDrop;
import me.remix.module.player.Derp;
import me.remix.module.player.FakeHacker;
import me.remix.module.player.FastPlace;
import me.remix.module.player.FastUse;
import me.remix.module.player.InfiniteModule;
import me.remix.module.player.InventoryActionsModule;
import me.remix.module.player.InventoryManager;
import me.remix.module.player.InventoryPlus;
import me.remix.module.player.KeepRotationsModule;
import me.remix.module.player.NoFall;
import me.remix.module.player.NoSwing;
import me.remix.module.player.PingSpoof;
import me.remix.module.player.PotionSaverModule;
import me.remix.module.player.Scaffold;
import me.remix.module.player.SignControl;
import me.remix.module.player.Spleef;
import me.remix.module.player.Timer;
import me.remix.module.render.BlockAnimation;
import me.remix.module.render.CameraModule;
import me.remix.module.render.CaveFinderModule;
import me.remix.module.render.ChamsModule;
import me.remix.module.render.ClickGuiModule;
import me.remix.module.render.CrackModule;
import me.remix.module.render.FardModule;
import me.remix.module.render.Freecam;
import me.remix.module.render.Fullbright;
import me.remix.module.render.HudModule;
import me.remix.module.render.NameProtect;
import me.remix.module.render.Nametags;
import me.remix.module.render.NoRender;
import me.remix.module.render.Radar;
import me.remix.module.render.Rotation;
import me.remix.module.render.Spectator;
import me.remix.module.render.StorageESP;
import me.remix.module.render.Tracers;
import me.remix.module.render.Trajectories;
import me.remix.module.render.VanishDetector;
import me.remix.module.render.WireFrameModule;
import me.remix.module.render.WorldTime;
import me.remix.module.render.XRay;
import me.remix.module.world.CivBreak;
import me.remix.module.world.FollowModule;
import me.remix.module.world.Fucker;
import me.remix.module.world.HardcoreStatus;
import me.remix.module.world.LocrawListener;
import me.remix.module.world.MegaWallsChatModule;
import me.remix.module.world.Nuker;
import me.remix.module.world.SpeedMine;
import me.remix.setting.Setting;

public final class ModuleManager {
   public final Fucker fucker;
   public final CreativeDrop creativeDrop;
   public final Scaffold scaffold;
   public final Tracers tracers;
   public final HighJump highJump;
   public final VanishDetector vanishDetector;
   public final InventoryManager inventoryManager;
   public final WireFrameModule wireFrame;
   public final ServerCrasher serverCrasher;
   public final Velocity phase;
   public final CrackModule crack;
   public final NoSlow noSlow;
   public final Nuker nuker;
   public final BlockAnimation blockAnimation;
   public final Spleef spleef;
   public final CaveFinderModule caveFinder;
   public final FastPlace fastPlace;
   public final ParkourModule parkour;
   public final AutoConfigModule autoConfig;
   public final NameProtect nameProtect;
   public final KnockbackPlus knockbackPlus;
   public final AntiTrap antiTrap;
   public final Fullbright fullbright;
   public final Timer timer;
   public final BehindModule behind;
   public final FardModule fard;
   public final SignControl signControl;
   public final TpAura tpAura;
   public final LongJump longJump;
   public final LocrawListener locrawListener;
   public final AutoMlg autoMlg;
   public final Spider spider;
   public final CameraModule camera;
   public final Sprint sprint;
   private static final EnumMap<ClientModuleCategory, List<ClientModule>> MODULES_BY_CATEGORY = new EnumMap<>(ClientModuleCategory.class);
   public final HealthListener healthListener;
   public final ChatBypass chatBypass;
   public final ChestStealer chestStealer;
   public final Disabler disabler;
   public final FastBow fastBow;
   public final Radar radar;
   public final Jesus jesus;
   public final Sneak sneak;
   public final GhostHandModule ghostHand;
   public final KeepRotationsModule keepRotations;
   public final PotionSaverModule potionSaver;
   public final NoFall noFall;
   public final Freecam freecam;
   public final TargetStrafe targetStrafe;
   public final ChestAura chestAura;
   public final FastUse fastUse;
   public final Criticals criticals;
   public final NoClip noClip;
   public final BuildBattlesModule buildBattles;
   public final Derp derp;
   public final PluginsModule plugins;
   public final FakeHacker fakeHacker;
   public final MegaWallsChatModule megaWallsChat;
   public final Spectator spectator;
   public final Terrain terrain;
   public final AutoTool autoTool;
   public final Phase phaseModule;
   public final BowAimbot bowAimbot;
   public final Rotation rotation;
   public final Unstuck unstuck;
   public final PingSpoof pingSpoof;
   public final Blink blink;
   public final Reach reach;
   public final AutoHeal autoHeal;
   public final InventoryPlus inventoryPlus;
   public final Step step;
   public final HackerDetector hackerDetector;
   public final InfiniteModule infinite;
   public final InventoryActionsModule inventoryActions = new InventoryActionsModule();
   public final NoRender noRender;
   public final Trajectories trajectories;
   public final NoSwing noSwing;
   public final StorageESP storageEsp;
   public final AimAssist aimAssist;
   public final WorldTime worldTime;
   public final HudModule hud;
   public final AntiBot antiBot;
   public static final List<ToggleableModule> MODULES = new ArrayList<>();
   public final Flight flight;
   public final Regen regen;
   public final ChamsModule chams;
   public final BookControlModule bookControl;
   public final ClickGuiModule clickGui;
   public final XRay xray;
   public final KillAura killAura;
   public final SpeedMine speedMine;
   public final CivBreak civBreak;
   public final AutoRespawnModule autoRespawn;
   public final Killsults killsults;
   public final AutoFish autoFish;
   public final Spammer spammer;
   public final Nametags nametags;
   public final Speed speed;
   public final HardcoreStatus hardcoreStatus;
   public final AutoHypixel autoHypixel;
   public final BanCheckerModule banChecker = new BanCheckerModule();
   public final FollowModule follow;

   public ToggleableModule getModuleByName(String string) {
      Setting.isStaticDebugEnabled();
      int var3 = 0;

      for (int var4 = MODULES.size(); var3 < var4; var3++) {
         ToggleableModule var5 = MODULES.get(var3);
         if (var5.getName().equalsIgnoreCase(string)) {
            return var5;
         }
      }

      return null;
   }

   public static List<ClientModule> getModulesByCategory(ClientModuleCategory eM) {
      if (MODULES_BY_CATEGORY.containsKey(eM)) {
         return MODULES_BY_CATEGORY.get(eM);
      }

      ArrayList var2 = new ArrayList();
      int var3 = 0;

      for (int var4 = MODULES.size(); var3 < var4; var3++) {
         ClientModule var5 = MODULES.get(var3);
         if (var5.getCategory().equals(eM)) {
            var2.add(var5);
         }
      }

      MODULES_BY_CATEGORY.put(eM, var2);
      return var2;
   }

   private static int getModuleNameLength(ToggleableModule c) {
      return c.getDescription().length();
   }

   private ModuleManager() {
      this.megaWallsChat = new MegaWallsChatModule();
      this.hardcoreStatus = new HardcoreStatus();
      this.locrawListener = new LocrawListener();
      this.healthListener = new HealthListener();
      Collections.addAll(
         MODULES,
         this.aimAssist = new AimAssist(),
         this.killAura = new KillAura(),
         this.autoHeal = new AutoHeal(),
         this.bowAimbot = new BowAimbot(),
         this.criticals = new Criticals(),
         this.reach = new Reach(),
         this.fastBow = new FastBow(),
         this.regen = new Regen(),
         this.targetStrafe = new TargetStrafe(),
         this.tpAura = new TpAura(),
         this.phase = new Velocity(),
         this.knockbackPlus = new KnockbackPlus(),
         this.bookControl = new BookControlModule(),
         this.buildBattles = new BuildBattlesModule(),
         this.chatBypass = new ChatBypass(),
         this.creativeDrop = new CreativeDrop(),
         this.ghostHand = new GhostHandModule(),
         this.hackerDetector = new HackerDetector(),
         this.phaseModule = new Phase(),
         this.pingSpoof = new PingSpoof(),
         this.plugins = new PluginsModule(),
         this.serverCrasher = new ServerCrasher(),
         this.signControl = new SignControl(),
         this.spammer = new Spammer(),
         this.vanishDetector = new VanishDetector(),
         this.clickGui = new ClickGuiModule(),
         this.follow = new FollowModule(),
         this.behind = new BehindModule(),
         this.blink = new Blink(),
         this.flight = new Flight(),
         this.freecam = new Freecam(),
         this.highJump = new HighJump(),
         this.inventoryPlus = new InventoryPlus(),
         this.jesus = new Jesus(),
         this.longJump = new LongJump(),
         this.noSlow = new NoSlow(),
         this.parkour = new ParkourModule(),
         this.sneak = new Sneak(),
         this.speed = new Speed(),
         this.spider = new Spider(),
         this.sprint = new Sprint(),
         this.step = new Step(),
         this.terrain = new Terrain(),
         this.timer = new Timer(),
         this.autoFish = new AutoFish(),
         this.autoMlg = new AutoMlg(),
         this.autoHypixel = new AutoHypixel(),
         this.autoTool = new AutoTool(),
         this.chestAura = new ChestAura(),
         this.chestStealer = new ChestStealer(),
         this.derp = new Derp(),
         this.fastPlace = new FastPlace(),
         this.fastUse = new FastUse(),
         this.inventoryManager = new InventoryManager(),
         this.killsults = new Killsults(),
         this.noClip = new NoClip(),
         this.noFall = new NoFall(),
         this.keepRotations = new KeepRotationsModule(),
         this.noSwing = new NoSwing(),
         this.potionSaver = new PotionSaverModule(),
         this.autoRespawn = new AutoRespawnModule(),
         this.speedMine = new SpeedMine(),
         this.unstuck = new Unstuck(),
         this.antiBot = new AntiBot(),
         this.antiTrap = new AntiTrap(),
         this.autoConfig = new AutoConfigModule(),
         this.civBreak = new CivBreak(),
         this.disabler = new Disabler(),
         this.fakeHacker = new FakeHacker(),
         this.fucker = new Fucker(),
         this.infinite = new InfiniteModule(),
         this.nuker = new Nuker(),
         this.scaffold = new Scaffold(),
         this.spleef = new Spleef(),
         this.worldTime = new WorldTime(),
         this.blockAnimation = new BlockAnimation(),
         this.camera = new CameraModule(),
         this.caveFinder = new CaveFinderModule(),
         this.chams = new ChamsModule(),
         this.storageEsp = new StorageESP(),
         this.crack = new CrackModule(),
         this.trajectories = new Trajectories(),
         this.nameProtect = new NameProtect(),
         this.nametags = new Nametags(),
         this.radar = new Radar(),
         this.fullbright = new Fullbright(),
         this.hud = new HudModule(),
         this.noRender = new NoRender(),
         this.spectator = new Spectator(),
         this.tracers = new Tracers(),
         this.wireFrame = new WireFrameModule(),
         this.xray = new XRay(),
         this.fard = new FardModule(),
         this.rotation = new Rotation()
      );
      MODULES.sort(Comparator.comparingInt(ModuleManager::getModuleNameLength));
   }
}
