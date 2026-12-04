package com.hitms.lms;

import org.fusesource.jansi.Ansi;
import org.fusesource.jansi.AnsiConsole;

/** Demonstrates colored console output. */
public class Colors {

  /**
   * Prints the greeting in green.
   *
   * @param args command-line arguments (unused)
   */
  public static void main(String[] args) {
    System.setProperty("jansi.mode", "force");
    AnsiConsole.systemInstall();
    try {
      System.out.println(Ansi.ansi().fg(Ansi.Color.GREEN)
          .a("Hello, Software Construction!").reset());
    } finally {
      AnsiConsole.systemUninstall();
    }
  }
}
