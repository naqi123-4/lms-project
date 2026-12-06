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

  /** Creates a loan for an item and member. */
  public Loan(LibraryItem item, String memberName, LocalDate dueDate) {
    this.item = Objects.requireNonNull(item);
    this.memberName = Objects.requireNonNull(memberName);
    this.dueDate = Objects.requireNonNull(dueDate);
  }

  /** Registers an observer for overdue notices. */
  public void addObserver(LoanObserver observer) {
    observers.add(Objects.requireNonNull(observer));
  }

  /** Notifies registered observers only when the due date has passed. */
  public void notifyOverdue() {
    if (dueDate.isBefore(LocalDate.now())) {
      for (LoanObserver observer : observers) {
        observer.onOverdue(item, memberName);
      }
    }
  }
}
