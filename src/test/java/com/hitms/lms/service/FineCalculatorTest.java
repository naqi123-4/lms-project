package com.hitms.lms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FineCalculatorTest {
  private final FineCalculator calculator = new FineCalculator();

  @Test
  void noFineWithinGracePeriod() {
    assertEquals(0.0, calculator.calculateFine(0));
    assertEquals(0.0, calculator.calculateFine(5));
    assertEquals(0.0, calculator.calculateFine(-1));
    assertEquals(0.0, calculator.calculateFine(Integer.MIN_VALUE));
  }

  @Test
  void chargesForDaysAfterGracePeriod() {
    assertEquals(0.5, calculator.calculateFine(6));
    assertEquals(5.0, calculator.calculateFine(15));
  }

  @Test
  void capsFineAtMaximum() {
    assertEquals(20.0, calculator.calculateFine(45));
    assertEquals(20.0, calculator.calculateFine(46));
    assertEquals(20.0, calculator.calculateFine(Integer.MAX_VALUE));
  }
}
