package com.hitms.lms.util;

/** Demonstrates handling an invalid division. */
public class DivisionDemo {
  /**
   * Divides two numbers, reporting division by zero.
   *
   * @param numerator the number to divide
   * @param denominator the divisor
   * @return the result, or null when the divisor is zero
   */
  public static Integer safeDivide(int numerator, int denominator) {
    try {
      return numerator / denominator;
    } catch (ArithmeticException exception) {
      System.out.println("Cannot divide by zero.");
      return null;
    } finally {
      System.out.println("Division attempt finished.");
    }
  }
}
