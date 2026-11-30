package optifine.json;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import optifine.json.JSONAware;
import optifine.json.JSONStreamAware;
import optifine.json.JSONValue;

public class JSONObject extends LinkedHashMap implements Map, JSONAware, JSONStreamAware {
   private static final long serialVersionUID = -503443796854799292L;

   public static void writeJSONString(Map map, Writer writer) throws IOException {
      if(map == null) {
         writer.write("null");
      } else {
         boolean flag = true;
         Iterator iterator = map.entrySet().iterator();
         writer.write(123);

         while(iterator.hasNext()) {
            if(flag) {
               flag = false;
            } else {
               writer.write(44);
            }

            Entry entry = (Entry)iterator.next();
            writer.write(34);
            writer.write(escape(String.valueOf(entry.getKey())));
            writer.write(34);
            writer.write(58);
            JSONValue.writeJSONString(entry.getValue(), writer);
         }

         writer.write(125);
      }
   }

   public void writeJSONString(Writer writer) throws IOException {
      writeJSONString(this, writer);
   }

   public static String toJSONString(Map map) {
      if(map == null) {
         return "null";
      } else {
         StringBuffer stringbuffer = new StringBuffer();
         boolean flag = true;
         Iterator iterator = map.entrySet().iterator();
         stringbuffer.append('{');

         while(iterator.hasNext()) {
            if(flag) {
               flag = false;
            } else {
               stringbuffer.append(',');
            }

            Entry entry = (Entry)iterator.next();
            toJSONString(String.valueOf(entry.getKey()), entry.getValue(), stringbuffer);
         }

         stringbuffer.append('}');
         return stringbuffer.toString();
      }
   }

   public String toJSONString() {
      return toJSONString(this);
   }

   private static String toJSONString(String s, Object object, StringBuffer stringbuffer) {
      stringbuffer.append('\"');
      if(s == null) {
         stringbuffer.append("null");
      } else {
         JSONValue.escape(s, stringbuffer);
      }

      stringbuffer.append('\"').append(':');
      stringbuffer.append(JSONValue.toJSONString(object));
      return stringbuffer.toString();
   }

   public String toString() {
      return this.toJSONString();
   }

   public static String toString(String s, Object object) {
      StringBuffer stringbuffer = new StringBuffer();
      toJSONString(s, object, stringbuffer);
      return stringbuffer.toString();
   }

   public static String escape(String s) {
      return JSONValue.escape(s);
   }
}
