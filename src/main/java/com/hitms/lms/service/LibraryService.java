package com.hitms.lms.service;

import com.hitms.lms.exception.BookUnavailableException;
import com.hitms.lms.exception.MemberNotFoundException;
import com.hitms.lms.model.Book;
import com.hitms.lms.model.Member;
import java.util.HashMap;
import java.util.Map;

/** Manages book stock and member records, with books added to the shared catalogue. */
public class LibraryService {
  private final Map<String, Member> members = new HashMap<>();
  private final Map<String, Book> books = new HashMap<>();
  private final Map<String, Integer> availableCopies = new HashMap<>();
  private final Map<String, Integer> totalCopies = new HashMap<>();

  /**
   * Adds a new book and its initial copies.
   *
   * @param book the book to add
   * @param copies the number of copies
   * @throws IllegalArgumentException if copies are not positive or the ISBN is already registered
   * @throws NullPointerException if the book or its ISBN is null
   */
  public void addBook(Book book, int copies) {
    if (copies <= 0 || books.containsKey(book.getIsbn())) {
      throw new IllegalArgumentException("Copies must be positive and ISBN must be new");
    }
    books.put(book.getIsbn(), book);
    LibraryDatabase.getInstance().addItem(book);
    availableCopies.put(book.getIsbn(), copies);
    totalCopies.put(book.getIsbn(), copies);
  }

  /**
   * Issues one available copy.
   *
   * @param isbn the ISBN of the book
   * @return true if a copy was issued
   * @throws BookUnavailableException if the ISBN is unknown or no copy is available
   */
  public boolean issueBook(String isbn) throws BookUnavailableException {
    int available = availableCopies.getOrDefault(isbn, 0);
    Book book = books.get(isbn);
    String title = book == null ? isbn : book.getTitle();
    availableCopies.put(isbn, issueBook(available, title));
    return true;
  }

  /**
   * Calculates the stock remaining after an issue.
   *
   * @param availableCopies the current stock
   * @param title the book title
   * @return the remaining stock
   * @throws BookUnavailableException if no copies are available
   */
  public int issueBook(int availableCopies, String title) throws BookUnavailableException {
    if (availableCopies <= 0) {
      throw new BookUnavailableException("No copies available for: " + title);
    }
    return availableCopies - 1;
  }

  /**
   * Returns one previously issued copy.
   *
   * @param isbn the ISBN of the book
   * @return true if the return was recorded, or false if unknown or all copies are available
   */
  public boolean returnBook(String isbn) {
    Integer total = totalCopies.get(isbn);
    if (total == null || availableCopies.get(isbn) >= total) {
      return false;
    }
    availableCopies.put(isbn, availableCopies.get(isbn) + 1);
    return true;
  }

  /**
   * Gets the number of available copies.
   *
   * @param isbn the ISBN of the book
   * @return available copies, or zero for an unknown ISBN
   */
  public int getAvailableCopies(String isbn) {
    return availableCopies.getOrDefault(isbn, 0);
  }

  /**
   * Registers a member, replacing an existing member with the same ID.
   *
   * @param member the member to register
   * @throws NullPointerException if member is null
   */
  public void registerMember(Member member) {
    members.put(member.getMemberId(), member);
  }

  /**
   * Finds a registered member.
   *
   * @param memberId the member identifier
   * @return the registered member
   * @throws MemberNotFoundException if the identifier is not registered
   */
  public Member findMember(String memberId) throws MemberNotFoundException {
    Member member = members.get(memberId);
    if (member == null) {
      throw new MemberNotFoundException("Member not found: " + memberId);
    }
    return member;
  }

  /**
   * Looks up a member by library ID.
   *
   * @param memberId the member identifier
   * @return the matching member
   * @throws MemberNotFoundException if the identifier is not registered
   */
  public Member findMemberById(String memberId) throws MemberNotFoundException {
    return findMember(memberId);
  }
}
