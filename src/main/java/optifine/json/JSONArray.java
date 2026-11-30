package optifine.json;

import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import optifine.json.JSONAware;
import optifine.json.JSONStreamAware;
import optifine.json.JSONValue;

public class JSONArray extends ArrayList implements List, JSONAware, JSONStreamAware {
   private static final long serialVersionUID = 3957988303675231981L;

   public static void writeJSONString(List list, Writer writer) throws IOException {
      if(list == null) {
         writer.write("null");
      } else {
         boolean flag = true;
         Iterator iterator = list.iterator();
         writer.write(91);

         while(iterator.hasNext()) {
            if(flag) {
               flag = false;
            } else {
               writer.write(44);
            }

            Object object = iterator.next();
            if(object == null) {
               writer.write("null");
            } else {
               JSONValue.writeJSONString(object, writer);
            }
         }

         writer.write(93);
      }
   }

   public void writeJSONString(Writer writer) throws IOException {
      writeJSONString(this, writer);
   }

   public static String toJSONString(List list) {
      if(list == null) {
         return "null";
      } else {
         boolean flag = true;
         StringBuffer stringbuffer = new StringBuffer();
         Iterator iterator = list.iterator();
         stringbuffer.append('[');

         while(iterator.hasNext()) {
            if(flag) {
               flag = false;
            } else {
               stringbuffer.append(',');
            }

            Object object = iterator.next();
            if(object == null) {
               stringbuffer.append("null");
            } else {
               stringbuffer.append(JSONValue.toJSONString(object));
            }
         }

         stringbuffer.append(']');
         return stringbuffer.toString();
      }
   }

   public String toJSONString() {
      return toJSONString(this);
   }

   public String toString() {
      return this.toJSONString();
   }
}
