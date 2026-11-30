package optifine;

import java.util.Arrays;
import java.util.regex.Pattern;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagByte;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagDouble;
import net.minecraft.nbt.NBTTagFloat;
import net.minecraft.nbt.NBTTagInt;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagLong;
import net.minecraft.nbt.NBTTagShort;
import net.minecraft.nbt.NBTTagString;
import optifine.Config;
import optifine.StrUtils;
import org.apache.commons.lang3.StringEscapeUtils;

public class NbtTagValue {
   private String[] parents = null;
   private String name = null;
   private boolean negative = false;
   private int type = 0;
   private String value = null;
   private int valueFormat = 0;
   private static final int TYPE_TEXT = 0;
   private static final int TYPE_PATTERN = 1;
   private static final int TYPE_IPATTERN = 2;
   private static final int TYPE_REGEX = 3;
   private static final int TYPE_IREGEX = 4;
   private static final String PREFIX_PATTERN = "pattern:";
   private static final String PREFIX_IPATTERN = "ipattern:";
   private static final String PREFIX_REGEX = "regex:";
   private static final String PREFIX_IREGEX = "iregex:";
   private static final int FORMAT_DEFAULT = 0;
   private static final int FORMAT_HEX_COLOR = 1;
   private static final String PREFIX_HEX_COLOR = "#";
   private static final Pattern PATTERN_HEX_COLOR = Pattern.compile("^#[0-9a-f]{6}+$");

   public NbtTagValue(String s, String s1) {
      String[] astring = Config.tokenize(s, ".");
      this.parents = (String[])Arrays.copyOfRange(astring, 0, astring.length - 1);
      this.name = astring[astring.length - 1];
      if(s1.startsWith("!")) {
         this.negative = true;
         s1 = s1.substring(1);
      }

      if(s1.startsWith("pattern:")) {
         this.type = 1;
         s1 = s1.substring("pattern:".length());
      } else if(s1.startsWith("ipattern:")) {
         this.type = 2;
         s1 = s1.substring("ipattern:".length()).toLowerCase();
      } else if(s1.startsWith("regex:")) {
         this.type = 3;
         s1 = s1.substring("regex:".length());
      } else if(s1.startsWith("iregex:")) {
         this.type = 4;
         s1 = s1.substring("iregex:".length()).toLowerCase();
      } else {
         this.type = 0;
      }

      s1 = StringEscapeUtils.unescapeJava(s1);
      if(this.type == 0 && PATTERN_HEX_COLOR.matcher(s1).matches()) {
         this.valueFormat = 1;
      }

      this.value = s1;
   }

   public boolean matches(NBTTagCompound nbttagcompound) {
      return this.negative?!this.matchesCompound(nbttagcompound):this.matchesCompound(nbttagcompound);
   }

   public boolean matchesCompound(NBTTagCompound nbttagcompound) {
      if(nbttagcompound == null) {
         return false;
      } else {
         NBTBase nbtbase = nbttagcompound;

         for(int i = 0; i < this.parents.length; ++i) {
            String s = this.parents[i];
            nbtbase = getChildTag(nbtbase, s);
            if(nbtbase == null) {
               return false;
            }
         }

         if(this.name.equals("*")) {
            return this.matchesAnyChild(nbtbase);
         } else {
            nbtbase = getChildTag(nbtbase, this.name);
            if(nbtbase == null) {
               return false;
            } else if(this.matchesBase(nbtbase)) {
               return true;
            } else {
               return false;
            }
         }
      }
   }

   private boolean matchesAnyChild(NBTBase nbtbase) {
      if(nbtbase instanceof NBTTagCompound) {
         NBTTagCompound nbttagcompound = (NBTTagCompound)nbtbase;

         for(String s : nbttagcompound.getKeySet()) {
            NBTBase nbtbase1 = nbttagcompound.getTag(s);
            if(this.matchesBase(nbtbase1)) {
               return true;
            }
         }
      }

      if(nbtbase instanceof NBTTagList) {
         NBTTagList nbttaglist = (NBTTagList)nbtbase;
         int i = nbttaglist.tagCount();

         for(int j = 0; j < i; ++j) {
            NBTBase nbtbase2 = nbttaglist.get(j);
            if(this.matchesBase(nbtbase2)) {
               return true;
            }
         }
      }

      return false;
   }

   private static NBTBase getChildTag(NBTBase nbtbase, String s) {
      if(nbtbase instanceof NBTTagCompound) {
         NBTTagCompound nbttagcompound = (NBTTagCompound)nbtbase;
         return nbttagcompound.getTag(s);
      } else if(nbtbase instanceof NBTTagList) {
         NBTTagList nbttaglist = (NBTTagList)nbtbase;
         if(s.equals("count")) {
            return new NBTTagInt(nbttaglist.tagCount());
         } else {
            int i = Config.parseInt(s, -1);
            return i < 0?null:nbttaglist.get(i);
         }
      } else {
         return null;
      }
   }

   public boolean matchesBase(NBTBase nbtbase) {
      if(nbtbase == null) {
         return false;
      } else {
         String s = getNbtString(nbtbase, this.valueFormat);
         return this.matchesValue(s);
      }
   }

   public boolean matchesValue(String s) {
      if(s == null) {
         return false;
      } else {
         switch(this.type) {
         case 0:
            return s.equals(this.value);
         case 1:
            return this.matchesPattern(s, this.value);
         case 2:
            return this.matchesPattern(s.toLowerCase(), this.value);
         case 3:
            return this.matchesRegex(s, this.value);
         case 4:
            return this.matchesRegex(s.toLowerCase(), this.value);
         default:
            throw new IllegalArgumentException("Unknown NbtTagValue type: " + this.type);
         }
      }
   }

   private boolean matchesPattern(String s, String s1) {
      return StrUtils.equalsMask(s, s1, '*', '?');
   }

   private boolean matchesRegex(String s, String s1) {
      return s.matches(s1);
   }

   private static String getNbtString(NBTBase nbtbase, int i) {
      if(nbtbase == null) {
         return null;
      } else if(nbtbase instanceof NBTTagString) {
         NBTTagString nbttagstring = (NBTTagString)nbtbase;
         return nbttagstring.getString();
      } else if(nbtbase instanceof NBTTagInt) {
         NBTTagInt nbttagint = (NBTTagInt)nbtbase;
         return i == 1?"#" + StrUtils.fillLeft(Integer.toHexString(nbttagint.getInt()), 6, '0'):Integer.toString(nbttagint.getInt());
      } else if(nbtbase instanceof NBTTagByte) {
         NBTTagByte nbttagbyte = (NBTTagByte)nbtbase;
         return Byte.toString(nbttagbyte.getByte());
      } else if(nbtbase instanceof NBTTagShort) {
         NBTTagShort nbttagshort = (NBTTagShort)nbtbase;
         return Short.toString(nbttagshort.getShort());
      } else if(nbtbase instanceof NBTTagLong) {
         NBTTagLong nbttaglong = (NBTTagLong)nbtbase;
         return Long.toString(nbttaglong.getLong());
      } else if(nbtbase instanceof NBTTagFloat) {
         NBTTagFloat nbttagfloat = (NBTTagFloat)nbtbase;
         return Float.toString(nbttagfloat.getFloat());
      } else if(nbtbase instanceof NBTTagDouble) {
         NBTTagDouble nbttagdouble = (NBTTagDouble)nbtbase;
         return Double.toString(nbttagdouble.getDouble());
      } else {
         return nbtbase.toString();
      }
   }

   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();

      for(int i = 0; i < this.parents.length; ++i) {
         String s = this.parents[i];
         if(i > 0) {
            stringbuffer.append(".");
         }

         stringbuffer.append(s);
      }

      if(stringbuffer.length() > 0) {
         stringbuffer.append(".");
      }

      stringbuffer.append(this.name);
      stringbuffer.append(" = ");
      stringbuffer.append(this.value);
      return stringbuffer.toString();
   }
}
