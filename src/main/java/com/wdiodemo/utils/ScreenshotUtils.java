package com.wdiodemo.utils;

import com.wdiodemo.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.openqa.selenium.OutputType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Captures and saves screenshots to the configured output directory. */
public final class ScreenshotUtils {

  private static final Logger LOGGER = LoggerFactory.getLogger(ScreenshotUtils.class);
  private static final String PNG_EXTENSION = ".png";

  private ScreenshotUtils() {}

  /** Captures a screenshot and writes it to {@code screenshots.dir/<fileName>.png}. */
  public static Path captureScreenshot(AndroidDriver driver, String fileName) {
    Path outputDir = Path.of(ConfigManager.getString("screenshots.dir"));
    Path destination = outputDir.resolve(fileName + PNG_EXTENSION);
    try {
      Files.createDirectories(outputDir);
      File tempFile = driver.getScreenshotAs(OutputType.FILE);
      Files.copy(tempFile.toPath(), destination, StandardCopyOption.REPLACE_EXISTING);
      LOGGER.info("Saved screenshot to {}", destination.toAbsolutePath());
      return destination;
    } catch (IOException e) {
      throw new IllegalStateException("Failed to save screenshot: " + destination, e);
    }
  }
}