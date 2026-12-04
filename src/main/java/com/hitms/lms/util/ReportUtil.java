package com.hitms.lms.util;

/** Calculates and prints a report for student scores. */
public class ReportUtil {

  /**
   * Calculates the mean score.
   *
   * @param scores the scores to average
   * @return the arithmetic mean
   * @throws IllegalArgumentException if no scores are supplied
   */
  public static double calculateAverage(int[] scores) {
    if (scores.length == 0) {
      throw new IllegalArgumentException("At least one score is required");
    }
    long total = 0;
    for (int score : scores) {
      total += score;
    }
    return (double) total / scores.length;
  }

  /**
   * Prints the mean score.
   *
   * @param scores the scores to report
   */
  public static void printReport(int[] scores) {
    System.out.println("Average score: " + calculateAverage(scores));
  }
}
