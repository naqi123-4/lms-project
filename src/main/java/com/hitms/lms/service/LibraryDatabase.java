package com.hitms.lms.service;

import com.hitms.lms.model.LibraryItem;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Shared in-memory catalogue for the library. */
public final class LibraryDatabase {
  private final Map<String, LibraryItem> items = new ConcurrentHashMap<>();

  private LibraryDatabase() { }

  private static class Holder {
    private static final LibraryDatabase INSTANCE = new LibraryDatabase();
  }

  /** Returns the shared instance, creating it on first use.
   *
   * @return the shared catalogue
   */
  public static LibraryDatabase getInstance() {
    return Holder.INSTANCE;
  }

  /** Stores an item using its catalogue identifier, replacing any existing item with that ID.
   *
   * @param item the item to store
   * @throws NullPointerException if the item or its ID is null
   */
  public void addItem(LibraryItem item) {
    items.put(item.getItemId(), item);
  }

  /** Finds an item by its catalogue identifier.
   *
   * @param itemId the identifier to look up
   * @return the matching item, or null if it is not present
   * @throws NullPointerException if itemId is null
   */
  public LibraryItem findItem(String itemId) {
    return items.get(itemId);
  }
}
