package me.remix.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;

public interface PacketHandler {
   Minecraft MINECRAFT = Minecraft.getMinecraft();

   void render(ScaledResolution var1);
}
