package xyz.vladymyr.velix.crypto;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import xyz.vladymyr.velix.crypto.serialize.ValueSerializer;
import xyz.vladymyr.velix.util.ObjectDeserializer;

public class SignerValueSerializer<T> implements ValueSerializer<T> {
   private final Map<Class<? extends MessageSigner>, ObjectDeserializer<T>> deserializersBySigner = new HashMap<>();
   private final List<MessageSigner> signers = new ArrayList<>();
   private final ObjectDeserializer<T> defaultDeserializer;
   private final MessageSigner defaultSigner;

   @Override
   public ObjectDeserializer<T> getDeserializer(MessageSigner alC) {
      return this.deserializersBySigner.get(alC.getClass());
   }

   @Override
   public ObjectDeserializer<T> getDefaultDeserializer() {
      return this.defaultDeserializer;
   }

   @Override
   public MessageSigner readValue(byte[] arr, ByteReader akE) {
      return akE == null ? this.defaultSigner : this.getSignerByIndex(akE.readByte(arr));
   }

   @Override
   public MessageSigner getDefaultSigner() {
      return this.defaultSigner;
   }

   @Override
   public ObjectDeserializer<T> deserializeBytes(byte[] arr, ByteReader akE) {
      return akE == null ? this.defaultDeserializer : this.getDeserializerByIndex(akE.readByte(arr));
   }

   @Override
   public ObjectDeserializer<T> getDeserializerByIndex(int integer) {
      return this.deserializersBySigner.get(this.signers.get(integer).getClass());
   }

   @Override
   public MessageSigner getSignerByIndex(int integer) {
      return this.signers.get(integer);
   }

   public SignerValueSerializer(MessageSigner alC, ObjectDeserializer<T> akG) {
      this.defaultSigner = alC;
      this.defaultDeserializer = akG;
      this.appendSerialized(alC, akG);
   }

   public SignerValueSerializer(ObjectDeserializer<T> akG) {
      this(MessageSigner.DEFAULT_SIGNER, akG);
   }

   @Override
   public ObjectDeserializer<T> appendSerialized(MessageSigner alC, ObjectDeserializer<T> akG) {
      if (alC != null && akG != null) {
         this.signers.add(alC);
         return this.deserializersBySigner.put((Class<? extends MessageSigner>)alC.getClass(), akG);
      } else {
         return this.defaultDeserializer;
      }
   }
}
