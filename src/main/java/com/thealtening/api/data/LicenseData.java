package com.thealtening.api.data;

import com.google.gson.annotations.SerializedName;
import net.minecraft.entity.Entity;

public class LicenseData {
   private boolean b;
   @SerializedName("expires")
   private String d;
   @SerializedName("premium_name")
   private String c;
   private String a;

   @Override
   public String toString() {
      int var1 = AccountData.g();
      String var10000 = String.format("LicenseData[%s:%s:%s:%s]", this.a, this.b, this.c, this.d);
      if (false) {
         AccountData.b(++var1);
      }

      return var10000;
   }

   public String d() {
      return this.d;
   }

   public String a() {
      return this.a;
   }

   public boolean b() {
      return this.b;
   }

   public String c() {
      return this.c;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof LicenseData)) {
         return false;
      }

      LicenseData var2 = (LicenseData)object;
      return var2.d().equals(this.d()) && var2.c().equals(this.c()) && var2.b() == this.b() && var2.a().equals(this.a());
   }
}
