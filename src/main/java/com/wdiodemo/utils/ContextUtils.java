package com.wdiodemo.utils;

import com.wdiodemo.config.ConfigManager;
import com.wdiodemo.constants.AppConstants;
import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import java.util.Set;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Utility for switching between {@code NATIVE_APP} and WebView contexts. */
public final class ContextUtils {

  private static final Logger LOGGER = LoggerFactory.getLogger(ContextUtils.class);

  private ContextUtils() {}

  /** Waits for the app's WebView context to become available and switches to it. */
  public static String switchToWebView(AndroidDriver driver) {
    String expectedWebView =
        AppConstants.WEBVIEW_CONTEXT_PREFIX + ConfigManager.getString("app.package");
    int timeoutSeconds = ConfigManager.getInt("wait.webview.seconds");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
    wait.until(d -> driver.getContextHandles().contains(expectedWebView));

    LOGGER.info("Switching context to {}", expectedWebView);
    driver.context(expectedWebView);
    return driver.getContext();
  }

  /** Switches back to the {@code NATIVE_APP} context. */
  public static String switchToNative(AndroidDriver driver) {
    LOGGER.info("Switching context to {}", AppConstants.NATIVE_CONTEXT);
    driver.context(AppConstants.NATIVE_CONTEXT);
    return driver.getContext();
  }

  /** Returns all currently available context handles. */
  public static Set<String> getAvailableContexts(AndroidDriver driver) {
    return driver.getContextHandles();
  }
}