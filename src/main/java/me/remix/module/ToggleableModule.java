package me.remix.module;

import java.util.Collections;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.client.input.KeybindHandler;
import me.remix.input.ModuleToggleKeybindTask;
import me.remix.ui.clickgui.CategoryPanelState;
import me.remix.util.InputButtonType;
import me.remix.util.RenderUtils;
import net.minecraft.entity.player.EntityPlayer;
import xyz.vladymyr.velix.util.function.LifecycleControl;

public class ToggleableModule extends ClientModule implements LifecycleControl {
   private static int bindKeyCode;
   private int scrollOffset;
   private boolean enabled;

   public static int getModuleId() {
      return bindKeyCode;
   }

   public int getKeyCode() {
      return this.scrollOffset;
   }

   private int getCategoryId() {
      return this.scrollOffset;
   }

   @Override
   public void onToggle() {
      RemixClientSecurityBootstrap.subscriberRegistry.accept(this);
      this.stopwatch.reset();
   }

   public ToggleableModule(String string, CategoryPanelState az) {
      super(string, az);
      this.scrollOffset = az.getScrollOffset();
      KeybindHandler.KEY_BINDINGS.put(this::getCategoryId, Collections.singletonList(new ModuleToggleKeybindTask(this, InputButtonType.ENUM_2)));
   }

   @Override
   public void onRegister() {
   }

   public void setKeyCode(int integer) {
      this.scrollOffset = integer;
   }

   @Override
   public boolean isVisible() {
      return this.enabled;
   }

   public void setEnabled(boolean boolean1) {
      this.enabled = boolean1;
      if (boolean1) {
         this.initializeModule();
      } else {
         this.onToggle();
      }

      this.onRegister();
   }

   @Override
   public boolean isRunning() {
      return !this.enabled;
   }

   @Override
   public void initializeModule() {
      RemixClientSecurityBootstrap.subscriberRegistry.unregisterSubscriber(this);
      this.keyCode = RenderUtils.getCurrentColor().getRGB();
      this.stopwatch.reset();
   }

   public static int getDefaultKeyCode() {
      return 93;
   }

   public static void bindKey(int integer) {
      bindKeyCode = integer;
   }

   @Override
   public void toggle() {
      this.setEnabled(!this.isVisible());
   }
}
