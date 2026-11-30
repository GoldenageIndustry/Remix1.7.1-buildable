package me.remix.event.holder;

import me.remix.util.InputButtonType;

public class InputPacketHolder extends me.remix.network.packet.EmptyPacketHolder {
   private char character;
   private int buttonCode;
   private int keyCode;
   private InputButtonType inputButtonType;

   public InputPacketHolder(InputButtonType co) {
      this.character = ' ';
      this.inputButtonType = co;
      this.buttonCode = co.getButtonCode();
   }

   public InputButtonType getInputButtonType() {
      return this.inputButtonType;
   }

   public char getCharacter() {
      return this.character;
   }

   public int getButtonCode() {
      return this.buttonCode;
   }

   public int getKeyCode() {
      return this.keyCode;
   }

   public InputPacketHolder(int integer) {
      this(InputButtonType.ENUM_3);
      this.keyCode = integer;
   }

   public InputPacketHolder(int integer, char character) {
      this.buttonCode = integer;
      this.character = character;
      this.inputButtonType = InputButtonType.ENUM_2;
   }

   public void setButtonCode(int integer) {
      this.keyCode = integer;
   }
}
