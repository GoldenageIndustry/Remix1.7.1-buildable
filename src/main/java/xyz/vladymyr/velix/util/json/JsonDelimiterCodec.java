package xyz.vladymyr.velix.util.json;

import xyz.vladymyr.velix.crypto.ByteReader;
import xyz.vladymyr.velix.crypto.MessageSigner;
import xyz.vladymyr.velix.crypto.serialize.ValueSerializer;
import xyz.vladymyr.velix.util.JsonDelimiterSymbols;
import xyz.vladymyr.velix.util.ObjectDeserializer;
import xyz.vladymyr.velix.util.ObjectSerializer;

public class JsonDelimiterCodec<S extends JsonDelimiterSymbols, T> implements xyz.vladymyr.velix.crypto.json.JsonDelimiterCodec<S, T> {
   private int serializationCount;
   private final ObjectSerializer<T> objectSerializer;
   private final boolean includeTypeInfo;
   private final ValueSerializer<T> valueSerializer;
   private final JsonSerializer<S, T> jsonSerializer;
   private final boolean prettyPrint;
   private static String[] diagnosticLabels;
   private final JsonByteWriter<S> jsonByteWriter;

   public static void setDiagnosticLabels(String[] arr) {
      diagnosticLabels = arr;
   }

   @Override
   public T serializeWithOptions(T object, MessageSigner alC) {
      return this.serializeWithSigner(this.jsonSerializer.serializeDelimiters(object, this.prettyPrint, this.includeTypeInfo), alC);
   }

   @Override
   public T parseWithOptions(T object, ByteReader akE) {
      return this.parseWithByteReader(this.jsonSerializer.serializeDelimiters(object, this.prettyPrint, this.includeTypeInfo), akE);
   }

   @Override
   public T map(T object) {
      JsonDelimiterSymbols var2 = this.jsonSerializer.serializeDelimiters(object, this.prettyPrint, this.includeTypeInfo);
      this.serializationCount++;
      return this.parseSymbols((S)var2);
   }

   @Override
   public T decoded(T plainValue) {
      this.serializationCount++;
      return plainValue;
   }

   @Override
   public JsonSerializer<S, T> getJsonSerializer() {
      return this.jsonSerializer;
   }

   public static String[] getDiagnosticLabels() {
      return diagnosticLabels;
   }

   @Override
   public T parseSymbols(S akS) {
      return this.serializeWithSigner(akS, this.valueSerializer.getDefaultSigner());
   }

   @Override
   public boolean supportsSerialization() {
      return this.prettyPrint;
   }

   @Override
   public T deserializeWithVersion(T object, int integer) {
      return this.parse(this.jsonSerializer.serializeDelimiters(object, this.prettyPrint, this.includeTypeInfo), integer);
   }

   public JsonDelimiterCodec(JsonDelimiterCodecFactory<S, T> alq) {
      this.valueSerializer = alq.getValueSerializer();
      this.objectSerializer = alq.getObjectSerializer();
      this.jsonSerializer = alq.getJsonSerializer();
      this.jsonByteWriter = alq.getJsonByteWriter();
      this.prettyPrint = alq.isPrettyPrint();
      this.includeTypeInfo = alq.includesTypeInfo();
   }

   @Override
   public ObjectSerializer<T> getObjectSerializer() {
      return this.objectSerializer;
   }

   @Override
   public T parse(S akS, int integer) {
      MessageSigner var3 = this.valueSerializer.getSignerByIndex(integer);
      return this.serializeWithSigner(akS, var3);
   }

   @Override
   public T serializeWithSigner(S akS, MessageSigner alC) {
      JsonByteWriter var4 = this.jsonByteWriter;
      boolean var5 = this.supportsSerialization();
      getDiagnosticLabels();
      byte[] var6 = var4.writeDelimiterBytes(akS, var5);
      byte[] var7 = alC.computeDigest(var6);
      ObjectDeserializer var8 = this.valueSerializer.getDeserializer(alC);
      return (T)var8.deserialize(var7, this.objectSerializer);
   }

   public int getSerializationCount() {
      return this.serializationCount;
   }

   @Override
   public boolean isPrettyPrint() {
      return this.includeTypeInfo;
   }

   @Override
   public JsonByteWriter<S> getJsonByteWriter() {
      return this.jsonByteWriter;
   }

   @Override
   public T parseWithByteReader(S akS, ByteReader akE) {
      getDiagnosticLabels();
      JsonByteWriter var4 = this.jsonByteWriter;
      boolean var5 = this.supportsSerialization();
      byte[] var6 = var4.writeDelimiterBytes(akS, var5);
      MessageSigner var7 = this.valueSerializer.readValue(var6, akE);
      byte[] var8 = var7.computeDigest(var6);
      ObjectDeserializer var9 = this.valueSerializer.getDeserializer(var7);
      return (T)var9.deserialize(var8, this.objectSerializer);
   }

   @Override
   public ValueSerializer<T> getValueSerializer() {
      return this.valueSerializer;
   }
}
