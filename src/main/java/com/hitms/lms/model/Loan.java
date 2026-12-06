package com.hitms.lms.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Tracks a due date and notifies observers when a loan is overdue. */
public class Loan {
  private final LibraryItem item;
  private final String memberName;
  private final LocalDate dueDate;
  private final List<LoanObserver> observers = new ArrayList<>();

  /** Creates a loan for an item and member.
   *
   * @param item the borrowed item
   * @param memberName the borrower's name
   * @param dueDate the date by which the item should be returned
   * @throws NullPointerException if an argument is null
   */
  public Loan(LibraryItem item, String memberName, LocalDate dueDate) {
    this.item = Objects.requireNonNull(item);
    this.memberName = Objects.requireNonNull(memberName);
    this.dueDate = Objects.requireNonNull(dueDate);
  }

  /** Registers an observer for overdue notices.
   *
   * @param observer the callback to register
   * @throws NullPointerException if observer is null
   */
  public void addObserver(LoanObserver observer) {
    observers.add(Objects.requireNonNull(observer));
  }

  /** Notifies each registered observer when the due date is before today. */
  public void notifyOverdue() {
    if (dueDate.isBefore(LocalDate.now())) {
      for (LoanObserver observer : observers) {
        observer.onOverdue(item, memberName);
      }
    }
  }
}
