package com.hitms.lms.model;

/** A DVD in the library catalogue. */
public class Dvd extends LibraryItem {
  /** Creates a DVD record. */
  public Dvd(String title, String itemId) {
    super(title, itemId);
  }

  @Override
  public int getLoanPeriodDays() {
    return 7;
  }
}

