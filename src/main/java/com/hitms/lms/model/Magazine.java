package com.hitms.lms.model;

/** A magazine in the library catalogue. */
public class Magazine extends LibraryItem {
  /** Creates a magazine record.
   *
   * @param title the magazine title
   * @param itemId the catalogue identifier
   */
  public Magazine(String title, String itemId) {
    super(title, itemId);
  }

  @Override
  public int getLoanPeriodDays() {
    return 3;
  }
}
