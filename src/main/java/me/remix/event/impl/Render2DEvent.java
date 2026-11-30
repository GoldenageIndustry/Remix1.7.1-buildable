package me.remix.event.impl;

import me.remix.event.EventPhase;
import net.minecraft.client.gui.ScaledResolution;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public class Render2DEvent implements UnusedMarkerInterface {
   private ScaledResolution scaledResolution;
   protected EventPhase eventPhase;

   public void setScaledResolution(ScaledResolution qM) {
      this.scaledResolution = qM;
   }

   public EventPhase getEventPhase() {
      return this.eventPhase;
   }

   public int getScaledHeight() {
      return this.scaledResolution.getScaledHeight();
   }

   public void setEventPhase(EventPhase alX) {
      this.eventPhase = alX;
   }

   public Render2DEvent(ScaledResolution qM, boolean boolean2) {
      this.eventPhase = EventPhase.POST;
      this.scaledResolution = qM;
   }

   public ScaledResolution getScaledResolution() {
      return this.scaledResolution;
   }

   public int getScaledWidth() {
      return this.scaledResolution.getScaledWidth();
   }

   public Render2DEvent(ScaledResolution qM) {
      this.eventPhase = EventPhase.ENUM_VALUES;
      this.scaledResolution = qM;
   }
}
