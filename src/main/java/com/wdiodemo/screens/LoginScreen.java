package com.wdiodemo.screens;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;

/** Screen object for the Login and Sign up screen ({@code ~Login-screen}). */
public class LoginScreen extends BaseScreen {

  private static final By LOGIN_SCREEN = AppiumBy.accessibilityId("Login-screen");
  private static final By LOGIN_SUB_TAB = AppiumBy.accessibilityId("button-login-container");
  private static final By SIGNUP_SUB_TAB = AppiumBy.accessibilityId("button-sign-up-container");
  private static final By EMAIL_INPUT = AppiumBy.accessibilityId("input-email");
  private static final By PASSWORD_INPUT = AppiumBy.accessibilityId("input-password");
  private static final By CONFIRM_PASSWORD_INPUT =
      AppiumBy.accessibilityId("input-repeat-password");
  private static final By LOGIN_BUTTON = AppiumBy.accessibilityId("button-LOGIN");
  private static final By SIGNUP_BUTTON = AppiumBy.accessibilityId("button-SIGN UP");

  /** Returns {@code true} if the Login screen is displayed. */
  public boolean isDisplayed() {
    return isDisplayed(LOGIN_SCREEN);
  }

  /** Switches to the Login sub-tab. */
  public void selectLoginSubTab() {
    click(LOGIN_SUB_TAB);
  }

  /** Switches to the Sign up sub-tab. */
  public void selectSignUpSubTab() {
    click(SIGNUP_SUB_TAB);
  }

  /** Returns {@code true} if the Confirm password input field is visible. */
  public boolean isConfirmPasswordDisplayed() {
    return isDisplayed(CONFIRM_PASSWORD_INPUT);
  }

  /** Types the given email into the email field. */
  public void enterEmail(String email) {
    type(EMAIL_INPUT, email);
  }

  /** Types the given password into the password field. */
  public void enterPassword(String password) {
    type(PASSWORD_INPUT, password);
  }

  /** Types the given confirmation password into the confirm password field. */
  public void enterConfirmPassword(String confirmPassword) {
    type(CONFIRM_PASSWORD_INPUT, confirmPassword);
  }

  /** Taps the LOGIN button. */
  public void tapLogin() {
    click(LOGIN_BUTTON);
  }

  /** Taps the SIGN UP button. */
  public void tapSignUp() {
    click(SIGNUP_BUTTON);
  }

  /** Taps the email field to focus it and open the software keyboard. */
  public void focusEmailField() {
    click(EMAIL_INPUT);
  }

  /** Returns {@code true} if the software keyboard is currently shown. */
  public boolean isKeyboardShown() {
    return driver.isKeyboardShown();
  }

  /** Hides the software keyboard if it is currently displayed. */
  public void hideKeyboard() {
    if (driver.isKeyboardShown()) {
      driver.hideKeyboard();
    }
  }

  /** Returns {@code true} if a validation message with the exact {@code text} is visible. */
  public boolean isValidationMessageDisplayed(String text) {
    By locator =
        AppiumBy.androidUIAutomator(String.format("new UiSelector().text(\"%s\")", text));
    return isDisplayed(locator);
  }
}