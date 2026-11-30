package optifine.json;

import java.io.IOException;
import java.io.Writer;
import java.util.Set;
import optifine.json.JSONArray;
import optifine.json.JSONObject;
import optifine.json.JSONValue;

public class JSONWriter {
   private Writer writer = null;
   private int indentStep = 2;
   private int indent = 0;

   public JSONWriter(Writer writerx) {
      this.writer = writerx;
   }

   public JSONWriter(Writer writerx, int i) {
      this.writer = writerx;
      this.indentStep = i;
   }

   public JSONWriter(Writer writerx, int i, int j) {
      this.writer = writerx;
      this.indentStep = i;
      this.indent = j;
   }

   public void writeObject(Object object) throws IOException {
      if(object instanceof JSONObject) {
         JSONObject jsonobject = (JSONObject)object;
         this.writeJsonObject(jsonobject);
      } else if(object instanceof JSONArray) {
         JSONArray jsonarray = (JSONArray)object;
         this.writeJsonArray(jsonarray);
      } else {
         this.writer.write(JSONValue.toJSONString(object));
      }
   }

   private void writeJsonArray(JSONArray jsonarray) throws IOException {
      this.writeLine("[");
      this.indentAdd();
      int i = jsonarray.size();

      for(int j = 0; j < i; ++j) {
         Object object = jsonarray.get(j);
         this.writeIndent();
         this.writeObject(object);
         if(j < jsonarray.size() - 1) {
            this.write(",");
         }

         this.writeLine("");
      }

      this.indentRemove();
      this.writeIndent();
      this.writer.write("]");
   }

   private void writeJsonObject(JSONObject jsonobject) throws IOException {
      this.writeLine("{");
      this.indentAdd();
      Set set = jsonobject.keySet();
      int i = set.size();
      int j = 0;

      for(String s : (Iterable<String>)(Iterable<?>)set) {
         Object object = jsonobject.get(s);
         this.writeIndent();
         this.writer.write(JSONValue.toJSONString(s));
         this.writer.write(": ");
         this.writeObject(object);
         ++j;
         if(j < i) {
            this.writeLine(",");
         } else {
            this.writeLine("");
         }
      }

      this.indentRemove();
      this.writeIndent();
      this.writer.write("}");
   }

   private void writeLine(String s) throws IOException {
      this.writer.write(s);
      this.writer.write("\n");
   }

   private void write(String s) throws IOException {
      this.writer.write(s);
   }

   private void writeIndent() throws IOException {
      for(int i = 0; i < this.indent; ++i) {
         this.writer.write(32);
      }

   }

   private void indentAdd() {
      this.indent += this.indentStep;
   }

   private void indentRemove() {
      this.indent -= this.indentStep;
   }
}
