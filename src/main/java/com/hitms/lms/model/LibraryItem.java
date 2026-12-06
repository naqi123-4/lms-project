package com.hitms.lms.model;

/** Common details and borrowing contract for a library item. */
public abstract class LibraryItem {
  private final String title;
  private final String itemId;

  /**
   * Creates an item with a title and identifier.
   *
   * @param title the item title
   * @param itemId the catalogue identifier
   */
  protected LibraryItem(String title, String itemId) {
    this.title = title;
    this.itemId = itemId;
  }

  /** Returns the item title.
   *
   * @return the title
   */
  public String getTitle() {
    return title;
  }

  /** Returns the catalogue identifier.
   *
   * @return the item ID
   */
  public String getItemId() {
    return itemId;
  }

  /** Returns the number of days the item may be borrowed.
   *
   * @return the loan period in days
   */
  public abstract int getLoanPeriodDays();

  @Override
  public String toString() {
    return title + " (" + itemId + ")";
  }
}
