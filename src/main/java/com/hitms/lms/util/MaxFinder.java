package com.hitms.lms.util;

/** Finds the largest integer in an array. */
public class MaxFinder {
  /**
   * Finds the maximum value.
   *
   * @param numbers a nonempty array
   * @return the maximum value
   * @throws IllegalArgumentException if the array is empty
   */
  public static int findMax(int[] numbers) {
    if (numbers.length == 0) {
      throw new IllegalArgumentException("At least one number is required");
    }
    int maxValue = numbers[0];
    for (int number : numbers) {
      if (number > maxValue) {
        maxValue = number;
      }
    }
    return maxValue;
  }
}
