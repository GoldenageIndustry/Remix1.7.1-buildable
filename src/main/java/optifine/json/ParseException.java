package optifine.json;

public class ParseException extends Exception {
   private static final long serialVersionUID = -7880698968187728548L;
   public static final int ERROR_UNEXPECTED_CHAR = 0;
   public static final int ERROR_UNEXPECTED_TOKEN = 1;
   public static final int ERROR_UNEXPECTED_EXCEPTION = 2;
   private int errorType;
   private Object unexpectedObject;
   private int position;

   public ParseException(int i) {
      this(-1, i, (Object)null);
   }

   public ParseException(int i, Object object) {
      this(-1, i, object);
   }

   public ParseException(int i, int j, Object object) {
      this.position = i;
      this.errorType = j;
      this.unexpectedObject = object;
   }

   public int getErrorType() {
      return this.errorType;
   }

   public void setErrorType(int i) {
      this.errorType = i;
   }

   public int getPosition() {
      return this.position;
   }

   public void setPosition(int i) {
      this.position = i;
   }

   public Object getUnexpectedObject() {
      return this.unexpectedObject;
   }

   public void setUnexpectedObject(Object object) {
      this.unexpectedObject = object;
   }

   public String toString() {
      StringBuffer stringbuffer = new StringBuffer();
      switch(this.errorType) {
      case 0:
         stringbuffer.append("Unexpected character (").append(this.unexpectedObject).append(") at position ").append(this.position).append(".");
         break;
      case 1:
         stringbuffer.append("Unexpected token ").append(this.unexpectedObject).append(" at position ").append(this.position).append(".");
         break;
      case 2:
         stringbuffer.append("Unexpected exception at position ").append(this.position).append(": ").append(this.unexpectedObject);
         break;
      default:
         stringbuffer.append("Unkown error at position ").append(this.position).append(".");
      }

      return stringbuffer.toString();
   }
}
