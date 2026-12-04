package com.hitms.lms.util;

import java.io.IOException;
import java.util.logging.FileHandler;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/** Writes application progress to a log file. */
public class AppLogger {
  private static final Logger LOGGER = Logger.getLogger(AppLogger.class.getName());

  /**
   * Records the progress messages in app.log.
   *
   * @throws IOException if the log file cannot be opened
   */
  public static void logProgress() throws IOException {
    FileHandler handler = new FileHandler("app.log", true);
    handler.setFormatter(new SimpleFormatter());
    LOGGER.setUseParentHandlers(false);
    LOGGER.addHandler(handler);
    try {
      LOGGER.info("Starting process...");
      LOGGER.info("Step completed");
    } finally {
      LOGGER.removeHandler(handler);
      handler.close();
    }
  }
}
