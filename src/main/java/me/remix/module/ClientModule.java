package me.remix.module;

import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.setting.Setting;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.Stopwatch;
import net.minecraft.client.Minecraft;
import net.minecraft.network.Packet;

public class ClientModule {
   public static Minecraft minecraft = Minecraft.getMinecraft();
   private String displayName;
   private ClientModuleCategory category;
   public Stopwatch stopwatch = new Stopwatch();
   private boolean visible;
   protected int keyCode;
   public static RemixClientBootstrap remixClient = RemixClientSecurityBootstrap.INSTANCE.getTuple();
   private String name;
   private static int nextId;

   public String getSuffix() {
      return "";
   }

   public boolean isShownInArrayList() {
      return this.visible;
   }

   public ClientModuleCategory getCategory() {
      return this.category;
   }

   public int a() {
      return this.keyCode;
   }

   public void onKeyInput(Packet pS) {
      minecraft.thePlayer.sendQueue.addToSendQueueSilent(pS);
   }

   public String getName() {
      return this.name;
   }

   public String getFormattedDisplayName() {
      return this.displayName + (!this.getSuffix().isEmpty() ? "§7 " + this.getSuffix() : "");
   }

   public ClientModule(String string, CategoryPanelState az) {
      this.name = this.displayName = string;
      this.category = az.getCategory();
      this.visible = az.isVisible();
   }

   public int getAnimationHeight(int integer) {
      return this.keyCode = integer;
   }

   public String getDescription() {
      return this.displayName;
   }

   public void setDisplayName(String string) {
      this.displayName = string;
   }

   public void setVisible(boolean boolean1) {
      this.visible = boolean1;
   }

   public static int getDefaultHeight() {
      return 22;
   }

   public List<Setting> getSettings() {
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      return RemixClientBootstrap.settingManager.getSettingsByModule(this);
   }

   public void onRender(Packet pS) {
      minecraft.thePlayer.sendQueue.addToSendQueue(pS);
   }

   public static int getId() {
      return nextId;
   }

   public static void setNextId(int integer) {
      nextId = integer;
   }

   static {
      setNextId(13);
   }
}
