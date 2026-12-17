package com.wdiodemo.steps;

import com.wdiodemo.driver.DriverManager;
import com.wdiodemo.screens.DataManagementScreen;
import com.wdiodemo.screens.HomeScreen;
import com.wdiodemo.screens.WebViewScreen;
import com.wdiodemo.screens.components.BottomTabBar;
import com.wdiodemo.screens.components.SideMenuPanel;
import com.wdiodemo.utils.ContextUtils;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** High-level navigation and context-switching steps. */
public class NavigationSteps {

  private static final Logger LOGGER = LoggerFactory.getLogger(NavigationSteps.class);

  private final HomeScreen homeScreen = new HomeScreen();
  private final BottomTabBar bottomTabBar = new BottomTabBar();
  private final SideMenuPanel sideMenuPanel = new SideMenuPanel();
  private final DataManagementScreen dataManagementScreen = new DataManagementScreen();
  private final WebViewScreen webViewScreen = new WebViewScreen();

  /** Waits for the Home screen to finish loading. */
  public void waitForHomeScreen() {
    LOGGER.info("Waiting for Home screen to load");
    homeScreen.waitForLoad();
  }

  /** Returns {@code true} if the Home screen, logo, and subtitle are all visible. */
  public boolean isHomeScreenLoaded() {
    return homeScreen.isDisplayed()
        && homeScreen.isLogoDisplayed()
        && homeScreen.isSubtitleDisplayed();
  }

  /** Returns {@code true} if all expected bottom navigation tabs are visible. */
  public boolean areBottomTabsVisible(List<String> expectedTabs) {
    return bottomTabBar.areTabsDisplayed(expectedTabs);
  }

  /** Opens a tab from the bottom navigation bar. */
  public void openBottomTab(String tabLabel) {
    LOGGER.info("Opening bottom tab: {}", tabLabel);
    bottomTabBar.openTab(tabLabel);
  }

  /** Opens the side menu panel via the Menu tab. */
  public void openSideMenu() {
    openBottomTab("Menu");
  }

  /** Returns {@code true} if the side menu header and all expected items are displayed. */
  public boolean isSideMenuDisplayedWithItems(List<String> expectedItems) {
    return sideMenuPanel.isDisplayed() && sideMenuPanel.areItemsDisplayed(expectedItems);
  }

  /** Selects an item from the side menu panel. */
  public void selectSideMenuItem(String itemText) {
    LOGGER.info("Selecting side menu item: {}", itemText);
    sideMenuPanel.selectItem(itemText);
  }

  /** Returns {@code true} if the side menu is closed and Data management screen is visible. */
  public boolean isDataManagementScreenDisplayed() {
    return !sideMenuPanel.isDisplayed() && dataManagementScreen.isDisplayed();
  }

  /** Switches Appium context to WebView and returns all available context handles. */
  public Set<String> switchToWebViewAndGetContexts() {
    ContextUtils.switchToWebView(DriverManager.getDriver());
    return ContextUtils.getAvailableContexts(DriverManager.getDriver());
  }

  /** Returns the current WebView page title. */
  public String getWebViewTitle() {
    return webViewScreen.getPageTitle();
  }

  /** Switches Appium context back to {@code NATIVE_APP} and returns the active context name. */
  public String switchBackToNative() {
    return ContextUtils.switchToNative(DriverManager.getDriver());
  }
}