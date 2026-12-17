package com.wdiodemo.screens.components;

import com.wdiodemo.screens.BaseScreen;
import io.appium.java_client.AppiumBy;
import java.util.List;
import org.openqa.selenium.By;

/** Reusable component representing the slide-in side menu panel. */
public class SideMenuPanel extends BaseScreen {

  private static final By MENU_UNIQUE_ITEM =
      AppiumBy.androidUIAutomator("new UiSelector().text(\"Permissions\")");

  /** Returns {@code true} if the side menu panel is displayed. */
  public boolean isDisplayed() {
    return isDisplayed(MENU_UNIQUE_ITEM);
  }

  /** Returns {@code true} if all expected side menu items are visible. */
  public boolean areItemsDisplayed(List<String> items) {
    return items.stream().allMatch(item -> isDisplayed(itemLocator(item)));
  }

  /** Selects an item from the side menu by its visible text. */
  public void selectItem(String itemText) {
    click(itemLocator(itemText));
  }

  private By itemLocator(String itemText) {
    return AppiumBy.androidUIAutomator(
        String.format("new UiSelector().text(\"%s\")", itemText));
  }
}