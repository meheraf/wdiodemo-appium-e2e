package com.wdiodemo.screens;

import com.wdiodemo.constants.ExpectedMessages;
import com.wdiodemo.utils.GestureUtils;
import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/** Screen object for the Drag and Drop puzzle screen ({@code ~Drag-screen}). */
public class DragScreen extends BaseScreen {

  private static final By DRAG_SCREEN = AppiumBy.accessibilityId("Drag-screen");
  private static final By RETRY_BUTTON = AppiumBy.accessibilityId("button-Retry");
  private static final By CONGRATS_TITLE =
      AppiumBy.androidUIAutomator(
          String.format("new UiSelector().text(\"%s\")", ExpectedMessages.PUZZLE_CONGRATS_TITLE));
  private static final By CONGRATS_MESSAGE =
      AppiumBy.androidUIAutomator(
          String.format(
              "new UiSelector().text(\"%s\")", ExpectedMessages.PUZZLE_CONGRATS_MESSAGE));

  private static final String DRAG_PREFIX = "drag-";
  private static final String DROP_PREFIX = "drop-";

  /** Returns {@code true} if the Drag screen is displayed. */
  public boolean isDisplayed() {
    return isDisplayed(DRAG_SCREEN);
  }

  /** Drags a puzzle piece by its suffix (e.g., {@code "l1"}) onto its matching drop zone. */
  public void dragPieceToDropZone(String pieceSuffix) {
    WebElement source = waitVisible(dragLocator(pieceSuffix));
    WebElement target = waitVisible(dropLocator(pieceSuffix));
    GestureUtils.dragAndDrop(driver, source, target);
  }

  /** Returns {@code true} if the puzzle piece with {@code pieceSuffix} is visible. */
  public boolean isPieceDisplayed(String pieceSuffix) {
    return isDisplayed(dragLocator(pieceSuffix));
  }

  /** Returns {@code true} if the puzzle completion title and message are displayed. */
  public boolean isCongratulationsDisplayed() {
    return isDisplayed(CONGRATS_TITLE) && isDisplayed(CONGRATS_MESSAGE);
  }

  /** Returns {@code true} if the Retry button is displayed. */
  public boolean isRetryButtonDisplayed() {
    return isDisplayed(RETRY_BUTTON);
  }

  /** Taps the Retry button to reset the puzzle. */
  public void tapRetry() {
    click(RETRY_BUTTON);
  }

  private By dragLocator(String pieceSuffix) {
    return AppiumBy.accessibilityId(DRAG_PREFIX + pieceSuffix);
  }

  private By dropLocator(String pieceSuffix) {
    return AppiumBy.accessibilityId(DROP_PREFIX + pieceSuffix);
  }
}