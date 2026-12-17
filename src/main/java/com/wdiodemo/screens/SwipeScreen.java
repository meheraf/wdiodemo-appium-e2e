package com.wdiodemo.screens;

import com.wdiodemo.constants.ExpectedMessages;
import com.wdiodemo.utils.GestureUtils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/** Screen object for the Swipe screen ({@code ~Swipe-screen}). */
public class SwipeScreen extends BaseScreen {

  private static final By SWIPE_SCREEN = AppiumBy.accessibilityId("Swipe-screen");
  private static final By HIDDEN_LOGO = AppiumBy.accessibilityId("WebdriverIO logo");
  private static final By HIDDEN_TEXT =
      AppiumBy.androidUIAutomator(
          String.format("new UiSelector().text(\"%s\")", ExpectedMessages.HIDDEN_SWIPE_TEXT));

  /** Returns {@code true} if the Swipe screen is displayed. */
  public boolean isDisplayed() {
    return isDisplayed(SWIPE_SCREEN);
  }

  /** Returns {@code true} if a carousel card with the given title is currently visible. */
  public boolean isCardTitleDisplayed(String title) {
    By titleLocator =
        AppiumBy.androidUIAutomator(String.format("new UiSelector().text(\"%s\")", title));
    return isDisplayed(titleLocator);
  }

  /** Swipes the carousel once to the left (next card). */
  public void swipeCarouselLeft() {
    WebElement container = waitVisible(SWIPE_SCREEN);
    GestureUtils.swipeLeftOnElement(driver, container);
  }

  /** Swipes the carousel once to the right (previous card). */
  public void swipeCarouselRight() {
    WebElement container = waitVisible(SWIPE_SCREEN);
    GestureUtils.swipeRightOnElement(driver, container);
  }

  /** Scrolls vertically down on the Swipe screen until the hidden element appears. */
  public void scrollDownToHiddenElement(int maxSwipes) {
    for (int i = 0; i < maxSwipes && !isHiddenTextDisplayed(); i++) {
      GestureUtils.scrollDown(driver);
    }
  }

  /** Returns {@code true} if the hidden WebdriverIO logo is visible. */
  public boolean isHiddenLogoDisplayed() {
    return isDisplayed(HIDDEN_LOGO);
  }

  /** Returns {@code true} if the hidden "You found me!!!" text is visible. */
  public boolean isHiddenTextDisplayed() {
    return isDisplayed(HIDDEN_TEXT);
  }
}