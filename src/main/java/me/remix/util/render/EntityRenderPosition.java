package me.remix.util.render;

import me.remix.network.packet.DirectionalPacketEntry;
import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.util.UnusedMarkerInterface;

public class EntityRenderPosition implements UnusedMarkerInterface {
   public float x;
   public float z;
   public float y;
   public float eyeHeight;
   public boolean firstFlag;
   public float yaw;
   public Entity entity;
   public float pitch;
   public boolean thirdFlag;

   public EntityRenderPosition(Entity gL, boolean boolean2, boolean boolean3) {
      this.firstFlag = boolean2;
      this.thirdFlag = boolean3;
      this.entity = gL;
   }

   public void setY(float float1) {
      this.yaw = float1;
   }

   public float getYaw() {
      return this.pitch;
   }

   public float getX() {
      return this.x;
   }

   public boolean isFirstFlag() {
      return this.firstFlag;
   }

   public void setFirstFlag(boolean boolean1) {
      this.thirdFlag = boolean1;
   }

   public void setYaw(float float1) {
      this.y = float1;
   }

   public void setZ(float float1) {
      this.z = float1;
   }

   public float getY() {
      return this.z;
   }

   public void setX(float float1) {
      this.x = float1;
   }

   public float getZ() {
      return this.y;
   }

   public EntityRenderPosition(Entity gL, float float2, float float3, float float4, float float5, float float6, float float7) {
      DirectionalPacketEntry.isStaticEnabled();
      this.x = float2;
      this.y = float3;
      this.z = float4;
      this.pitch = float5;
      this.eyeHeight = float6;
      this.yaw = float7;
      this.entity = gL;
   }

   public float getEyeHeight() {
      return this.eyeHeight;
   }

   public void setThirdFlag(boolean boolean1) {
      this.firstFlag = boolean1;
   }

   public void setEyeHeight(float float1) {
      this.pitch = float1;
   }

   public float getPitch() {
      return this.yaw;
   }

   public Entity getEntity() {
      return this.entity;
   }

   public boolean isThirdFlag() {
      return this.thirdFlag;
   }

   public void setPitch(float float1) {
      this.eyeHeight = float1;
   }
}
