package com.wdiodemo.screens;

import io.appium.java_client.AppiumBy;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

/** Screen object for the Forms screen ({@code ~Forms-screen}). */
public class FormsScreen extends BaseScreen {

  private static final By FORMS_SCREEN = AppiumBy.accessibilityId("Forms-screen");
  private static final By TEXT_INPUT = AppiumBy.accessibilityId("text-input");
  private static final By INPUT_TEXT_RESULT = AppiumBy.accessibilityId("input-text-result");
  private static final By SWITCH_CONTROL = AppiumBy.accessibilityId("switch");
  private static final By SWITCH_TEXT = AppiumBy.accessibilityId("switch-text");
  private static final By DROPDOWN = AppiumBy.accessibilityId("Dropdown");
  private static final By DROPDOWN_VALUE =
      By.xpath("//*[@content-desc='Dropdown']//android.widget.EditText");
  private static final By DROPDOWN_OPTIONS = By.className("android.widget.CheckedTextView");
  private static final By ACTIVE_BUTTON = AppiumBy.accessibilityId("button-Active");
  private static final By INACTIVE_BUTTON = AppiumBy.accessibilityId("button-Inactive");

  /** Returns {@code true} if the Forms screen is displayed. */
  public boolean isDisplayed() {
    return isDisplayed(FORMS_SCREEN);
  }

  /** Types text into the "Type something" input field. */
  public void enterText(String text) {
    type(TEXT_INPUT, text);
  }

  /** Returns the text displayed under "You have typed:". */
  public String getTypedTextResult() {
    return getText(INPUT_TEXT_RESULT);
  }

  /** Toggles the switch control. */
  public void toggleSwitch() {
    click(SWITCH_CONTROL);
  }

  /** Returns the helper text displayed below the switch. */
  public String getSwitchText() {
    return getText(SWITCH_TEXT);
  }

  /** Opens the dropdown picker dialog. */
  public void openDropdown() {
    click(DROPDOWN);
    waitVisible(DROPDOWN_OPTIONS);
  }

  /** Returns the list of visible option texts in the open dropdown picker. */
  public List<String> getDropdownOptions() {
    return driver.findElements(DROPDOWN_OPTIONS).stream().map(WebElement::getText).toList();
  }

  /** Selects an option from the open dropdown picker by its exact text. */
  public void selectDropdownOption(String optionText) {
    By optionLocator =
        AppiumBy.androidUIAutomator(String.format("new UiSelector().text(\"%s\")", optionText));
    click(optionLocator);
  }

  /** Returns the currently selected value shown in the dropdown field. */
  public String getSelectedDropdownValue() {
    return getText(DROPDOWN_VALUE);
  }

  /** Taps the Active button. */
  public void tapActiveButton() {
    click(ACTIVE_BUTTON);
  }

  /** Taps the Inactive button. */
  public void tapInactiveButton() {
    click(INACTIVE_BUTTON);
  }
}