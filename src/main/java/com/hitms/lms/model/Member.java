package com.hitms.lms.model;

/** Stores the identifying details of a library member. */
public class Member {
  private final String memberId;
  private final String name;

  /**
   * Creates a member record.
   *
   * @param memberId the member's library ID
   * @param name the member's name
   */
  public Member(String memberId, String name) {
    this.memberId = memberId;
    this.name = name;
  }

  /**
   * Returns the member's library ID.
   *
   * @return the member's library ID
   */
  public String getMemberId() {
    return this.memberId;
  }

  /**
   * Returns the member's name.
   *
   * @return the member's name
   */
  public String getName() {
    return this.name;
  }
}
