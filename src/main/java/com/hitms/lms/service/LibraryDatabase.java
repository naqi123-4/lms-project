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

  /** Returns the shared instance, creating it on first use. */
  public static LibraryDatabase getInstance() {
    return Holder.INSTANCE;
  }

  /** Stores an item using its catalogue identifier. */
  public void addItem(LibraryItem item) {
    items.put(item.getItemId(), item);
  }

  /** Finds an item by its catalogue identifier, or returns null. */
  public LibraryItem findItem(String itemId) {
    return items.get(itemId);
  }
}
