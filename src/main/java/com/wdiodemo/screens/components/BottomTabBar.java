package com.wdiodemo.screens.components;

import com.wdiodemo.screens.BaseScreen;
import io.appium.java_client.AppiumBy;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

/** Reusable component representing the application's bottom navigation tab bar. */
public class BottomTabBar extends BaseScreen {

  /** Opens a bottom tab by its label (e.g., "Home", "Web", "Login", "Forms"). */
  public void openTab(String tabLabel) {
    click(tabLocator(tabLabel));
  }

  /** Returns {@code true} if all specified tab labels are currently displayed. */
  public boolean areTabsDisplayed(List<String> tabLabels) {
    for (String label : tabLabels) {
      if (!isDisplayed(tabLocator(label))) {
        logger.warn("Bottom tab not visible: {}", label);
        return false;
      }
    }
    return true;
  }

  /** Returns {@code true} if the specified tab is currently visible. */
  public boolean isTabDisplayed(String tabLabel) {
    return isDisplayed(tabLocator(tabLabel));
  }

  private By tabLocator(String tabLabel) {
    return AppiumBy.androidUIAutomator(
        String.format("new UiSelector().text(\"%s\")", tabLabel));
  }

  /** Waits until the specified tab is no longer visible (e.g., when the keyboard opens). */
  public boolean waitUntilHidden(String tabLabel) {
    try {
      waitInvisible(tabLocator(tabLabel));
      return true;
    } catch (TimeoutException e) {
      return false;
    }
  }
}