package com.wdiodemo.steps;

import com.wdiodemo.config.ConfigManager;
import com.wdiodemo.driver.DriverManager;
import com.wdiodemo.utils.AppLifecycleUtils;
import com.wdiodemo.utils.ScreenshotUtils;
import io.appium.java_client.appmanagement.ApplicationState;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;

/** High-level steps for app backgrounding, deep links, terminate/relaunch, and screenshots. */
public class AppLifecycleSteps {

  /** Sends the app to the background for the configured duration and returns to it. */
  public void backgroundAndRestoreApp() {
    int seconds = ConfigManager.getInt("app.background.seconds");
    AppLifecycleUtils.runInBackground(DriverManager.getDriver(), seconds);
  }

  /** Opens the given deep link URL in the application under test. */
  public void openDeepLink(String url) {
    AppLifecycleUtils.openDeepLink(DriverManager.getDriver(), url);
  }

  /** Terminates the app and returns its resulting {@link ApplicationState}. */
  public ApplicationState terminateAndQueryState() {
    AppLifecycleUtils.terminateApp(DriverManager.getDriver());
    return AppLifecycleUtils.queryAppState(DriverManager.getDriver());
  }

  /** Activates (relaunches) the app, waits for foreground, and returns its state. */
  public ApplicationState activateAndQueryState() {
    AppLifecycleUtils.activateApp(DriverManager.getDriver());
    int timeoutSeconds = ConfigManager.getInt("wait.explicit.seconds");
    new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(timeoutSeconds))
        .until(
            d ->
                AppLifecycleUtils.queryAppState(DriverManager.getDriver())
                    == ApplicationState.RUNNING_IN_FOREGROUND);
    return AppLifecycleUtils.queryAppState(DriverManager.getDriver());
  }

  /** Captures a screenshot with the given base filename and returns its saved {@link Path}. */
  public Path captureScreenshot(String fileName) {
    return ScreenshotUtils.captureScreenshot(DriverManager.getDriver(), fileName);
  }
}