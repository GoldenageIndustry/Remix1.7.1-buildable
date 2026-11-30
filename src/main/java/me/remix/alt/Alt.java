package me.remix.alt;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.util.ResourceLocation;

public final class Alt {
   private String email;
   private AccountType accountType;
   public static final ResourceLocation DEFAULT_HEAD_TEXTURE = new ResourceLocation("heads/a");
   public ResourceLocation headTexture;
   public boolean favorite;
   private String username;
   private String password;

   public String getUsername() {
      return this.password;
   }

   public AccountType getAccountType() {
      return this.accountType;
   }

   public Alt(String string1, String string2, String string3, AccountType lPt7) {
      AltManager.getAltColors();
      this.email = string1;
      boolean var6 = !string1.isEmpty() && !string1.contains("@");
      if (var6) {
         this.setUsername(string1);
      } else if (!string2.isEmpty() && !string1.contains("@")) {
         this.setUsername(string2);
      }

      this.username = string2;
      this.password = string3;
      this.accountType = lPt7;
   }

   public String getPassword() {
      return this.username;
   }

   public String getEmail() {
      return this.email;
   }

   public void setUsername(String string) {
      this.username = string;
      if (this.headTexture == null) {
         this.headTexture = new ResourceLocation("heads/" + string);
         ThreadDownloadImageData var2 = new ThreadDownloadImageData(null, String.format("https://minotar.net/armor/bust/%s/64.png", string), null, null);
         Minecraft.getMinecraft().getTextureManager().loadTexture(this.headTexture, var2);
      }
   }

   public void setPassword(String string) {
      this.password = string;
   }

   public static Alt createFromCredentials(String string1, String string2) {
      return string2 != null && !string2.isEmpty()
         ? new Alt(string1, string1, string2, AccountType.PREMIUM)
         : new Alt(string1, string1, string2, AccountType.CRACKED);
   }

   public void setEmail(String string) {
      this.email = string;
   }

   public void updateUsername(String string) {
      if (!string.isEmpty() && this.headTexture == null) {
         this.setUsername(string);
      }

      this.username = string;
   }

   public void setAccountType(AccountType lPt7) {
      this.accountType = lPt7;
   }

   static {
      ThreadDownloadImageData var7 = new ThreadDownloadImageData(null, String.format("https://minotar.net/armor/bust/%s/64.png", "a"), null, null);
      Minecraft.getMinecraft().getTextureManager().loadTexture(DEFAULT_HEAD_TEXTURE, var7);
   }
}
