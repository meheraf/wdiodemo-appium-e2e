package com.wdiodemo.screens;

import com.wdiodemo.constants.ExpectedMessages;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/** Screen object for the Home screen ({@code ~Home-screen}). */
public class HomeScreen extends BaseScreen {

  private static final By HOME_SCREEN = AppiumBy.accessibilityId("Home-screen");
  private static final By LOGO_TITLE =
      AppiumBy.androidUIAutomator("new UiSelector().text(\"WEBDRIVER\")");
  private static final By SUBTITLE =
      AppiumBy.androidUIAutomator(
          String.format("new UiSelector().text(\"%s\")", ExpectedMessages.HOME_SUBTITLE));

  /** Waits for the Home screen container to be visible. */
  public void waitForLoad() {
    waitVisible(HOME_SCREEN);
  }

  /** Returns {@code true} if the Home screen is displayed. */
  public boolean isDisplayed() {
    return isDisplayed(HOME_SCREEN);
  }

  /** Returns {@code true} if the WEBDRIVER logo title is displayed. */
  public boolean isLogoDisplayed() {
    return isDisplayed(LOGO_TITLE);
  }

  /** Returns {@code true} if the expected subtitle text is displayed. */
  public boolean isSubtitleDisplayed() {
    return isDisplayed(SUBTITLE);
  }
}