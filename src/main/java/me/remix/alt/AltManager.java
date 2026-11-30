package me.remix.alt;

import com.mojang.authlib.Agent;
import com.mojang.authlib.exceptions.AuthenticationException;
import com.mojang.authlib.yggdrasil.YggdrasilAuthenticationService;
import com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Session;

public final class AltManager {
   private static int[] ALT_COLORS;
   private List<Alt> alts;
   private String statusMessage = "§eWaiting...";

   public static void setAltColors(int[] arr) {
      ALT_COLORS = arr;
   }

   public void setAlts(List<Alt> list) {
      this.alts = list;
   }

   public void addCredentialsAlt(String string1, String string2) {
      this.alts.add(Alt.createFromCredentials(string1, string2));
      RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.configConsumerRegistry.reloadByClass(AltFileHandler.class);
   }

   public void loginAlt(Alt cOm2) {
      Minecraft var3 = Minecraft.getMinecraft();
      getAltColors();
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      RemixClientBootstrap.altManager.setStatusMessage("Logging in...");
      if (cOm2.getUsername().isEmpty()) {
         var3.session = new Session(cOm2.getPassword(), "", "", "legacy");
         RemixClientBootstrap var10 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.configConsumerRegistry.reloadByClass(AltFileHandler.class);
         var10 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         RemixClientBootstrap.altManager.setStatusMessage(String.format("Successfully§f set username to \"%s\"!", cOm2.getPassword()));
         cOm2.setEmail(cOm2.getPassword());
      } else {
         boolean var4 = false;
         RemixClientBootstrap var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
         AlteningServiceManager var5 = RemixClientBootstrap.alteningServiceManager;
         if (cOm2.getEmail().contains("@alt.com") && !var5.getServiceName().equals("TheAltening")) {
            var5.cycleService();
            var4 = true;
         }

         Session var6 = this.createAuthenticatedSession(cOm2.getEmail(), cOm2.getUsername());
         if (var6 == null) {
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.altManager.setStatusMessage(String.format("§4Failed§f logging in to \"%s\"", cOm2.getEmail()));
         } else {
            var3.session = var6;
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.altManager.setStatusMessage(String.format("Successfully§f logged in to \"%s\"!", var6.getUsername()));
            cOm2.setUsername(var6.getUsername());
            var10000 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
            RemixClientBootstrap.configConsumerRegistry.reloadByClass(AltFileHandler.class);
         }

         if (var4) {
            var5.cycleService();
         }

         if (var6 != null) {
            cOm2.setUsername(var6.getUsername());
         }
      }
   }

   public void removeAlt(Alt cOm2) {
      this.alts.remove(cOm2);
   }

   public List<Alt> getAlts() {
      return this.alts;
   }

   private AltManager() {
      this.alts = new ArrayList<>();
   }

   public void setStatusMessage(String string) {
      this.statusMessage = string;
   }

   public void loginWithCredentials(String string1, String string2) {
      this.loginAlt(Alt.createFromCredentials(string1, string2));
   }

   public void addAlt(Alt cOm2) {
      this.alts.add(cOm2);
   }

   public String getStatusMessage() {
      return this.statusMessage;
   }

   private Session createAuthenticatedSession(String string1, String string2) {
      YggdrasilAuthenticationService var3 = new YggdrasilAuthenticationService(Proxy.NO_PROXY, "");
      YggdrasilUserAuthentication var4 = (YggdrasilUserAuthentication)var3.createUserAuthentication(Agent.MINECRAFT);
      var4.setUsername(string1);
      var4.setPassword(string2);

      try {
         var4.logIn();
         return new Session(var4.getSelectedProfile().getName(), var4.getSelectedProfile().getId().toString(), var4.getAuthenticatedToken(), "legacy");
      } catch (AuthenticationException var6) {
         return null;
      }
   }

   public static int[] getAltColors() {
      return ALT_COLORS;
   }

   static {
      setAltColors(null);
   }
}
