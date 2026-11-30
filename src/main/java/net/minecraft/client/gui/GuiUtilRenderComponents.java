package net.minecraft.client.gui;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.util.ChatComponentText;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.IChatComponent;

public class GuiUtilRenderComponents {
   public static String func_178909_a(String p_178909_0_, boolean p_178909_1_) {
      return !p_178909_1_ && !Minecraft.getMinecraft().gameSettings.chatColours?EnumChatFormatting.getTextWithoutFormattingCodes(p_178909_0_):p_178909_0_;
   }

   public static List<IChatComponent> func_178908_a(IChatComponent p_178908_0_, int p_178908_1_, FontRenderer p_178908_2_, boolean p_178908_3_, boolean p_178908_4_) {
      int i = 0;
      ChatComponentText chatcomponenttext = new ChatComponentText("");
      ArrayList arraylist = Lists.newArrayList();
      ArrayList arraylist1 = Lists.newArrayList(p_178908_0_);

      for(int j = 0; j < arraylist1.size(); ++j) {
         IChatComponent ichatcomponent = (IChatComponent)arraylist1.get(j);
         String s = ichatcomponent.getUnformattedTextForChat();
         boolean flag = false;
         if(s.contains("\n")) {
            int k = s.indexOf(10);
            String s1 = s.substring(k + 1);
            s = s.substring(0, k + 1);
            ChatComponentText chatcomponenttext1 = new ChatComponentText(s1);
            chatcomponenttext1.setChatStyle(ichatcomponent.getChatStyle().createShallowCopy());
            arraylist1.add(j + 1, chatcomponenttext1);
            flag = true;
         }

         String s4 = func_178909_a(ichatcomponent.getChatStyle().getFormattingCode() + s, p_178908_4_);
         String s5 = s4.endsWith("\n")?s4.substring(0, s4.length() - 1):s4;
         int i1 = p_178908_2_.getStringWidth(s5);
         ChatComponentText chatcomponenttext2 = new ChatComponentText(s5);
         chatcomponenttext2.setChatStyle(ichatcomponent.getChatStyle().createShallowCopy());
         if(i + i1 > p_178908_1_) {
            String s2 = p_178908_2_.trimStringToWidth(s4, p_178908_1_ - i, false);
            String s3 = s2.length() < s4.length()?s4.substring(s2.length()):null;
            if(s3 != null && s3.length() > 0) {
               int l = s2.lastIndexOf(" ");
               if(l >= 0 && p_178908_2_.getStringWidth(s4.substring(0, l)) > 0) {
                  s2 = s4.substring(0, l);
                  if(p_178908_3_) {
                     ++l;
                  }

                  s3 = s4.substring(l);
               } else if(i > 0 && !s4.contains(" ")) {
                  s2 = "";
                  s3 = s4;
               }

               ChatComponentText chatcomponenttext3 = new ChatComponentText(s3);
               chatcomponenttext3.setChatStyle(ichatcomponent.getChatStyle().createShallowCopy());
               arraylist1.add(j + 1, chatcomponenttext3);
            }

            i1 = p_178908_2_.getStringWidth(s2);
            chatcomponenttext2 = new ChatComponentText(s2);
            chatcomponenttext2.setChatStyle(ichatcomponent.getChatStyle().createShallowCopy());
            flag = true;
         }

         if(i + i1 <= p_178908_1_) {
            i += i1;
            chatcomponenttext.appendSibling(chatcomponenttext2);
         } else {
            flag = true;
         }

         if(flag) {
            arraylist.add(chatcomponenttext);
            i = 0;
            chatcomponenttext = new ChatComponentText("");
         }
      }

      arraylist.add(chatcomponenttext);
      return arraylist;
   }
}
