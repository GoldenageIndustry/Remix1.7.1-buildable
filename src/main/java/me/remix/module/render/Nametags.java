package me.remix.module.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.Map.Entry;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.command.TargetCommand;
import me.remix.event.EventHandler;
import me.remix.event.EventPriority;
import me.remix.event.impl.Render2DEvent;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.combat.AntiBot;
import me.remix.module.misc.AutoHypixel;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RayCastUtils;
import me.remix.util.RenderUtils;
import me.remix.util.enums.HealthDisplayMode;
import me.remix.util.enums.HudColorTheme;
import me.remix.util.enums.TrajectoryShapeMode;
import me.remix.util.enumval.HealthAndGameTypeEnumOrdinals;
import me.remix.util.vecmath.Vector2f;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.network.NetworkPlayerInfo;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.entity.RenderItem;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.monster.EntityGolem;
import net.minecraft.entity.monster.EntityMob;
import net.minecraft.entity.monster.EntitySlime;
import net.minecraft.entity.passive.EntityAnimal;
import net.minecraft.entity.passive.EntityBat;
import net.minecraft.entity.passive.EntitySquid;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.Item;
import net.minecraft.item.ItemArmor;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemTool;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.scoreboard.ScorePlayerTeam;
import net.minecraft.scoreboard.Team;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import net.minecraft.util.StatCollector;
import net.minecraft.world.WorldSettings.GameType;
import org.lwjgl.opengl.Display;

public final class Nametags extends ToggleableModule {
   private final Setting hoverPingSetting;
   private final Setting armorBackgroundSetting;
   private final Setting neutralEntitiesSetting;
   private final Setting<HudDisplayStyle> pingStyleSetting;
   private final Setting hoverHealthSetting;
   private final Setting pingSetting;
   private final Setting mobsSetting;
   private final Setting<HealthDisplayMode> healthStyleSetting = new Setting<>("HealthStyle", this, HealthDisplayMode.HEALTH_BAR);
   private final Setting hoverArmorSetting;
   private final Setting invisiblesSetting;
   private final Setting teamColorSetting;
   private final Setting playersSetting;
   private final Setting gameModeSetting;
   private final Setting animalsSetting;
   private final Setting healthSetting;
   private final Setting armorSetting;
   private final Setting hoverGameModeSetting;

   public Nametags() {
      super("NameTags", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.pingStyleSetting = new Setting<>("PingStyle", this, HudDisplayStyle.NUMERIC);
      this.healthSetting = new Setting("Health", this, true);
      this.hoverHealthSetting = new Setting("HoverHealth", this, false);
      this.pingSetting = new Setting("Ping", this, true);
      this.hoverPingSetting = new Setting("HoverPing", this, true);
      this.gameModeSetting = new Setting("GameMode", this, true);
      this.hoverGameModeSetting = new Setting("HoverGameMode", this, false);
      this.armorSetting = new Setting("Armor", this, true);
      this.hoverArmorSetting = new Setting("HoverArmor", this, true);
      this.armorBackgroundSetting = new Setting("ArmorBackground", this, true);
      this.teamColorSetting = new Setting("TeamColor", this, false);
      this.playersSetting = new Setting("Players", this, true);
      this.mobsSetting = new Setting("Mobs", this, false);
      this.animalsSetting = new Setting("Animals", this, false);
      this.neutralEntitiesSetting = new Setting("Neutral", this, false);
      this.invisiblesSetting = new Setting("Invisibles", this, true);
   }

   private int hsvToRgb(float float1, float float2, float float3) {
      int var5 = (int)(float1 * 6.0F) % 6;
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      float var6 = float1 * 6.0F - var5;
      float var7 = float3 * (1.0F - float2);
      float var8 = float3 * (1.0F - var6 * float2);
      String var4 = var10000;
      float var9 = float3 * (1.0F - (1.0F - var6) * float2);
      float var10;
      float var11;
      float var12;
      switch (var5) {
         case 0:
            var10 = float3;
            var11 = var9;
            var12 = var7;
            if (var4 != null) {
               break;
            }
         case 1:
            var10 = var8;
            var11 = float3;
            var12 = var7;
            if (var4 != null) {
               break;
            }
         case 2:
            var10 = var7;
            var11 = float3;
            var12 = var9;
            if (var4 != null) {
               break;
            }
         case 3:
            var10 = var7;
            var11 = var8;
            var12 = float3;
            if (var4 != null) {
               break;
            }
         case 4:
            var10 = var9;
            var11 = var7;
            var12 = float3;
            if (var4 != null) {
               break;
            }
         case 5:
            var10 = float3;
            var11 = var7;
            var12 = var8;
            if (var4 == null) {
               throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + float1 + ", " + float2 + ", " + float3);
            }
            break;
         default:
            throw new RuntimeException("Something went wrong when converting from HSV to RGB. Input was " + float1 + ", " + float2 + ", " + float3);
      }

      int var13 = MathHelper.clamp_int((int)(var10 * 255.0F), 0, 255);
      int var14 = MathHelper.clamp_int((int)(var11 * 255.0F), 0, 255);
      int var15 = MathHelper.clamp_int((int)(var12 * 255.0F), 0, 255);
      return var13 << 16 | var14 << 8 | var15;
   }

   private int getHealthColor(EntityLivingBase iC) {
      float var2 = iC.getHealth();
      float var3 = iC.getMaxHealth();
      float var4 = Math.max(0.0F, Math.min(var2, var3) / var3);
      return this.hsvToRgb(var4 / 3.0F, 1.0F, 1.0F) | 0xFF000000;
   }

   public boolean shouldRenderNametag(Entity gL) {
      AntiBot var2 = RemixClientBootstrap.moduleManager.antiBot;
      return gL != minecraft.thePlayer
         && (!gL.isInvisible() || this.invisiblesSetting.getBooleanValue())
         && (
            gL instanceof EntityPlayer && this.playersSetting.getBooleanValue() && (!var2.isVisible() || !var2.isBot(gL))
               || gL instanceof EntityAnimal && this.animalsSetting.getBooleanValue()
               || (gL instanceof EntityMob || gL instanceof EntityGolem || gL instanceof EntitySlime) && this.mobsSetting.getBooleanValue()
               || (gL instanceof EntityBat || gL instanceof EntitySquid || gL instanceof EntityVillager) && this.neutralEntitiesSetting.getBooleanValue()
         );
   }

   private float getRoundedHealth(EntityLivingBase iC) {
      int var2 = (int)Math.ceil(iC.getHealth());
      int var3 = (int)(var2 + 0.5F);
      return var3;
   }

   private float roundToIncrement(float float1, float float2) {
      return Math.round(float1 * (1.0F / float2)) / (1.0F / float2);
   }

   public boolean isInsideRenderBounds(int integer1, int integer2, Vector2f cv3, Vector2f cv4) {
      return integer1 >= cv3.getY()
         && integer1 <= cv3.getY() + cv4.getY()
         && Display.getHeight() - integer2 >= cv3.getX()
         && Display.getHeight() - integer2 <= cv3.getX() + cv4.getX();
   }

   @EventHandler(mc = Render2DEvent.class, afS = EventPriority.HIGH)
   public void onRender2D(Render2DEvent lpT2) {
      ScaledResolution var3 = lpT2.getScaledResolution();
      double var4 = var3.getScaleFactor();
      GlStateManager.pushMatrix();
      GlStateManager.scale(1.0 / var4, 1.0 / var4, 1.0 / var4);
      EntityPlayerSP var6 = minecraft.thePlayer;
      FontRenderer var7 = minecraft.fontRendererObj;
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      MovingObjectPosition var8 = RayCastUtils.rayTrace(new float[]{var6.rotationYaw, var6.rotationPitch}, 255.0, true, 1.0F);
      String var2 = var10000;

      for (Entry var11 : RemixClientBootstrap.moduleManager.trajectories.entityProjectionMap.entrySet()) {
         EntityLivingBase var12 = (EntityLivingBase)var11.getKey();
         if (this.shouldRenderNametag(var12)) {
            double[][] var13 = (double[][])var11.getValue();
            double var14 = 0.0 / 0.0;
            double var16 = 0.0 / 0.0;
            double var18 = 0.0 / 0.0;
            double var20 = 0.0 / 0.0;
            double var22 = 0.0 / 0.0;
            double var24 = 0.0 / 0.0;
            int var26 = 0;
            int var27 = var13.length;

            while (var26 < var27) {
               double[] var28 = var13[var26];
               var14 = Math.min(Double.isNaN(var14) ? var28[0] : var14, var28[0]);
               var16 = Math.min(Double.isNaN(var16) ? var28[1] : var16, var28[1]);
               var18 = Math.min(Double.isNaN(var18) ? var28[2] : var18, var28[2]);
               var20 = Math.max(Double.isNaN(var20) ? var28[0] : var20, var28[0]);
               var22 = Math.max(Double.isNaN(var22) ? var28[1] : var22, var28[1]);
               var24 = Math.max(Double.isNaN(var24) ? var28[2] : var24, var28[2]);
               var26++;
               if (var2 == null) {
                  break;
               }
            }

            if (var18 < 0.0 || var18 >= 1.0 || var24 < 0.0 || var24 >= 1.0) {
               continue;
            }

            String var74;
            boolean var73;
            label444: {
               var73 = false;
               var26 = -1;
               var73 = var12 instanceof EntityPlayer;
               var74 = var12.getName();
               if (var73 && (var74.equals("Vladymyr") || var74.equals("CumHam") || TargetCommand.isTarget(var12))) {
                  var26 = HudColorTheme.getRainbowColor(15000.0, 1).getRGB();
                  if (var2 != null) {
                     break label444;
                  }
               }

               if (!RemixClientBootstrap.nameAliasRegistry.hasAlias(var74)) {
                  boolean var29 = var73 && this.teamColorSetting.getBooleanValue();
                  if (var29) {
                     EntityPlayer var30 = (EntityPlayer)var12;
                     Team var31 = var30.getTeam();
                     if (var31 instanceof ScorePlayerTeam) {
                        ScorePlayerTeam var32 = (ScorePlayerTeam)var31;
                        String var33 = var32.getColorPrefix();
                        if (var33.length() >= 2) {
                           boolean var34 = false;
                           char var35 = var33.charAt(0);
                           if (var35 == 167) {
                              int var36 = "0123456789abcdefklmnor".indexOf(var33.toLowerCase().charAt(1));
                              if (var36 != -1) {
                                 var26 = var7.colorCode[var36];
                              }
                           }
                        }
                     }
                  }

                  label407: {
                     if (var12.isSneaking()) {
                        var26 = -1048576;
                        if (var2 != null) {
                           break label407;
                        }
                     }

                     if (var12.isInvisible()) {
                        var26 = -13312;
                     }
                  }

                  if (var2 != null) {
                     break label444;
                  }
               }

               var26 = 3173872;
            }

            double var75 = (var14 + var20) / 2.0;
            int var76 = var7.FONT_HEIGHT;
            double var77 = var16;
            RemixClientBootstrap var109 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            AutoHypixel var80 = RemixClientBootstrap.moduleManager.autoHypixel;
            boolean var37 = var80.isVisible() && var80.bountyHunterSetting.getBooleanValue();
            int var38 = -1;
            if (var37) {
               var38 = var80.extractGoldAmount(var12);
               var37 = var38 != -1;
            }

            do {
               var77 -= 13.0;
               int var78 = var7.getStringWidth(var74) / 2;
               int var79 = var76 / 2;
               RenderUtils.drawRoundedRectFilled(
                  var75 - var78 - 2.0, var77 - var79 + 2.0, var75 + var78 + 2.0, var77 + var79 * 2, 1.0, this.applyAlpha(-2147483648, 0.2F)
               );
               Gui.drawRect(var75 - var78 - 2.0, var77 - var79 + 2.0, var75 + var78 + 2.0, var77 + var79 * 2 + 1.0, -2147483648);
               var7.drawString(var74, (int)var75 - var78, (int)var77, var26, true);
               if (var26 == -662245 && var2 != null) {
                  break;
               }

               boolean var39 = this.isInsideRenderBounds(
                  var3.getScaledWidth(),
                  var3.getScaledHeight(),
                  new Vector2f((float)(var75 - var78 - 2.0), (float)(var77 - var79 + 2.0)),
                  new Vector2f(var78 * 2 + 2.0F, var76)
               );
               if (!var39) {
                  var39 = var8 != null && var8.entityHit == var12;
               }

               NetworkPlayerInfo var40 = minecraft.getNetHandler().getPlayerInfo(var74);
               boolean var41 = var73 && this.gameModeSetting.getBooleanValue() && (!this.hoverGameModeSetting.getBooleanValue() || var39);
               boolean var42 = false;
               if (var41) {
                  GameType var43 = GameType.NOT_SET;
                  GameType var44 = var40 != null ? var40.getGameType() : var43;
                  if (var44 != var43) {
                     String var45 = var44.getName().substring(0, 1);
                     EnumChatFormatting var46;
                     switch (HealthAndGameTypeEnumOrdinals.GAME_TYPE_ORDINALS[var44.ordinal()]) {
                        case 1:
                           var46 = EnumChatFormatting.GREEN;
                           if (var2 != null) {
                              break;
                           }
                        case 2:
                           var46 = EnumChatFormatting.YELLOW;
                           if (var2 != null) {
                              break;
                           }
                        case 3:
                        case 4:
                           var46 = EnumChatFormatting.GRAY;
                           if (var2 != null) {
                              break;
                           }
                        default:
                           var46 = EnumChatFormatting.WHITE;
                     }

                     var42 = true;
                     String var47 = String.format("§7[%s%s§7]", var46, var45);
                     double var48 = var7.getStringWidth(var47) >> 1;
                     RenderUtils.drawRoundedRectFilled(
                        var75 - (var78 + 4),
                        var77 - var79 + 2.0,
                        var75 - (var78 + var48 * 2.0 + 6.0),
                        var77 + var79 + 5.0,
                        1.0,
                        this.applyAlpha(-2147483648, 0.2F)
                     );
                     Gui.drawRect(var75 - (var78 + 4), var77 - var79 + 2.0, var75 - (var78 + var48 * 2.0 + 6.0), var77 + var79 + 5.0, -2147483648);
                     var7.drawStringWithShadow(var47, (int)(var75 - (var78 + var48 * 2.0 + 4.0)), (int)(var77 - var79 + 4.0), -1);
                  }
               }

               if (var73 && this.pingSetting.getBooleanValue() && (!this.hoverPingSetting.getBooleanValue() || var39)) {
                  int var81 = var40 != null ? var40.getResponseTime() : 0;
                  label300:
                  if (var81 != 0) {
                     boolean var84 = this.pingStyleSetting.getModeValue() == HudDisplayStyle.NUMERIC;
                     String var87 = String.format("§7[§f%s§7]", var81);
                     double var90 = var84 ? var7.getStringWidth(var87) >> 1 : 8.0;
                     double var99 = var42 ? 14.0 : 1.0;
                     double var50 = var84 ? (var42 ? 9 : 4) : 10.0;
                     double var52 = var78 + var90 * 3.0 + var99 + (var42 ? 0 : -3);
                     double var54 = var75 - (var78 + var90 * 3.0 + var99);
                     RenderUtils.drawRoundedRectFilled(
                        var75 - (var78 + var99 + var50), var77 - var79 + 2.0, var54, var77 + var79 + 3.0, 1.0, this.applyAlpha(-2147483648, 0.2F)
                     );
                     Gui.drawRect(var75 - (var78 + var99 + var50), var77 - var79 + 2.0, var54, var77 + var79 + 5.0, -2147483648);
                     if (var84) {
                        var7.drawStringWithShadow(var87, (int)(var75 - var52), (int)(var77 - var79 + 4.0), -1);
                        if (var2 != null) {
                           break label300;
                        }
                     }

                     minecraft.ingameGUI.getTabList().drawPing((int)(var75 - var52) + 15, 0, (int)(var77 - var79 + 4.0), var40);
                  }
               }

               label316:
               if (this.healthSetting.getBooleanValue() && (!this.hoverHealthSetting.getBooleanValue() || var39)) {
                  float var82 = this.getRoundedHealth(var12);
                  HealthDisplayMode var85 = this.healthStyleSetting.getModeValue();
                  boolean var88 = var85 == HealthDisplayMode.NUMERIC;
                  if (var88) {
                     float var91 = (var78 + 2) * (var82 / var12.getMaxHealth());
                     Gui.drawRect(var75 - var78 - 2.0, var77 + var79 + 4.0, var75 + var78 + 2.0, var77 + var79 + 7.0, -9892341);
                     Gui.drawRect(var75 - var78 - 2.0, var77 + var79 + 4.0, var75 - var78 - 2.0 + var91 * 2.0F, var77 + var79 + 7.0, this.getHealthColor(var12));
                     if (var2 != null) {
                        break label316;
                     }
                  }

                  StringBuilder var92 = new StringBuilder();
                  switch (HealthAndGameTypeEnumOrdinals.HUD_FORMAT_ORDINALS[var85.ordinal()]) {
                     case 1:
                        var92.append(String.valueOf(var82).replace(".0", ""));
                        if (var2 != null) {
                           break;
                        }
                     case 2:
                        var92.append(String.valueOf(Math.round(var82 / var12.getMaxHealth() * 100.0F)).replace(".0", ""));
                        var92.append("%");
                  }

                  String var95 = var92.toString();
                  double var100 = var7.getStringWidth(var95) >> 1;
                  RenderUtils.drawRoundedRectFilled(
                     var75 + (var78 + 3),
                     var77 - var79 + 2.0,
                     var75 + (var78 + var100 * 2.0 + 4.0),
                     var77 + var79 + 5.0,
                     2.0,
                     this.applyAlpha(-2147483648, 0.2F)
                  );
                  Gui.drawRect(var75 + (var78 + 3), var77 - var79 + 2.0, var75 + (var78 + var100 * 2.0 + 4.0), var77 + var79 + 5.0, -2147483648);
                  var7.drawStringWithShadow(var95, (int)(var75 + (var78 + 4)), (int)(var77 - var79 + 4.0), this.getHealthColor(var12));
               }

               if (var73 && this.armorSetting.getBooleanValue() && (!this.hoverArmorSetting.getBooleanValue() || var39)) {
                  EntityPlayer var83 = (EntityPlayer)var12;
                  ArrayList var86 = new ArrayList();
                  ItemStack var89 = var83.getHeldItem();
                  if (var89 != null) {
                     ItemStack var93 = var89.copy();
                     Item var96 = var93.getItem();
                     if (var93.hasEffect() && (var96 instanceof ItemTool || var96 instanceof ItemArmor)) {
                        var93.stackSize = 1;
                     }

                     var86.add(var89);
                  }

                  ItemStack[] var94 = var83.inventory.armorInventory;
                  int var97 = 3;

                  while (var97 >= 0) {
                     ItemStack var101 = var94[var97];
                     if (var101 != null) {
                        var86.add(var101);
                     }

                     var97--;
                     if (var2 == null) {
                        break;
                     }
                  }

                  var97 = var86.size();
                  if (var97 != 0) {
                     boolean var102 = this.armorBackgroundSetting.getBooleanValue();
                     int var49 = (int)(var75 - var97 * (var102 ? 19 : 16));
                     int var103 = (int)(var77 * 2.0) - 80;
                     GlStateManager.pushMatrix();
                     GlStateManager.scale(2.0F, 2.0F, 2.0F);
                     RenderHelper.enableGUIStandardItemLighting();
                     Item var51 = Items.golden_apple;
                     RenderItem var104 = minecraft.getRenderItem();
                     int var53 = 0;

                     while (var53 < var97) {
                        double var105 = this.roundToIncrement(var49 + var53 * (var102 ? 38 : 32), 1.0F);
                        double var56 = this.roundToIncrement(var103, 1.0F);
                        GlStateManager.pushMatrix();
                        GlStateManager.translate(var105 / 2.0, var56 / 4.0, 0.0);
                        ItemStack var58 = (ItemStack)var86.get(var53);
                        if (var102) {
                           RenderUtils.drawRoundedRectFilled(2.0, 2.0, 15.0, 13.0, 4.0, this.applyAlpha(1073741824, 0.2F));
                           Gui.drawRect(-1.0, 0.0, 17.0, 16.0, -2147483648);
                        }

                        label369: {
                           var104.renderItemIntoGUI(var58, 0, 0);
                           var104.renderItemOverlayIntoGUI(var7, var58, 0, 0, "");
                           GlStateManager.scale(0.5, 0.5, 0.5);
                           GlStateManager.disableDepth();
                           GlStateManager.disableColorLogic();
                           NBTTagList var59 = var58.getEnchantmentTagList();
                           if (var58.getItem() == var51 && var58.hasEffect() && var58.getMetadata() > 0) {
                              Gui.drawRect(-2.0, 0.0, var7.getStringWidth("OP"), 8.0, 1073741824);
                              var7.drawStringWithShadow("OP", 0.0F, 0.0F, -65536);
                              if (var2 != null) {
                                 break label369;
                              }
                           }

                           label363:
                           if (var59 != null) {
                              byte var60 = 10;
                              int var61 = var59.tagCount();
                              if (var61 >= 6) {
                                 Gui.drawRect(-2.0, 0.0, var7.getStringWidth("OP") + 2, 8.0, -2145117178);
                                 var7.drawStringWithShadow("OP", 0.0F, 0.0F, -65536);
                                 if (var2 != null) {
                                    break label363;
                                 }
                              }

                              int var62 = var61 - 1;

                              while (var62 >= 0) {
                                 NBTTagCompound var63 = var59.getCompoundTagAt(var62);
                                 int var64 = var63.getInteger("lvl");
                                 int var65 = var63.getInteger("id");
                                 Enchantment var66 = Enchantment.getEnchantmentById(var65);
                                 if (var66 != null) {
                                    String var67 = StatCollector.translateToLocal(var66.getName());
                                    String[] var68 = var67.split(" ");
                                    StringBuilder var69 = new StringBuilder();
                                    int var70 = 0;
                                    int var71 = var68.length;

                                    while (var70 < var71) {
                                       var69.append(var68[var70].substring(0, 1).toUpperCase());
                                       var70++;
                                       if (var2 == null) {
                                          break;
                                       }
                                    }

                                    var67 = var69.append(var64).toString();
                                    Gui.drawRect(-2.0, var60 * 2 - 2, var7.getStringWidth(var67) + 2, var60 * 2 + 8, 1073741824);
                                    var7.drawStringWithShadow(var67, 0.0F, var60 * 2, -1);
                                    var60 = (byte)(var60 - 5);
                                 }

                                 var62--;
                                 if (var2 == null) {
                                    break;
                                 }
                              }
                           }
                        }

                        int var106 = var58.stackSize;
                        if (var53 == 0 && var106 != 1) {
                           String var107 = Integer.toString(var106);
                           Gui.drawRect(-2.0, 0.0, var7.getStringWidth(var107), 8.0, 1073741824);
                           var7.drawStringWithShadow(var107, 22.0F, 1.0F, 2345895);
                        }

                        GlStateManager.enableColorLogic();
                        GlStateManager.enableDepth();
                        GlStateManager.scale(2.0F, 2.0F, 2.0F);
                        GlStateManager.popMatrix();
                        var53++;
                        if (var2 == null) {
                           break;
                        }
                     }

                     RenderHelper.disableStandardItemLighting();
                     GlStateManager.popMatrix();
                  }
               }

               if (var37) {
                  var74 = var38 + "g";
                  var26 = -662245;
               }
            } while (var37);
         }

         if (var2 == null) {
            break;
         }
      }

      GlStateManager.popMatrix();
   }

   private int applyAlpha(int integer, float float2) {
      Color var3 = new Color(integer);
      float var4 = 0.003921569F * var3.getRed();
      float var5 = 0.003921569F * var3.getGreen();
      float var6 = 0.003921569F * var3.getBlue();
      return new Color(var4, var5, var6, float2).getRGB();
   }
}
