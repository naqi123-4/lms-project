package com.hitms.lms.model;

import java.util.Locale;

/** Creates the appropriate kind of library item. */
public final class LibraryItemFactory {
  private LibraryItemFactory() { }

  /** Creates an item from its type, title and catalogue ID. */
  public static LibraryItem createLibraryItem(String itemType, String title, String itemId) {
    return switch (itemType.toLowerCase(Locale.ROOT)) {
      case "book" -> new Book(title, "Unknown", itemId);
      case "dvd" -> new Dvd(title, itemId);
      case "magazine" -> new Magazine(title, itemId);
      default -> throw new IllegalArgumentException("Unknown item type: " + itemType);
    };
  }
}
