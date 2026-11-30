package me.remix.config;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.List;
import java.util.Map.Entry;
import java.util.function.IntSupplier;
import me.remix.alt.AltFileHandler;
import me.remix.client.RemixClientBootstrap;
import me.remix.client.RemixClientSecurityBootstrap;
import me.remix.client.input.KeybindHandler;
import me.remix.client.input.SayKeybindTask;
import me.remix.command.CommandManager;
import me.remix.util.InputButtonType;
import me.remix.util.io.LineFileBuilder;
import net.optifine.http.HttpPipelineHeaderList;
import org.lwjgl.input.Keyboard;
import xyz.vladymyr.velix.security.input.InputBinding;

public final class KeybindFileHandler extends AbstractLineFileHandler {
   private final CommandManager commandManager;

   private static int parseKeyIndex(int integer) {
      return integer;
   }

   public KeybindFileHandler(File file) {
      super(file, StandardCharsets.UTF_8);
      RemixClientBootstrap var10001 = RemixClientSecurityBootstrap.INSTANCE.getTuple();
      this.commandManager = RemixClientBootstrap.commandManager;
   }

   @Override
   public void writeAll(List<LineFileBuilder> list) throws IOException {
      AltFileHandler.getLineSeparators();
      HttpPipelineHeaderList var3 = (HttpPipelineHeaderList)list;

      for (Entry var5 : KeybindHandler.KEY_BINDINGS.entrySet()) {
         int var6 = ((IntSupplier)var5.getKey()).getAsInt();
         if (var6 != 0) {
            List var7 = (List)var5.getValue();
            if (!var7.isEmpty()) {
               for (Object _obj_44 : var7) {
                  InputBinding var9 = (InputBinding)_obj_44;
                  if (var9 instanceof SayKeybindTask) {
                     String var10 = (String)var9.getKeybindAction().getTargetValue();
                     LineFileBuilder var11 = var3.createEntry();
                     var11.appendKeyValue(Keyboard.getKeyName(var6));
                     var11.appendText(var10);
                     var11.finishLine();
                  }
               }
            }
         }
      }
   }

   public void readLine(LineFileBuilder lpt4) throws IOException {
      String var2 = lpt4.toString();
      if (!var2.isEmpty() && var2.contains(":")) {
         int var3 = var2.indexOf(58);
         if (var3 != -1) {
            String var4 = var2.substring(var3 + 1);
            String var5 = var2.substring(0, var3);
            int var6 = Keyboard.getKeyIndex(var5);
            if (var6 != 0) {
               KeybindHandler.KEY_BINDINGS.put(() -> parseKeyIndex(var6), Collections.singletonList(new SayKeybindTask(var4, InputButtonType.ENUM_2)));
            }
         }
      }
   }

   public void accept(LineFileBuilder object) throws IOException {
      this.readLine(object);
   }
}
