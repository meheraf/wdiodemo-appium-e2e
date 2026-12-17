package com.wdiodemo.steps;

import com.wdiodemo.screens.FormsScreen;
import com.wdiodemo.screens.components.NativeAlert;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** High-level steps for Forms screen interactions. */
public class FormsSteps {

  private static final Logger LOGGER = LoggerFactory.getLogger(FormsSteps.class);

  private final FormsScreen formsScreen = new FormsScreen();
  private final NativeAlert nativeAlert = new NativeAlert();

  /** Dismisses any system autofill prompt and returns {@code true} if the Forms screen is displayed. */
  public boolean isFormsScreenDisplayed() {
    nativeAlert.dismissSavePasswordIfPresent();
    return formsScreen.isDisplayed();
  }

  /** Types text into the input field and returns the mirrored result text. */
  public String typeAndGetResult(String text) {
    LOGGER.info("Typing '{}' into Forms text input", text);
    formsScreen.enterText(text);
    return formsScreen.getTypedTextResult();
  }

  /** Returns the mirrored result text currently displayed on Forms. */
  public String getTypedTextResult() {
    return formsScreen.getTypedTextResult();
  }

  /** Returns the current switch helper text. */
  public String getSwitchText() {
    return formsScreen.getSwitchText();
  }

  /** Toggles the switch and returns the updated helper text. */
  public String toggleSwitchAndGetText() {
    LOGGER.info("Toggling Forms switch");
    formsScreen.toggleSwitch();
    return formsScreen.getSwitchText();
  }

  /** Opens the dropdown and returns all visible option labels. */
  public List<String> openDropdownAndGetOptions() {
    LOGGER.info("Opening Forms dropdown");
    formsScreen.openDropdown();
    return formsScreen.getDropdownOptions();
  }

  /** Selects an option from the open dropdown and returns the displayed value. */
  public String selectDropdownOption(String optionText) {
    LOGGER.info("Selecting dropdown option: {}", optionText);
    formsScreen.selectDropdownOption(optionText);
    return formsScreen.getSelectedDropdownValue();
  }

  /** Returns the currently selected dropdown value. */
  public String getSelectedDropdownValue() {
    return formsScreen.getSelectedDropdownValue();
  }

  /** Taps the Active button. */
  public void tapActiveButton() {
    LOGGER.info("Tapping Active button");
    formsScreen.tapActiveButton();
  }

  /** Taps the Inactive button. */
  public void tapInactiveButton() {
    LOGGER.info("Tapping Inactive button");
    formsScreen.tapInactiveButton();
  }

  /** Returns {@code true} if the Active alert is visible with all three buttons. */
  public boolean isActiveAlertDisplayedWithAllButtons() {
    return nativeAlert.isDisplayed() && nativeAlert.areAllThreeButtonsDisplayed();
  }

  /** Returns the active alert title. */
  public String getAlertTitle() {
    return nativeAlert.getTitle();
  }

  /** Returns the active alert message. */
  public String getAlertMessage() {
    return nativeAlert.getMessage();
  }

  /** Closes the alert using the Cancel button. */
  public void cancelAlert() {
    nativeAlert.dismiss();
  }

  /** Returns {@code true} if any native alert is currently displayed. */
  public boolean isAlertDisplayed() {
    return nativeAlert.isDisplayed();
  }
}