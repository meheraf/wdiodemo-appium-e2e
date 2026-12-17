package com.wdiodemo.screens;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/** Screen object for the Data management screen ({@code ~DataManagement-screen}). */
public class DataManagementScreen extends BaseScreen {

  private static final By DATA_MANAGEMENT_SCREEN =
      AppiumBy.accessibilityId("DataManagement-screen");

  /** Returns {@code true} if the Data management screen is displayed. */
  public boolean isDisplayed() {
    return isDisplayed(DATA_MANAGEMENT_SCREEN);
  }
}