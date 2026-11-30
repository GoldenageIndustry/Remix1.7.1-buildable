package me.remix.alt;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.config.AbstractLineFileHandler;
import me.remix.util.io.LineFileBuilder;
import net.optifine.http.HttpPipelineHeaderList;

public final class AltFileHandler extends AbstractLineFileHandler {
   private static int[] LINE_SEPARATORS;
   private final AltManager altManager;

   @Override
   public void writeAll(List<LineFileBuilder> list) throws IOException {
      getLineSeparators();
      HttpPipelineHeaderList var3 = (HttpPipelineHeaderList)list;
      List var4 = this.altManager.getAlts();
      if (!var4.isEmpty()) {
         for (Object _obj_22 : var4) {
            Alt var6 = (Alt)_obj_22;
            LineFileBuilder var7 = var3.createEntry();
            if (var6.getAccountType() == AccountType.PREMIUM) {
               var7.appendKeyValue(var6.getEmail());
               if (!var6.getPassword().isEmpty()) {
                  var7.appendKeyValue(var6.getUsername());
                  var7.appendText(var6.getPassword());
               } else {
                  var7.appendText(var6.getUsername());
               }
            } else {
               var7.appendText(var6.getPassword());
            }

            var7.finishLine();
         }
      }
   }

   public static int[] getLineSeparators() {
      return LINE_SEPARATORS;
   }

   public static void setLineSeparators(int[] arr) {
      LINE_SEPARATORS = arr;
   }

   public AltFileHandler(File file) {
      super(file, StandardCharsets.UTF_8);
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.altManager = RemixClientBootstrap.altManager;
   }

   public void readLine(LineFileBuilder lpt4) throws IOException {
      getLineSeparators();
      String[] var3 = lpt4.toString().split(":");
      AccountType var7 = AccountType.CRACKED;
      String var6 = "";
      String var5 = "";
      String var4 = "";
      switch (var3.length) {
         case 1:
            String var8 = var3[0];
            if (var8.contains("@")) {
               return;
            }

            var4 = var3[0];
            var5 = var4;
            break;
         case 2:
            var5 = var3[0];
            var6 = var3[1];
            var7 = AccountType.PREMIUM;
            break;
         case 3:
            var5 = var3[0];
            var6 = var3[1];
            var4 = var3[2];
            var7 = AccountType.PREMIUM;
      }

      this.altManager.addAlt(new Alt(var5, var4, var6, var7));
   }

   public void accept(LineFileBuilder object) throws IOException {
      this.readLine(object);
   }
}
