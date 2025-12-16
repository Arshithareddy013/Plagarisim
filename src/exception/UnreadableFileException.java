// Source code is decompiled from a .class file using FernFlower decompiler (from Intellij IDEA).
package exception;

public class UnreadableFileException extends Exception {
   public UnreadableFileException(String var1) {
      super("Cannot read file: " + var1);
   }
}