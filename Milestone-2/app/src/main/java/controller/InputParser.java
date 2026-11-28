package controller;
final class InputParser {
 private InputParser() {}
 static int quantity(String text) {
  try { return Integer.parseInt(text.trim()); }
  catch(NumberFormatException ex) { throw new IllegalArgumentException("Quantity must be a whole number."); }
 }
}
