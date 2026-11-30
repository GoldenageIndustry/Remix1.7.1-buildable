package xyz.vladymyr.velix.util.net;

import java.util.Map;
import xyz.vladymyr.velix.auth.ValidationState;

public abstract class AbstractPacketHandlerRegistry {
   private final Map<PacketId, ValidationState> handlerMap;

   public AbstractPacketHandlerRegistry(Map<PacketId, ValidationState> map) {
      this.handlerMap = map;
   }

   public Map<PacketId, ValidationState> getHandlerMap() {
      return this.handlerMap;
   }
}
