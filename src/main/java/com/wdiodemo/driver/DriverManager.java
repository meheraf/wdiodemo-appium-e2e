package com.wdiodemo.driver;

import com.wdiodemo.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import io.appium.java_client.service.local.flags.GeneralServerFlag;
import java.net.URI;
import java.nio.file.Path;
import java.time.Duration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Manages the lifecycle of the Appium server and {@link AndroidDriver} instance. */
public final class DriverManager {

  private static final Logger LOGGER = LoggerFactory.getLogger(DriverManager.class);
  private static final Duration SERVER_START_TIMEOUT = Duration.ofSeconds(60);
  private static AppiumDriverLocalService service;
  private static AndroidDriver driver;

  private DriverManager() {}

  /** Starts the local Appium server (if needed) and initializes an {@link AndroidDriver} session. */
  public static void initDriver() {
    if (driver != null) {
      return;
    }
    startService();
    UiAutomator2Options options = buildOptions();
    LOGGER.info("Starting AndroidDriver session on {}", service.getUrl());
    driver = new AndroidDriver(service.getUrl(), options);
  }

  /** Returns the active {@link AndroidDriver} instance. */
  public static AndroidDriver getDriver() {
    if (driver == null) {
      throw new IllegalStateException("Driver is not initialized. Call initDriver() first.");
    }
    return driver;
  }

  /** Quits the active {@link AndroidDriver} session and stops the local Appium server. */
  public static void quitDriver() {
    try {
      if (driver != null) {
        LOGGER.info("Quitting AndroidDriver session");
        driver.quit();
        driver = null;
      }
    } finally {
      stopService();
    }
  }

  private static void startService() {
    if (service != null && service.isRunning()) {
      return;
    }
    URI serverUri = URI.create(ConfigManager.getString("appium.server.url"));
    LOGGER.info("Starting local Appium server on {}:{}", serverUri.getHost(), serverUri.getPort());
    service =
        new AppiumServiceBuilder()
            .withIPAddress(serverUri.getHost())
            .usingPort(serverUri.getPort())
            .withArgument(
                GeneralServerFlag.ALLOW_INSECURE, "uiautomator2:chromedriver_autodownload")
            .withTimeout(SERVER_START_TIMEOUT)
            .build();
    service.start();
  }

  private static void stopService() {
    if (service != null && service.isRunning()) {
      LOGGER.info("Stopping local Appium server");
      service.stop();
      service = null;
    }
  }

  private static UiAutomator2Options buildOptions() {
    UiAutomator2Options options =
        new UiAutomator2Options()
            .setPlatformName(ConfigManager.getString("platform.name"))
            .setAutomationName(ConfigManager.getString("automation.name"))
            .setUdid(ConfigManager.getString("device.udid"))
            .setAppPackage(ConfigManager.getString("app.package"))
            .setAppActivity(ConfigManager.getString("app.activity"))
            .setNoReset(false)
            .setFullReset(false);

    String appPath = ConfigManager.getString("app.path");
    if (!appPath.isBlank()) {
      options.setApp(Path.of(appPath).toAbsolutePath().toString());
    }
    return options;
  }
}