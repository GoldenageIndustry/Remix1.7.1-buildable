package xyz.vladymyr.velix.http;

import xyz.vladymyr.velix.util.UnusedMarker;
import xyz.vladymyr.velix.util.collection.ManagedCollectionFactory;
import xyz.vladymyr.velix.util.collection.ManagedMap;

public class FormRequestBuilder {
   private int fieldCount;
   private ManagedMap<String, String> formFields;
   private int entityCount;
   private AbstractFormRequestBuilder requestBuilder;

   public FormRequestBuilder entityCount(int integer) {
      this.fieldCount = integer;
      return this;
   }

   public FormRequestBuilder fieldCount(int integer) {
      this.entityCount = integer;
      return this;
   }

   FormRequestBuilder(UnusedMarker aeF) {
      this();
   }

   public FormRequestBuilder addField(String string1, String string2) {
      if (this.formFields == null) {
         this.formFields = ManagedCollectionFactory.createManagedMap();
      }

      this.formFields.put(string1, string2);
      return this;
   }

   public FormRequestSnapshot build() {
      ManagedMap var2 = this.formFields == null ? ManagedCollectionFactory.createManagedMap() : this.formFields;
      return new FormRequestSnapshot(this.requestBuilder, var2, this.fieldCount, this.entityCount, null);
   }

   private FormRequestBuilder() {
   }

   public FormRequestBuilder requestBuilder(AbstractFormRequestBuilder aeJ) {
      this.requestBuilder = aeJ;
      return this;
   }
}
