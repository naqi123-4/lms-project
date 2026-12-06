package com.hitms.lms.service;

/** Calculates charges for overdue items. */
public class FineCalculator {
  private static final int GRACE_PERIOD_DAYS = 5;
  private static final double FINE_PER_DAY = 0.5;
  private static final double MAX_FINE = 20.0;

  /** Calculates the fine for the number of days overdue.
   *
   * @param daysOverdue the number of days overdue
   * @return the fine after applying the grace period and maximum
   */
  public double calculateFine(int daysOverdue) {
    return capFine(calculateRawFine(daysOverdue));
  }

  private double calculateRawFine(int daysOverdue) {
    if (daysOverdue <= GRACE_PERIOD_DAYS) {
      return 0.0;
    }
    return (daysOverdue - GRACE_PERIOD_DAYS) * FINE_PER_DAY;
  }

  private double capFine(double fine) {
    return Math.min(fine, MAX_FINE);
  }
}
