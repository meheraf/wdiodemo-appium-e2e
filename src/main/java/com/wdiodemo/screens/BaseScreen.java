package com.wdiodemo.screens;

import com.wdiodemo.config.ConfigManager;
import com.wdiodemo.driver.DriverManager;
import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Base class for all mobile screens and UI components, providing explicit wait helpers. */
public abstract class BaseScreen {

  protected final Logger logger = LoggerFactory.getLogger(getClass());
  protected final AndroidDriver driver;
  protected final WebDriverWait wait;
  private final int shortWaitSeconds;

  protected BaseScreen() {
    this.driver = DriverManager.getDriver();
    int explicitWaitSeconds = ConfigManager.getInt("wait.explicit.seconds");
    this.shortWaitSeconds = ConfigManager.getInt("wait.short.seconds");
    this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWaitSeconds));
  }

  protected WebElement waitVisible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected WebElement waitClickable(By locator) {
    return wait.until(ExpectedConditions.elementToBeClickable(locator));
  }

  protected void waitInvisible(By locator) {
    wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
  }

  protected void click(By locator) {
    logger.debug("Clicking element: {}", locator);
    waitClickable(locator).click();
  }

  protected void type(By locator, String text) {
    logger.debug("Typing into element: {}", locator);
    WebElement element = waitVisible(locator);
    element.clear();
    element.sendKeys(text);
  }

  protected String getText(By locator) {
    return waitVisible(locator).getText();
  }

  protected boolean isDisplayed(By locator) {
    return isDisplayed(locator, shortWaitSeconds);
  }

  protected boolean isDisplayed(By locator, int timeoutSeconds) {
    try {
      new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds))
          .until(ExpectedConditions.visibilityOfElementLocated(locator));
      return true;
    } catch (TimeoutException e) {
      return false;
    }
  }
}