package xyz.vladymyr.velix.http;

import net.minecraft.entity.Entity;
import xyz.vladymyr.velix.util.UnusedMarker;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public final class FormRequestSnapshot {
   private int entityCount;
   private AbstractFormRequestBuilder requestBuilder;
   private ManagedMap<String, String> formFields;
   private static Entity[] EMPTY_ENTITY_ARRAY;
   private int fieldCount;

   FormRequestSnapshot(AbstractFormRequestBuilder aeJ, ManagedMap agy, int integer3, int integer4, UnusedMarker aeF) {
      this(aeJ, agy, integer3, integer4);
   }

   public int getEntityCount() {
      return this.entityCount;
   }

   public static final FormRequestBuilder builder() {
      return new FormRequestBuilder(null);
   }

   public ManagedMap<String, String> getFormFields() {
      return this.formFields;
   }

   public static Entity[] getEntities() {
      return EMPTY_ENTITY_ARRAY;
   }

   private FormRequestSnapshot(AbstractFormRequestBuilder aeJ, ManagedMap<String, String> agy, int integer3, int integer4) {
      this.requestBuilder = aeJ;
      this.formFields = agy;
      this.entityCount = integer3;
      this.fieldCount = integer4;
   }

   public int getFieldCount() {
      return this.fieldCount;
   }

   public String getContentType() {
      return this.requestBuilder.getMethodName();
   }

   public AbstractFormRequestBuilder getRequestBuilder() {
      return this.requestBuilder;
   }

   public static void setEntities(Entity[] arr) {
      EMPTY_ENTITY_ARRAY = arr;
   }
}
