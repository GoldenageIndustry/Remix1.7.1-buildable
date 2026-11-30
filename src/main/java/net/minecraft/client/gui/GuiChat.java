package net.minecraft.client.gui;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.command.IMinecraftCommand;
import me.remix.util.MathUtils;

import com.google.common.collect.Lists;
import java.io.IOException;
import java.util.List;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.network.play.client.C14PacketTabComplete;
import net.minecraft.util.BlockPos;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.IChatComponent;
import net.minecraft.util.MathHelper;
import net.minecraft.util.MovingObjectPosition;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class GuiChat extends GuiScreen {
   private static final Logger logger = LogManager.getLogger();
   private String historyBuffer = "";
   private int sentHistoryCursor = -1;
   private boolean playerNamesFound;
   private boolean waitingOnAutocomplete;
   private int autocompleteIndex;
   private List<String> foundPlayerNames = Lists.<String>newArrayList();
   public GuiTextField inputField;
   public IMinecraftCommand apr;
   private String defaultInputFieldText = "";

   public GuiChat() {
   }

   public GuiChat(String defaultText) {
      this.defaultInputFieldText = defaultText;
   }

   public void initGui() {
      Keyboard.enableRepeatEvents(true);
      this.sentHistoryCursor = this.mc.ingameGUI.getChatGUI().getSentMessages().size();
      this.inputField = new GuiTextField(0, this.fontRendererObj, 4, this.height - 12, this.width - 4, 12);
      this.inputField.setMaxStringLength(100);
      this.inputField.setEnableBackgroundDrawing(false);
      this.inputField.setFocused(true);
      this.inputField.setText(this.defaultInputFieldText);
      this.inputField.setCanLoseFocus(false);
   }

   public void onGuiClosed() {
      Keyboard.enableRepeatEvents(false);
      this.mc.ingameGUI.getChatGUI().resetScroll();
   }

   public void updateScreen() {
      this.inputField.updateCursorCounter();
   }

   protected void keyTyped(char typedChar, int keyCode) throws IOException {
      this.waitingOnAutocomplete = false;
      if(keyCode == 15) {
         this.autocompletePlayerNames();
      } else {
         this.playerNamesFound = false;
      }

      if ((keyCode == 200 || keyCode == 15) && this.apr != null) {
         String _pfx = RemixClientSecurityBootstrap.INSTANCE.getTuple().dataDirectoryName;
         String _cmd = _pfx + this.apr.getName().toLowerCase();
         if (!this.inputField.getText().startsWith(_cmd)) {
            this.inputField.setText(_cmd);
         }
      }
      if(keyCode == 1) {
         this.mc.displayGuiScreen((GuiScreen)null);
      } else if(keyCode != 28 && keyCode != 156) {
         if(keyCode == 200) {
            this.getSentHistory(-1);
         } else if(keyCode == 208) {
            this.getSentHistory(1);
         } else if(keyCode == 201) {
            this.mc.ingameGUI.getChatGUI().scroll(this.mc.ingameGUI.getChatGUI().getLineCount() - 1);
         } else if(keyCode == 209) {
            this.mc.ingameGUI.getChatGUI().scroll(-this.mc.ingameGUI.getChatGUI().getLineCount() + 1);
         } else {
            this.inputField.textboxKeyTyped(typedChar, keyCode);
         }
      } else {
         String s = this.inputField.getText().trim();
         if(s.length() > 0) {
            this.sendChatMessage(s);
         }

         this.mc.displayGuiScreen((GuiScreen)null);
      }

   }

   public void handleMouseInput() throws IOException {
      super.handleMouseInput();
      int i = Mouse.getEventDWheel();
      if(i != 0) {
         if(i > 1) {
            i = 1;
         }

         if(i < -1) {
            i = -1;
         }

         if(!isShiftKeyDown()) {
            i *= 7;
         }

         this.mc.ingameGUI.getChatGUI().scroll(i);
      }

   }

   protected void mouseClicked(int mouseX, int mouseY, int mouseButton) throws IOException {
      if(mouseButton == 0) {
         IChatComponent ichatcomponent = this.mc.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
         if(this.handleComponentClick(ichatcomponent)) {
            return;
         }
      }

      this.inputField.mouseClicked(mouseX, mouseY, mouseButton);
      super.mouseClicked(mouseX, mouseY, mouseButton);
   }

   protected void setText(String newChatText, boolean shouldOverwrite) {
      if(shouldOverwrite) {
         this.inputField.setText(newChatText);
      } else {
         this.inputField.writeText(newChatText);
      }

   }

   public void autocompletePlayerNames() {
      if(this.playerNamesFound) {
         this.inputField.deleteFromCursor(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());
         if(this.autocompleteIndex >= this.foundPlayerNames.size()) {
            this.autocompleteIndex = 0;
         }
      } else {
         int i = this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false);
         this.foundPlayerNames.clear();
         this.autocompleteIndex = 0;
         String s = this.inputField.getText().substring(i).toLowerCase();
         String s1 = this.inputField.getText().substring(0, this.inputField.getCursorPosition());
         this.sendAutocompleteRequest(s1, s);
         if(this.foundPlayerNames.isEmpty()) {
            return;
         }

         this.playerNamesFound = true;
         this.inputField.deleteFromCursor(i - this.inputField.getCursorPosition());
      }

      if(this.foundPlayerNames.size() > 1) {
         StringBuilder stringbuilder = new StringBuilder();

         for(String s2 : this.foundPlayerNames) {
            if(stringbuilder.length() > 0) {
               stringbuilder.append(", ");
            }

            stringbuilder.append(s2);
         }

         this.mc.ingameGUI.getChatGUI().printChatMessageWithOptionalDeletion(new ChatComponentText(stringbuilder.toString()), 1);
      }

      this.inputField.writeText((String)this.foundPlayerNames.get(this.autocompleteIndex++));
   }

   private void sendAutocompleteRequest(String p_146405_1_, String p_146405_2_) {
      if(p_146405_1_.length() >= 1) {
         BlockPos blockpos = null;
         if(this.mc.objectMouseOver != null && this.mc.objectMouseOver.typeOfHit == MovingObjectPosition.MovingObjectType.BLOCK) {
            blockpos = this.mc.objectMouseOver.getBlockPos();
         }

         this.mc.thePlayer.sendQueue.addToSendQueue(new C14PacketTabComplete(p_146405_1_, blockpos));
         this.waitingOnAutocomplete = true;
      }
   }

   public void getSentHistory(int msgPos) {
      int i = this.sentHistoryCursor + msgPos;
      int j = this.mc.ingameGUI.getChatGUI().getSentMessages().size();
      i = MathHelper.clamp_int(i, 0, j);
      if(i != this.sentHistoryCursor) {
         if(i == j) {
            this.sentHistoryCursor = j;
            this.inputField.setText(this.historyBuffer);
         } else {
            if(this.sentHistoryCursor == j) {
               this.historyBuffer = this.inputField.getText();
            }

            this.inputField.setText((String)this.mc.ingameGUI.getChatGUI().getSentMessages().get(i));
            this.sentHistoryCursor = i;
         }
      }
   }

   public void drawScreen(int mouseX, int mouseY, float partialTicks) {
      drawRect(2, this.height - 14, this.width - 2, this.height - 2, Integer.MIN_VALUE);
      String _txt = this.inputField.getText();
      String _pfx = RemixClientSecurityBootstrap.INSTANCE.getTuple().dataDirectoryName;
      if (_txt != null && _txt.startsWith(_pfx)) {
         String _trim = _txt.trim();
         String _sub = _trim.substring(_pfx.length());
         if (_txt.equalsIgnoreCase(_pfx)) {
            this.apr = null;
         }
         boolean _hasSpace = _sub.contains(" ");
         if (_hasSpace) {
            _sub = _sub.split(" ")[0];
         }
         double _best = 0.0;
         labelCmd:
         for (IMinecraftCommand _c : RemixClientBootstrap.commandManager.getCommandHandler().getCommands().getList()) {
            double _score = 0.0;
            for (String _arg : _c.getArgs()) {
               if (_hasSpace) {
                  if (_sub.equalsIgnoreCase(_arg)) {
                     this.apr = _c;
                     break labelCmd;
                  }
               } else if (_sub.startsWith(_arg.substring(0, 1))) {
                  double _sim = MathUtils.getStringSimilarity(_trim, _arg);
                  if (_sim > _score) _score = _sim;
               }
            }
            if (!_hasSpace && _score > _best) {
               _best = _score;
               this.apr = _c;
            }
         }
         if (this.apr != null && this.apr.getCommandName() != null) {
            String _disp = this.apr.getCommandName().toLowerCase();
            int _x = this.inputField.xPosition;
            int _y = this.inputField.yPosition;
            int _ty = _y - this.inputField.height;
            drawRect(_x - 2, _y - 4, _x + this.mc.fontRendererObj.getStringWidth(_disp) + 2, _ty - 2, Integer.MIN_VALUE);
            this.mc.fontRendererObj.drawStringWithShadow(_disp, _x, _ty - 1, 4174649);
         }
      } else {
         this.apr = null;
      }
      this.inputField.drawTextBox();
      IChatComponent ichatcomponent = this.mc.ingameGUI.getChatGUI().getChatComponent(Mouse.getX(), Mouse.getY());
      if(ichatcomponent != null && ichatcomponent.getChatStyle().getChatHoverEvent() != null) {
         this.handleComponentHover(ichatcomponent, mouseX, mouseY);
      }

      super.drawScreen(mouseX, mouseY, partialTicks);
   }

   public void onAutocompleteResponse(String[] p_146406_1_) {
      if(this.waitingOnAutocomplete) {
         this.playerNamesFound = false;
         this.foundPlayerNames.clear();

         for(String s : p_146406_1_) {
            if(s.length() > 0) {
               this.foundPlayerNames.add(s);
            }
         }

         String s1 = this.inputField.getText().substring(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false));
         String s2 = StringUtils.getCommonPrefix(p_146406_1_);
         if(s2.length() > 0 && !s1.equalsIgnoreCase(s2)) {
            this.inputField.deleteFromCursor(this.inputField.func_146197_a(-1, this.inputField.getCursorPosition(), false) - this.inputField.getCursorPosition());
            this.inputField.writeText(s2);
         } else if(this.foundPlayerNames.size() > 0) {
            this.playerNamesFound = true;
            this.autocompletePlayerNames();
         }
      }

   }

   public boolean doesGuiPauseGame() {
      return false;
   }
}
