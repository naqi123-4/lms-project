package com.hitms.lms;

/** Provides calculations for lists of prices. */
public class PriceUtils {

  /**
   * Adds all the prices in an array.
   *
   * @param prices the prices to add
   * @return the sum of the prices
   */
  public static double total(double[] prices) {
    double sum = 0;
    for (double price : prices) {
      sum += price; // Keep a running total for the current list.
    }
    return sum;
  }

  /**
   * Calculates the arithmetic mean of the prices.
   *
   * @param prices the prices to average
   * @return the mean, or NaN when the array is empty
   */
  public static double average(double[] prices) {
    return total(prices) / prices.length;
  }
}
