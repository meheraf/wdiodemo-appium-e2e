package com.wdiodemo.screens.components;

import com.wdiodemo.screens.BaseScreen;
import io.appium.java_client.AppiumBy;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/** Reusable component representing a native Android {@code AlertDialog}. */
public class NativeAlert extends BaseScreen {

  private static final Duration AUTOFILL_WAIT = Duration.ofSeconds(2);
  private static final By ALERT_PANEL =
      AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*:id/parentPanel\")");
  private static final By ALERT_TEXT_VIEWS =
      By.xpath("//*[contains(@resource-id, 'parentPanel')]//android.widget.TextView");
  private static final By POSITIVE_BUTTON =
      AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*:id/button1\")");
  private static final By NEGATIVE_BUTTON =
      AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*:id/button2\")");
  private static final By NEUTRAL_BUTTON =
      AppiumBy.androidUIAutomator("new UiSelector().resourceIdMatches(\".*:id/button3\")");
  private static final By AUTOFILL_DISMISS_BUTTON =
      AppiumBy.androidUIAutomator(
          "new UiSelector().textMatches(\"(?i)(never|not now|no thanks)\")");

  /** Returns {@code true} if a native alert is currently displayed. */
  public boolean isDisplayed() {
    return isDisplayed(ALERT_PANEL);
  }

  /** Returns the alert title text. */
  public String getTitle() {
    waitVisible(ALERT_PANEL);
    List<WebElement> texts = driver.findElements(ALERT_TEXT_VIEWS);
    return texts.isEmpty() ? "" : texts.get(0).getText();
  }

  /** Returns the alert body message text. */
  public String getMessage() {
    waitVisible(ALERT_PANEL);
    List<WebElement> texts = driver.findElements(ALERT_TEXT_VIEWS);
    return texts.size() > 1 ? texts.get(1).getText() : "";
  }

  /** Returns {@code true} if all three standard dialog buttons are visible. */
  public boolean areAllThreeButtonsDisplayed() {
    return isDisplayed(POSITIVE_BUTTON)
        && isDisplayed(NEGATIVE_BUTTON)
        && isDisplayed(NEUTRAL_BUTTON);
  }

  /** Taps the positive ("OK") button and waits for the alert to close. */
  public void accept() {
    click(POSITIVE_BUTTON);
    waitInvisible(ALERT_PANEL);
  }

  /** Taps the negative ("Cancel") button and waits for the alert to close. */
  public void dismiss() {
    click(NEGATIVE_BUTTON);
    waitInvisible(ALERT_PANEL);
  }

  /** Dismisses the Android/Google Password Manager autofill prompt if it appears. */
  public void dismissSavePasswordIfPresent() {
    driver.setSetting("enableMultiWindows", true);
    try {
      WebElement button =
          new WebDriverWait(driver, AUTOFILL_WAIT)
              .until(ExpectedConditions.elementToBeClickable(AUTOFILL_DISMISS_BUTTON));
      logger.info("Dismissing Save password autofill prompt");
      button.click();
    } catch (TimeoutException ignored) {
      // No autofill prompt appeared.
    } finally {
      driver.setSetting("enableMultiWindows", false);
    }
  }
}