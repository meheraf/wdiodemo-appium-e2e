package com.wdiodemo.utils;

import com.wdiodemo.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import java.time.Duration;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Utility for app lifecycle operations: backgrounding, deep links, terminate, and relaunch. */
public final class AppLifecycleUtils {

  private static final Logger LOGGER = LoggerFactory.getLogger(AppLifecycleUtils.class);
  private static final String MOBILE_DEEP_LINK_COMMAND = "mobile: deepLink";

  private AppLifecycleUtils() {}

  /** Sends the app to the background for the configured duration and restores it. */
  public static void runInBackground(AndroidDriver driver, int seconds) {
    LOGGER.info("Sending app to background for {} seconds", seconds);
    driver.runAppInBackground(Duration.ofSeconds(seconds));
  }

  /** Opens a deep link URL directly in the application under test. */
  public static void openDeepLink(AndroidDriver driver, String url) {
    String appPackage = ConfigManager.getString("app.package");
    LOGGER.info("Opening deep link {} for package {}", url, appPackage);
    driver.executeScript(MOBILE_DEEP_LINK_COMMAND, Map.of("url", url, "package", appPackage));
  }

  /** Terminates the application under test. */
  public static void terminateApp(AndroidDriver driver) {
    String appPackage = ConfigManager.getString("app.package");
    LOGGER.info("Terminating app {}", appPackage);
    driver.terminateApp(appPackage);
  }

  /** Activates (relaunches) the application under test. */
  public static void activateApp(AndroidDriver driver) {
    String appPackage = ConfigManager.getString("app.package");
    LOGGER.info("Activating app {}", appPackage);
    driver.activateApp(appPackage);
  }

  /** Queries the current {@link ApplicationState} of the application under test. */
  public static ApplicationState queryAppState(AndroidDriver driver) {
    String appPackage = ConfigManager.getString("app.package");
    return driver.queryAppState(appPackage);
  }
}