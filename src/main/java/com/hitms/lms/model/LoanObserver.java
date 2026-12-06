package com.hitms.lms.model;

/** Receives notifications about overdue loans. */
@FunctionalInterface
public interface LoanObserver {
  /** Handles an overdue item and its member. */
  void onOverdue(LibraryItem item, String memberName);
}
