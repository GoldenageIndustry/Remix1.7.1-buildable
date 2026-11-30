package me.remix.alt;

import com.thealtening.api.TheAltening;
import com.thealtening.authlibapi.EnumAltService;
import com.thealtening.authlibapi.TheAlteningAuthLibAPI;

public final class AlteningServiceManager {
   private String serviceName = "";
   private int serviceIndex;
   private TheAltening alteningApi;
   private final TheAlteningAuthLibAPI authLibApi = new TheAlteningAuthLibAPI();

   private AlteningServiceManager() {
      this.authLibApi.a();
   }

   public String getServiceName() {
      return this.authLibApi.b() == EnumAltService.THEALTENING ? "TheAltening" : "Mojang";
   }

   public void setAlteningApi(TheAltening theAltening) {
      this.alteningApi = theAltening;
   }

   public void cycleService() {
      this.serviceIndex++;
      if (this.serviceIndex >= EnumAltService.values().length) {
         this.serviceIndex = 0;
      }

      this.authLibApi.a(EnumAltService.values()[this.serviceIndex]);
   }

   public TheAltening getAlteningApi() {
      return this.alteningApi;
   }

   public void setServiceName(String string) {
      this.serviceName = string;
   }

   public String getCurrentService() {
      return this.serviceName;
   }
}
