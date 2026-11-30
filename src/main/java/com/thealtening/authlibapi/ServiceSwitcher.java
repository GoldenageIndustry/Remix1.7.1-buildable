package com.thealtening.authlibapi;

import com.thealtening.authlibapi.reflection.ReflectionClass;
import java.net.MalformedURLException;
import java.net.URL;
import net.minecraft.entity.Entity;

class ServiceSwitcher {
   private final ReflectionClass b;
   private final ReflectionClass a;

   void a() {
      try {
         this.a.a("WHITELISTED_DOMAINS").a(new String[]{".minecraft.net", ".mojang.com", ".thealtening.com"});
      } catch (Exception var2) {
         var2.printStackTrace();
      }
   }

   private String b(EnumAltService enumAltService) {
      String var2 = enumAltService == EnumAltService.THEALTENING ? "http" : "https";
      return var2 + "://authserver." + enumAltService.name().toLowerCase() + ".com/";
   }

   private String c(EnumAltService enumAltService) {
      String var2 = enumAltService == EnumAltService.THEALTENING ? "http" : "https";
      return var2 + "://sessionserver." + enumAltService.name().toLowerCase() + ".com/";
   }

   EnumAltService a(EnumAltService enumAltService) {
      try {
         this.b.a("BASE_URL").a(this.b(enumAltService));
         this.b.a("ROUTE_AUTHENTICATE").a(this.a(this.b(enumAltService) + "authenticate"));
         this.b.a("ROUTE_INVALIDATE").a(this.a(this.b(enumAltService) + "invalidate"));
         this.b.a("ROUTE_REFRESH").a(this.a(this.b(enumAltService) + "refresh"));
         this.b.a("ROUTE_VALIDATE").a(this.a(this.b(enumAltService) + "validate"));
         this.b.a("ROUTE_SIGNOUT").a(this.a(this.b(enumAltService) + "signout"));
         this.a.a("BASE_URL").a(this.c(enumAltService) + "session/minecraft/");
         this.a.a("JOIN_URL").a(this.a(this.c(enumAltService) + "session/minecraft/join"));
         this.a.a("CHECK_URL").a(this.a(this.c(enumAltService) + "session/minecraft/hasJoined"));
         return enumAltService;
      } catch (Exception var3) {
         var3.printStackTrace();
         return EnumAltService.MOJANG;
      }
   }

   ServiceSwitcher() {
      EnumAltService.b();
      this.a = new ReflectionClass("com.mojang.authlib.yggdrasil.YggdrasilMinecraftSessionService");
      this.b = new ReflectionClass("com.mojang.authlib.yggdrasil.YggdrasilUserAuthentication");
      if (false) {
         EnumAltService.b(new String[2]);
      }
   }

   private URL a(String string) throws MalformedURLException {
      return new URL(string);
   }
}
