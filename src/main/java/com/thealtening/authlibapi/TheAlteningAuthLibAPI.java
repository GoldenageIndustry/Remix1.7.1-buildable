package com.thealtening.authlibapi;

public class TheAlteningAuthLibAPI {
   private final ServiceSwitcher b;
   private final SSLController a = new SSLController();
   private EnumAltService c;

   public TheAlteningAuthLibAPI() {
      this.b = new ServiceSwitcher();
   }

   public EnumAltService b() {
      return this.c;
   }

   public void a() {
      this.c = EnumAltService.MOJANG;
      this.a(this.c);
      this.b.a();
   }

   public void a(EnumAltService enumAltService) {
      String[] var2 = EnumAltService.b();
      if (enumAltService != null && this.c != enumAltService) {
         switch (TheAlteningAuthLibAPI$1.a[enumAltService.ordinal()]) {
            case 1:
               this.a.a();
               if (var2 == null) {
                  break;
               }
            case 2:
               this.a.b();
         }

         this.c = this.b.a(enumAltService);
      }
   }
}
