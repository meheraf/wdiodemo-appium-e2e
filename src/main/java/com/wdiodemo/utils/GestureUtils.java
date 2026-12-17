package com.wdiodemo.utils;

import com.wdiodemo.config.ConfigManager;
import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import java.util.List;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Pause;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

/** W3C Actions-based touch gesture utilities (swipes and drag-and-drop). */
public final class GestureUtils {

  private static final String FINGER_NAME = "finger";
  private static final double HORIZONTAL_START_RATIO = 0.80;
  private static final double HORIZONTAL_END_RATIO = 0.20;
  private static final double CAROUSEL_VERTICAL_RATIO = 0.70;
  private static final double VERTICAL_START_RATIO = 0.45;
  private static final double VERTICAL_END_RATIO = 0.10;
  private static final double CENTER_RATIO = 0.50;
  private static final int PAUSE_MS = 50;
  private static final int VERTICAL_FLING_DURATION_MS = 150;

  private GestureUtils() {}

  /** Swipes horizontally from right to left across the lower portion of the given element. */
  public static void swipeLeftOnElement(AndroidDriver driver, WebElement element) {
    Rectangle rect = element.getRect();
    int y = rect.getY() + (int) (rect.getHeight() * CAROUSEL_VERTICAL_RATIO);
    int startX = rect.getX() + (int) (rect.getWidth() * HORIZONTAL_START_RATIO);
    int endX = rect.getX() + (int) (rect.getWidth() * HORIZONTAL_END_RATIO);
    performSwipe(driver, startX, y, endX, y);
  }

  /** Swipes horizontally from left to right across the lower portion of the given element. */
  public static void swipeRightOnElement(AndroidDriver driver, WebElement element) {
    Rectangle rect = element.getRect();
    int y = rect.getY() + (int) (rect.getHeight() * CAROUSEL_VERTICAL_RATIO);
    int startX = rect.getX() + (int) (rect.getWidth() * HORIZONTAL_END_RATIO);
    int endX = rect.getX() + (int) (rect.getWidth() * HORIZONTAL_START_RATIO);
    performSwipe(driver, startX, y, endX, y);
  }

  /** Performs a fast upward fling from the upper viewport area to scroll down quickly. */
  public static void scrollDown(AndroidDriver driver) {
    Dimension size = driver.manage().window().getSize();
    int x = (int) (size.getWidth() * CENTER_RATIO);
    int startY = (int) (size.getHeight() * VERTICAL_START_RATIO);
    int endY = (int) (size.getHeight() * VERTICAL_END_RATIO);
    performSwipe(driver, x, startY, x, endY, VERTICAL_FLING_DURATION_MS);
  }

  /** Drags {@code source} element and drops it onto the center of {@code target} element. */
  public static void dragAndDrop(AndroidDriver driver, WebElement source, WebElement target) {
    Point sourceCenter = getCenter(source);
    Point targetCenter = getCenter(target);
    performSwipe(
        driver, sourceCenter.getX(), sourceCenter.getY(), targetCenter.getX(), targetCenter.getY());
  }

  private static Point getCenter(WebElement element) {
    Rectangle rect = element.getRect();
    return new Point(rect.getX() + (rect.getWidth() / 2), rect.getY() + (rect.getHeight() / 2));
  }

  private static void performSwipe(
      AndroidDriver driver, int startX, int startY, int endX, int endY) {
    performSwipe(driver, startX, startY, endX, endY, ConfigManager.getInt("gesture.duration.ms"));
  }

  private static void performSwipe(
      AndroidDriver driver, int startX, int startY, int endX, int endY, int durationMs) {
    PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, FINGER_NAME);
    Sequence sequence = new Sequence(finger, 1);

    sequence.addAction(
        finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
    sequence.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
    sequence.addAction(new Pause(finger, Duration.ofMillis(PAUSE_MS)));
    sequence.addAction(
        finger.createPointerMove(
            Duration.ofMillis(durationMs), PointerInput.Origin.viewport(), endX, endY));
    sequence.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

    driver.perform(List.of(sequence));
  }
}