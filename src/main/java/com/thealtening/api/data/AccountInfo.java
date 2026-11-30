package com.thealtening.api.data;

import com.google.gson.annotations.SerializedName;

public class AccountInfo {
   @SerializedName("labymod.cape")
   private boolean e;
   @SerializedName("5zig.cape")
   private boolean f;
   @SerializedName("mineplex.rank")
   private String d;
   @SerializedName("hypixel.lvl")
   private int a;
   @SerializedName("hypixel.rank")
   private String b;
   @SerializedName("mineplex.lvl")
   private int c;

   public int c() {
      return this.c;
   }

   public boolean f() {
      return this.f;
   }

   @Override
   public String toString() {
      return String.format("AccountInfo[%s:%s:%s:%s:%s:%s]", this.a, this.b, this.c, this.d, this.e, this.f);
   }

   public boolean e() {
      return this.e;
   }

   public String d() {
      return this.d;
   }

   public String b() {
      return this.b;
   }

   public int a() {
      return this.a;
   }
}
