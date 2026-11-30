package me.remix.module.render;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.event.EventHandler;
import me.remix.event.EventPhase;
import me.remix.event.WeightedPhasedEventListener;
import me.remix.event.impl.Render2DEvent;
import me.remix.module.ClientModuleCategory;
import me.remix.module.ToggleableModule;
import me.remix.module.misc.AutoHypixel;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.RenderUtils;
import me.remix.util.RotationUtils;
import me.remix.util.enums.TrajectoryShapeMode;
import me.remix.util.enumval.TrajectoryShapeEnumOrdinals;
import me.remix.util.vecmath.Point2d;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.model.ModelBiped;
import net.minecraft.client.model.ModelRenderer;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.WorldRenderer;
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
import net.minecraft.util.AxisAlignedBB;
import net.minecraft.util.Vec3;
import org.lwjgl.opengl.GL11;
import org.lwjgl.util.glu.Cylinder;
import xyz.vladymyr.velix.util.math.ConvexHullComputer;

public final class Trajectories extends ToggleableModule {
   private final Map<EntityPlayer, float[][]> playerVertexMap;
   private final Setting fillSetting;
   private final Setting showHealthSetting;
   private final Setting filledBoxSetting;
   private static final int BOX_FILL_COLOR = new Color(0, 0, 0, 125).getRGB();
   private final Setting showArmorSetting;
   private final Setting armorSegmentsSetting;
   private final Setting boxOutlineSetting;
   private static final int TARGET_BOX_COLOR = new Color(31232).getRGB();
   private final Setting backgroundSetting;
   public final Setting<TrajectoryShapeMode> shapeModeSetting = new Setting<>("Mode", this, TrajectoryShapeMode.TWO_D);
   public final Setting labelsSetting = new Setting("Labels", this, false);
   final Map<EntityLivingBase, double[][]> entityProjectionMap = new TreeMap<>(Trajectories::compareLivingEntities);
   private static final int ARMOR_BAR_COLOR = new Color(33, 150, 200).getRGB();
   private static final int BLUE_HIGHLIGHT_COLOR = Color.BLUE.brighter().getRGB();
   private final Setting distanceSetting;
   private final Setting healthTicksSetting;
   private final Setting healthBarSetting;
   private final Setting armorBarSetting;
   private final ConvexHullComputer convexHullComputer;
   private static final int BORDER_COLOR = Color.BLACK.getRGB();

   @EventHandler(mc = Render2DEvent.class)
   public void onRender2D(Render2DEvent lpT2) {
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      TrajectoryShapeMode var3 = this.shapeModeSetting.getModeValue();
      String var2 = var10000;
      if (var3 == TrajectoryShapeMode.TWO_D || var3 == TrajectoryShapeMode.CYLINDER) {
         double var4 = lpT2.getScaledResolution().getScaleFactor();
         GlStateManager.pushMatrix();
         GlStateManager.scale(1.0 / var4, 1.0 / var4, 1.0 / var4);
         EntityPlayerSP var6 = minecraft.thePlayer;
         boolean var7 = this.boxOutlineSetting.getBooleanValue();
         boolean var8 = this.filledBoxSetting.getBooleanValue();
         boolean var9 = this.armorBarSetting.getBooleanValue();
         boolean var10 = this.showArmorSetting.getBooleanValue();
         boolean var11 = this.healthTicksSetting.getBooleanValue();
         boolean var12 = this.labelsSetting.getBooleanValue() && !RemixClientBootstrap.moduleManager.nametags.isVisible();
         ConvexHullComputer var13 = this.convexHullComputer;
         Map var14 = this.entityProjectionMap;
         ArrayList<EntityLivingBase> var15 = new ArrayList<>(var14.keySet());
         var15.removeIf(this::isStaleProjection);
         var15.sort((a, b) -> compareEntityDistance(var6, a, b));

         for (Object _obj_95 : var15) {
            EntityLivingBase var17 = (EntityLivingBase)_obj_95;
            double[][] var18 = (double[][])var14.get(var17);
            double var19 = 0.0 / 0.0;
            double var21 = 0.0 / 0.0;
            double var23 = 0.0 / 0.0;
            double var25 = 0.0 / 0.0;
            double var27 = 0.0 / 0.0;
            double var29 = 0.0 / 0.0;
            int var31 = 0;
            int var32 = var18.length;

            while (var31 < var32) {
               double[] var33 = var18[var31];
               double var34 = var33[0];
               double var36 = var33[1];
               double var38 = var33[2];
               var19 = Math.min(Double.isNaN(var19) ? var34 : var19, var34);
               var21 = Math.min(Double.isNaN(var21) ? var36 : var21, var36);
               var23 = Math.min(Double.isNaN(var23) ? var38 : var23, var38);
               var25 = Math.max(Double.isNaN(var25) ? var34 : var25, var34);
               var27 = Math.max(Double.isNaN(var27) ? var36 : var27, var36);
               var29 = Math.max(Double.isNaN(var29) ? var38 : var29, var38);
               var31++;
               if (var2 == null) {
                  break;
               }
            }

            if (!(var23 < 0.0) && !(var23 >= 1.0) && !(var29 < 0.0) && (!(var29 >= 1.0) || var2 == null)) {
               RemixClientBootstrap var68 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
               AutoHypixel var47 = RemixClientBootstrap.moduleManager.autoHypixel;
               var32 = WorldRenderer.withAlpha(-662245, 0.75F);
               boolean var49 = var47.isVisible() && var47.bountyHunterSetting.getBooleanValue();
               int var50 = -1;
               if (var49) {
                  var50 = var47.extractGoldAmount(var17);
                  var49 = var50 != -1;
               }

               if (var7 || var8) {
                  int var35 = var49 && !var8
                     ? var32
                     : (RemixClientBootstrap.moduleManager.killAura.isValidTarget(var17, 1000.0, 180.0, false) ? -1618884 : TARGET_BOX_COLOR);
                  int var52 = var8 ? (var49 && var7 ? var32 : BOX_FILL_COLOR) : 0;
                  switch (TrajectoryShapeEnumOrdinals.ESP_SHAPE_ORDINALS[var3.ordinal()]) {
                     case 1:
                        RenderUtils.drawRoundedRectWithSegments(var19 - 1.0, var21, var25 + 1.0, var27, 3.0, var52, BORDER_COLOR);
                        RenderUtils.drawRoundedRectFilled(var19, var21 + 1.0, var25, var27 - 1.0, 1.0, var35);
                        if (var2 != null) {
                           break;
                        }
                     case 2:
                        ArrayList var37 = new ArrayList();
                        int var56 = 0;
                        int var39 = var18.length;

                        while (var56 < var39) {
                           double[] var40 = var18[var56];
                           var37.add(new Point2d(var40[0], var40[1]));
                           var56++;
                           if (var2 == null) {
                              break;
                           }
                        }

                        List var57 = var13.computeConvexHull(var37);
                        var39 = var57.size();
                        double[] var64 = new double[var39];
                        double[] var41 = new double[var39];
                        int var42 = 0;

                        while (var42 < var39) {
                           Point2d var43 = (Point2d)var57.get(var42);
                           var64[var42] = var43.getY();
                           var41[var42] = var43.getX();
                           var42++;
                           if (var2 == null) {
                              break;
                           }
                        }

                        RenderUtils.drawConnectedLines(var64, var41, var52, var35, 2.0F);
                  }
               }

               float var51 = var17.getAbsorptionAmount();
               if (var9) {
                  double var53 = var17.getMaxHealth() + var51;
                  double var58 = Math.min(var17.getHealth() + var51, var53);
                  double var65 = (var27 - var21 - 2.0) / var53 * var58;
                  int var66 = (int)Math.min(255.0 / var53 * var58, 255.0);
                  int var67 = new Color(255 - var66, var66, 0).getRGB();
                  Gui.drawRect(var19 - 6.0, var21, var19 - 3.0, var27, 2097152000);
                  Gui.drawRect(var19 - 4.0, var27 - var65 - 1.0, var19 - 5.0, var27 - 1.0, var67);
                  if (var11) {
                     double var44 = var27 - var21;
                     int var46 = 1;

                     while (var46 < 9) {
                        Gui.drawRect(var19 - 6.0, var21 + var46 * (var44 / 9.0) - 0.5, var19 - 3.0, var21 + var46 * (var44 / 9.0) + 0.5, BORDER_COLOR);
                        var46++;
                        if (var2 == null) {
                           break;
                        }
                     }
                  }
               }

               if (var10) {
                  double var54 = var17.getTotalArmorValue();
                  double var59 = (var27 - var21 - 2.0) / 20.0 * var54;
                  if (var54 != 0.0) {
                     Gui.drawRect(var25 + 4.0, var21, var25 + 7.0, var27, 2097152000);
                     Gui.drawRect(var25 + 5.0, var27 - var59, var25 + 6.0, var27, ARMOR_BAR_COLOR);
                  }
               }

               if (var12) {
                  double var55 = (var19 + var25) / 2.0;
                  FontRenderer var60 = minecraft.fontRendererObj;
                  String var62 = String.format("%s §7[§f%s §c❤§7]", var17.getName(), Math.round(var17.getHealth() + var51));
                  var60.drawString(var62, (int)var55 - var60.getStringWidth(var62) / 2, (int)var21 - 13, RenderUtils.getTeamColor(var17), true);
                  if (var49) {
                     var62 = var50 + "g";
                     var60.drawString(var62, (int)var55 - var60.getStringWidth(var62) / 2, (int)var21 - 26, -662245, true);
                  }
               }

               if (var2 == null) {
                  break;
               }
            }
         }

         GlStateManager.popMatrix();
      }
   }

   public void updateEntityProjections() {
      Map var2 = this.entityProjectionMap;
      String var10000 = TrajectoryShapeMode.getDecryptionKey();
      var2.clear();
      double var3 = 0.15;
      String var1 = var10000;
      List var5 = minecraft.theWorld.loadedEntityList;
      int var6 = 0;
      int var7 = var5.size();

      while (var6 < var7) {
         Entity var8 = (Entity)var5.get(var6);
         if (var8 instanceof EntityLivingBase) {
            Vec3 var9 = RenderUtils.getInterpolatedEntityPosition(var8);
            double var10 = var9.xCoord;
            double var12 = var9.yCoord;
            double var14 = var9.zCoord;
            float var16 = var8.width;
            float var17 = var8.height;
            AxisAlignedBB var18 = AxisAlignedBB.fromBounds(
               var10 - var16 + 0.15, var12, var14 - var16 + 0.15, var10 + var16 - 0.15, var12 + var17 + (var8.isSneaking() ? 0.02 : 0.2), var14 + var16 - 0.15
            );
            double var19 = var18.minX;
            double var21 = var18.minY;
            double var23 = var18.minZ;
            double var25 = var18.maxX;
            double var27 = var18.maxY;
            double var29 = var18.maxZ;
            double[][] var31 = new double[][]{
               RenderUtils.getCircleVertices((float)var19, (float)var21, (float)var23),
               RenderUtils.getCircleVertices((float)var19, (float)var27, (float)var23),
               RenderUtils.getCircleVertices((float)var25, (float)var27, (float)var23),
               RenderUtils.getCircleVertices((float)var25, (float)var21, (float)var23),
               RenderUtils.getCircleVertices((float)var25, (float)var27, (float)var29),
               RenderUtils.getCircleVertices((float)var19, (float)var27, (float)var29),
               RenderUtils.getCircleVertices((float)var19, (float)var21, (float)var29),
               RenderUtils.getCircleVertices((float)var25, (float)var21, (float)var29)
            };
            var2.put((EntityLivingBase)var8, var31);
         }

         var6++;
         if (var1 == null) {
            break;
         }
      }
   }

   @EventHandler(mc = WeightedPhasedEventListener.class)
   public void onTick(WeightedPhasedEventListener hE) {
      String var2 = TrajectoryShapeMode.getDecryptionKey();
      if (hE.getEventPhase() == EventPhase.ENUM_VALUES) {
         WorldClient var3 = minecraft.theWorld;
         if (this.distanceSetting.getBooleanValue()) {
            GlStateManager.pushMatrix();
            GlStateManager.enableBlend();
            GL11.glEnable(2848);
            GlStateManager.disableDepth();
            GlStateManager.disableTexture2D();
            GlStateManager.blendFunc(770, 771);
            GL11.glHint(3154, 4354);
            GL11.glEnable(2903);
            GL11.glEnable(2848);
            GL11.glHint(3154, 4354);
            GlStateManager.depthMask(false);
            boolean var4 = this.showHealthSetting.getBooleanValue();
            List var5 = var3.playerEntities;
            Map<EntityPlayer, float[][]> var6 = this.playerVertexMap;
            Set<EntityPlayer> var7 = var6.keySet();
            var7.removeIf(player -> isProjectionVisible(var5, player));

            for (Object _obj_309 : var7) {
               EntityPlayer var9 = (EntityPlayer)_obj_309;
               if (!var9.isDead && var9 != minecraft.thePlayer) {
                  float[][] var10 = var6.get(var9);
                  this.onRenderEntities(var9, var4, var10);
               }

               if (var2 == null) {
                  break;
               }
            }

            GlStateManager.disableBlend();
            GlStateManager.enableTexture2D();
            GL11.glDisable(2848);
            GlStateManager.enableDepth();
            GlStateManager.popMatrix();
            GlStateManager.depthMask(true);
         }

         if (this.shapeModeSetting.getModeValue() == TrajectoryShapeMode.POLYGON) {
            RenderUtils.disableTexture2D();
            RenderUtils.enableLineSmoothing();
            EntityPlayerSP var14 = minecraft.thePlayer;
            boolean var15 = RemixClientBootstrap.moduleManager.killAura.isVisible();
            List var16 = var3.loadedEntityList;
            int var17 = 0;
            int var18 = var16.size();

            while (var17 < var18) {
               Entity var19 = (Entity)var16.get(var17);
               if (this.shouldIgnoreEntity(var19)) {
                  Vec3 var11;
                  EntityLivingBase var20;
                  label80: {
                     var20 = (EntityLivingBase)var19;
                     var11 = RenderUtils.getInterpolatedEntityPosition(var19);
                     if (RemixClientBootstrap.nameAliasRegistry.hasAlias(var19.getName())) {
                        GlStateManager.color(0.36078432F, 0.7490196F, 1.0F, 1.0F);
                        if (var2 != null) {
                           break label80;
                        }
                     }

                     label83: {
                        float var12 = var14.getDistanceToEntity(var19);
                        if (var12 >= 42.0F || var15) {
                           GlStateManager.color(0.0F, 1.0F, 0.0F);
                           if (var2 != null) {
                              break label83;
                           }
                        }

                        GlStateManager.color(1.0F, var12 / 42.0F, 0.0F, 1.0F);
                     }

                     if (var20.hurtTime > 0) {
                        GlStateManager.color(1.0F, 0.33333334F, 0.0F, 0.4F);
                     }
                  }

                  GlStateManager.pushMatrix();
                  GlStateManager.translate(var11.xCoord, var11.yCoord, var11.zCoord);
                  Cylinder var21 = new Cylinder();
                  var21.setDrawStyle(100013);
                  GlStateManager.setFogStart(1.0F);
                  GL11.glRotatef(90.0F, -90.0F, 0.0F, 1.0F);
                  float var13 = var20.width;
                  var21.draw(var13, var13, var19.height + 0.2F, 20, 0);
                  GlStateManager.popMatrix();
               }

               var17++;
               if (var2 == null) {
                  break;
               }
            }

            RenderUtils.disableLineSmoothing();
            RenderUtils.enableLightmap();
         }
      }
   }

   private static int compareLivingEntities(EntityLivingBase iC1, EntityLivingBase iC2) {
      EntityPlayerSP var2 = minecraft.thePlayer;
      if (var2 == null) {
         return 0;
      }

      float var3 = var2.rotationYaw;
      float var4 = RotationUtils.getAngleDifference(var3, RotationUtils.getYawToEntity(iC1));
      float var5 = RotationUtils.getAngleDifference(var3, RotationUtils.getYawToEntity(iC2));
      return -Float.compare(var4, var5);
   }

   public Trajectories() {
      super("ESP", new CategoryPanelState(ClientModuleCategory.RENDER).setVisible(false));
      this.boxOutlineSetting = new Setting("Border", this, true);
      this.armorBarSetting = new Setting("Health", this, true);
      this.healthTicksSetting = new Setting("HealthBars", this, false);
      this.showArmorSetting = new Setting("ArmorBar", this, false);
      this.distanceSetting = new Setting("Skeletal", this, true);
      this.filledBoxSetting = new Setting("Filled", this, false);
      this.armorSegmentsSetting = new Setting("Players", this, true);
      this.healthBarSetting = new Setting("Mobs", this, false);
      this.fillSetting = new Setting("Animals", this, false);
      this.backgroundSetting = new Setting("Neutral", this, false);
      this.showHealthSetting = new Setting("Invisibles", this, false);
      this.playerVertexMap = new HashMap<>();
      this.convexHullComputer = new ConvexHullComputer();
   }

   public boolean shouldIgnoreEntity(Entity gL) {
      return gL != minecraft.thePlayer
         && (!gL.isInvisible() || this.showHealthSetting.getBooleanValue())
         && (
            gL instanceof EntityPlayer && this.armorSegmentsSetting.getBooleanValue()
               || gL instanceof EntityAnimal && this.fillSetting.getBooleanValue()
               || (gL instanceof EntityMob || gL instanceof EntityGolem || gL instanceof EntitySlime) && this.healthBarSetting.getBooleanValue()
               || (gL instanceof EntityBat || gL instanceof EntitySquid || gL instanceof EntityVillager) && this.backgroundSetting.getBooleanValue()
         );
   }

   private static int compareEntityDistance(EntityPlayerSP aK, EntityLivingBase iC2, EntityLivingBase iC3) {
      return -Double.compare(aK.getDistanceToEntity(iC2), aK.getDistanceToEntity(iC3));
   }

   private static boolean isProjectionVisible(List list, EntityPlayer iu) {
      return !list.contains(iu);
   }

   private void onRenderEntities(EntityPlayer iu, boolean boolean2, float[][] arr) {
      float var4 = 57.295776F;
      EntityPlayerSP var5 = minecraft.thePlayer;
      if (arr != null && !iu.isPlayerSleeping() && (boolean2 || !var5.isInvisible())) {
         Vec3 var6 = RenderUtils.getInterpolatedEntityPosition(iu);
         double var7 = var6.xCoord;
         double var9 = var6.yCoord;
         double var11 = var6.zCoord;
         float var13 = iu.prevRenderYawOffset + (iu.renderYawOffset - iu.prevRenderYawOffset) * minecraft.timer.renderPartialTicks;
         float var14 = iu.isSneaking() ? 0.5F : 0.75F;
         GlStateManager.pushMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GL11.glLineWidth(1.0F);
         GlStateManager.translate(var7, var9, var11);
         GL11.glRotatef(-var13, 0.0F, 1.0F, 0.0F);
         GlStateManager.translate(0.0, 0.0, iu.isSneaking() ? -0.235 : 0.0);
         GlStateManager.pushMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.translate(-0.125, var14, 0.0);
         if (arr[3][0] != 0.0F) {
            GL11.glRotatef(arr[3][0] * 57.295776F, 1.0F, 0.0F, 0.0F);
         }

         if (arr[3][1] != 0.0F) {
            GL11.glRotatef(arr[3][1] * 57.295776F, 0.0F, 1.0F, 0.0F);
         }

         if (arr[3][2] != 0.0F) {
            GL11.glRotatef(arr[3][2] * 57.295776F, 0.0F, 0.0F, 1.0F);
         }

         GlStateManager.begin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, iu.isSneaking() ? -0.4 : -0.6, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.translate(0.125, var14, 0.0);
         if (arr[4][0] != 0.0F) {
            GL11.glRotatef(arr[4][0] * 57.295776F, 1.0F, 0.0F, 0.0F);
         }

         if (arr[4][1] != 0.0F) {
            GL11.glRotatef(arr[4][1] * 57.295776F, 0.0F, 1.0F, 0.0F);
         }

         if (arr[4][2] != 0.0F) {
            GL11.glRotatef(arr[4][2] * 57.295776F, 0.0F, 0.0F, 1.0F);
         }

         GlStateManager.begin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, iu.isSneaking() ? -0.45 : -0.65, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GlStateManager.translate(0.0, 0.0, iu.isSneaking() ? 0.25 : 0.0);
         GlStateManager.pushMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.translate(0.0, iu.isSneaking() ? -0.042 : 0.0, iu.isSneaking() ? -0.06 : 0.0);
         GlStateManager.pushMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.translate(-0.375, var14 + 0.55, 0.0);
         if (arr[1][0] != 0.0F) {
            GL11.glRotatef(arr[1][0] * 57.295776F, 1.0F, 0.0F, 0.0F);
         }

         if (arr[1][1] != 0.0F) {
            GL11.glRotatef(arr[1][1] * 57.295776F, 0.0F, 1.0F, 0.0F);
         }

         if (arr[1][2] != 0.0F) {
            GL11.glRotatef(-arr[1][2] * 57.295776F, 0.0F, 0.0F, 1.0F);
         }

         GlStateManager.begin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, -0.5, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.375, var14 + 0.55, 0.0);
         if (arr[2][0] != 0.0F) {
            GL11.glRotatef(arr[2][0] * 57.295776F, 1.0F, 0.0F, 0.0F);
         }

         if (arr[2][1] != 0.0F) {
            GL11.glRotatef(arr[2][1] * 57.295776F, 0.0F, 1.0F, 0.0F);
         }

         if (arr[2][2] != 0.0F) {
            GL11.glRotatef(-arr[2][2] * 57.295776F, 0.0F, 0.0F, 1.0F);
         }

         GlStateManager.begin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, -0.5, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GL11.glRotatef(var13 - iu.rotationYawHead, 0.0F, 1.0F, 0.0F);
         GlStateManager.pushMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.translate(0.0, var14 + 0.55, 0.0);
         if (arr[0][0] != 0.0F) {
            GL11.glRotatef(arr[0][0] * 57.295776F, 1.0F, 0.0F, 0.0F);
         }

         GlStateManager.begin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, 0.3, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GlStateManager.popMatrix();
         GL11.glRotatef(iu.isSneaking() ? 25.0F : 0.0F, 1.0F, 0.0F, 0.0F);
         GlStateManager.translate(0.0, iu.isSneaking() ? -0.16175 : 0.0, iu.isSneaking() ? -0.48025 : 0.0);
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0, var14, 0.0);
         GlStateManager.begin(3);
         GL11.glVertex3d(-0.125, 0.0, 0.0);
         GL11.glVertex3d(0.125, 0.0, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
         GlStateManager.translate(0.0, var14, 0.0);
         GlStateManager.begin(3);
         GL11.glVertex3d(0.0, 0.0, 0.0);
         GL11.glVertex3d(0.0, 0.55, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GlStateManager.pushMatrix();
         GlStateManager.translate(0.0, var14 + 0.55, 0.0);
         GlStateManager.begin(3);
         GL11.glVertex3d(-0.375, 0.0, 0.0);
         GL11.glVertex3d(0.375, 0.0, 0.0);
         GlStateManager.end();
         GlStateManager.popMatrix();
         GlStateManager.popMatrix();
         GlStateManager.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   public void onWorldUnload(EntityPlayer iu, ModelBiped ql) {
      ModelRenderer var3 = ql.bipedHead;
      ModelRenderer var4 = ql.bipedRightArm;
      ModelRenderer var5 = ql.bipedLeftArm;
      ModelRenderer var6 = ql.bipedRightLeg;
      ModelRenderer var7 = ql.bipedLeftLeg;
      this.playerVertexMap
         .put(
            iu,
            new float[][]{
               {var3.rotateAngleX, var3.rotateAngleY, var3.rotateAngleZ},
               {var4.rotateAngleX, var4.rotateAngleY, var4.rotateAngleZ},
               {var5.rotateAngleX, var5.rotateAngleY, var5.rotateAngleZ},
               {var6.rotateAngleX, var6.rotateAngleY, var6.rotateAngleZ},
               {var7.rotateAngleX, var7.rotateAngleY, var7.rotateAngleZ}
            }
         );
   }

   private boolean isStaleProjection(EntityLivingBase iC) {
      return !this.shouldIgnoreEntity(iC);
   }
}
