package com.wdiodemo.steps;

import com.wdiodemo.screens.SwipeScreen;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** High-level steps for Swipe screen carousel and vertical scrolling. */
public class SwipeSteps {

  private static final Logger LOGGER = LoggerFactory.getLogger(SwipeSteps.class);

  private final SwipeScreen swipeScreen = new SwipeScreen();

  /** Returns {@code true} if the Swipe screen is displayed. */
  public boolean isSwipeScreenDisplayed() {
    return swipeScreen.isDisplayed();
  }

  /** Returns {@code true} if the specified card title is visible. */
  public boolean isCardVisible(String cardTitle) {
    return swipeScreen.isCardTitleDisplayed(cardTitle);
  }

  /** Swipes left across the carousel until the target card title is visible. */
  public void swipeLeftToCard(String targetTitle, int maxSwipes) {
    LOGGER.info("Swiping carousel left toward '{}'", targetTitle);
    for (int i = 0; i < maxSwipes && !swipeScreen.isCardTitleDisplayed(targetTitle); i++) {
      swipeScreen.swipeCarouselLeft();
    }
  }

  /** Swipes right across the carousel until the target card title is visible. */
  public void swipeRightToCard(String targetTitle, int maxSwipes) {
    LOGGER.info("Swiping carousel right toward '{}'", targetTitle);
    for (int i = 0; i < maxSwipes && !swipeScreen.isCardTitleDisplayed(targetTitle); i++) {
      swipeScreen.swipeCarouselRight();
    }
  }

  /** Scrolls vertically down until the hidden WebdriverIO logo is revealed. */
  public void scrollDownToHiddenElement(int maxSwipes) {
    LOGGER.info("Scrolling down to hidden element (max {} swipes)", maxSwipes);
    swipeScreen.scrollDownToHiddenElement(maxSwipes);
  }

  /** Returns {@code true} if both the hidden logo and hidden text are visible. */
  public boolean isHiddenElementRevealed() {
    return swipeScreen.isHiddenLogoDisplayed() && swipeScreen.isHiddenTextDisplayed();
  }
}