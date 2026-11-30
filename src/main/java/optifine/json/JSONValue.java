package optifine.json;

import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.Writer;
import java.util.List;
import java.util.Map;
import optifine.json.JSONArray;
import optifine.json.JSONAware;
import optifine.json.JSONObject;
import optifine.json.JSONParser;
import optifine.json.JSONStreamAware;
import optifine.json.ParseException;

public class JSONValue {
   public static Object parse(Reader reader) {
      try {
         JSONParser jsonparser = new JSONParser();
         return jsonparser.parse(reader);
      } catch (Exception var2) {
         return null;
      }
   }

   public static Object parse(String s) {
      StringReader stringreader = new StringReader(s);
      return parse((Reader)stringreader);
   }

   public static Object parseWithException(Reader reader) throws IOException, ParseException {
      JSONParser jsonparser = new JSONParser();
      return jsonparser.parse(reader);
   }

   public static Object parseWithException(String s) throws ParseException {
      JSONParser jsonparser = new JSONParser();
      return jsonparser.parse(s);
   }

   public static void writeJSONString(Object object, Writer writer) throws IOException {
      if(object == null) {
         writer.write("null");
      } else if(object instanceof String) {
         writer.write(34);
         writer.write(escape((String)object));
         writer.write(34);
      } else if(object instanceof Double) {
         if(!((Double)object).isInfinite() && !((Double)object).isNaN()) {
            writer.write(object.toString());
         } else {
            writer.write("null");
         }

      } else if(!(object instanceof Float)) {
         if(object instanceof Number) {
            writer.write(object.toString());
         } else if(object instanceof Boolean) {
            writer.write(object.toString());
         } else if(object instanceof JSONStreamAware) {
            ((JSONStreamAware)object).writeJSONString(writer);
         } else if(object instanceof JSONAware) {
            writer.write(((JSONAware)object).toJSONString());
         } else if(object instanceof Map) {
            JSONObject.writeJSONString((Map)object, writer);
         } else if(object instanceof List) {
            JSONArray.writeJSONString((List)object, writer);
         } else {
            writer.write(object.toString());
         }
      } else {
         if(!((Float)object).isInfinite() && !((Float)object).isNaN()) {
            writer.write(object.toString());
         } else {
            writer.write("null");
         }

      }
   }

   public static String toJSONString(Object object) {
      return object == null?"null":(object instanceof String?"\"" + escape((String)object) + "\"":(object instanceof Double?(!((Double)object).isInfinite() && !((Double)object).isNaN()?object.toString():"null"):(object instanceof Float?(!((Float)object).isInfinite() && !((Float)object).isNaN()?object.toString():"null"):(object instanceof Number?object.toString():(object instanceof Boolean?object.toString():(object instanceof JSONAware?((JSONAware)object).toJSONString():(object instanceof Map?JSONObject.toJSONString((Map)object):(object instanceof List?JSONArray.toJSONString((List)object):object.toString()))))))));
   }

   public static String escape(String s) {
      if(s == null) {
         return null;
      } else {
         StringBuffer stringbuffer = new StringBuffer();
         escape(s, stringbuffer);
         return stringbuffer.toString();
      }
   }

   static void escape(String s, StringBuffer stringbuffer) {
      for(int i = 0; i < s.length(); ++i) {
         char c0 = s.charAt(i);
         switch(c0) {
         case '\b':
            stringbuffer.append("\\b");
            continue;
         case '\t':
            stringbuffer.append("\\t");
            continue;
         case '\n':
            stringbuffer.append("\\n");
            continue;
         case '\f':
            stringbuffer.append("\\f");
            continue;
         case '\r':
            stringbuffer.append("\\r");
            continue;
         case '\"':
            stringbuffer.append("\\\"");
            continue;
         case '\\':
            stringbuffer.append("\\\\");
            continue;
         }

         if(c0 >= 0 && c0 <= 31 || c0 >= 127 && c0 <= 159 || c0 >= 8192 && c0 <= 8447) {
            String s1 = Integer.toHexString(c0);
            stringbuffer.append("\\u");

            for(int j = 0; j < 4 - s1.length(); ++j) {
               stringbuffer.append('0');
            }

            stringbuffer.append(s1.toUpperCase());
         } else {
            stringbuffer.append(c0);
         }
      }

   }
}
