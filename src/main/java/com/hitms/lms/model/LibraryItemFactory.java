package com.hitms.lms.model;

import java.util.Locale;

/** Creates the appropriate kind of library item. */
public final class LibraryItemFactory {
  private LibraryItemFactory() { }

  /**
   * Creates an item from its type, title and catalogue ID. Books use an unknown author.
   *
   * @param itemType book, dvd or magazine, ignoring case
   * @param title the item title
   * @param itemId the catalogue identifier, used as ISBN for books
   * @return the new item
   * @throws IllegalArgumentException if the item type is unsupported
   * @throws NullPointerException if itemType is null
   */
  public static LibraryItem createLibraryItem(String itemType, String title, String itemId) {
    return switch (itemType.toLowerCase(Locale.ROOT)) {
      case "book" -> new Book(title, "Unknown", itemId);
      case "dvd" -> new Dvd(title, itemId);
      case "magazine" -> new Magazine(title, itemId);
      default -> throw new IllegalArgumentException("Unknown item type: " + itemType);
    };
  }
}
