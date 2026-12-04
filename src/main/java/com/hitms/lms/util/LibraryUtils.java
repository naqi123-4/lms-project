package com.hitms.lms.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

/** Provides reusable title and date helpers. */
public class LibraryUtils {

  /**
   * Trims a title and capitalizes the first letter of each word.
   *
   * @param title the title to format
   * @return the formatted title
   */
  public static String formatTitle(String title) {
    String trimmed = title.strip().toLowerCase(Locale.ROOT);
    if (trimmed.isEmpty()) {
      return "";
    }
    StringBuilder result = new StringBuilder();
    for (String word : trimmed.split("\\s+")) {
      if (result.length() > 0) {
        result.append(' ');
      }
      result.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
    }
    return result.toString();
  }

  /**
   * Calculates the absolute number of days between two dates.
   *
   * @param date1 the first date
   * @param date2 the second date
   * @return the number of days between the dates
   */
  public static long daysBetween(LocalDate date1, LocalDate date2) {
    return Math.abs(ChronoUnit.DAYS.between(date1, date2));
  }
}
