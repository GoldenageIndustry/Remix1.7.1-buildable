package com.thealtening.api.data;

import com.google.gson.annotations.SerializedName;

public class AccountData {
   @SerializedName("password")
   private String b;
   @SerializedName("info")
   private AccountInfo e;
   private static int f;
   @SerializedName("username")
   private String c;
   @SerializedName("token")
   private String a;
   @SerializedName("limit")
   private boolean d;

   public static int g() {
      int var0 = f();
      return var0 == 0 ? 21 : 0;
   }

   public String b() {
      return this.b;
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof AccountData)) {
         return false;
      }

      AccountData var2 = (AccountData)object;
      return var2.c().equals(this.c) && var2.a().equals(this.a);
   }

   public String c() {
      return this.c;
   }

   public AccountInfo e() {
      return this.e;
   }

   public static int f() {
      return f;
   }

   public static void b(int integer) {
      f = integer;
   }

   @Override
   public String toString() {
      return String.format("AccountData[%s:%s:%s:%s]", this.a, this.c, this.b, this.d);
   }

   public boolean d() {
      return this.d;
   }

   public String a() {
      return this.a;
   }

   static {
      b(78);
   }
}
