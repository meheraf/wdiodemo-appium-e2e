package com.wdiodemo.steps;

import com.wdiodemo.constants.ExpectedMessages;
import com.wdiodemo.models.Credentials;
import com.wdiodemo.screens.LoginScreen;
import com.wdiodemo.screens.components.BottomTabBar;
import com.wdiodemo.screens.components.NativeAlert;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** High-level steps for Login, Sign up, validation, and keyboard behavior. */
public class LoginSteps {

  private static final Logger LOGGER = LoggerFactory.getLogger(LoginSteps.class);
  private static final String HOME_TAB_LABEL = "Home";

  private final LoginScreen loginScreen = new LoginScreen();
  private final NativeAlert nativeAlert = new NativeAlert();
  private final BottomTabBar bottomTabBar = new BottomTabBar();

  /** Returns {@code true} if the Login screen is displayed. */
  public boolean isLoginScreenDisplayed() {
    return loginScreen.isDisplayed();
  }

  /** Taps LOGIN without entering credentials. */
  public void submitEmptyLogin() {
    LOGGER.info("Submitting empty login form");
    loginScreen.tapLogin();
  }

  /** Enters email and password and taps LOGIN. */
  public void loginWith(Credentials credentials) {
    LOGGER.info("Submitting login form for {}", credentials.email());
    loginScreen.enterEmail(credentials.email());
    loginScreen.enterPassword(credentials.password());
    loginScreen.tapLogin();
  }

  /** Switches to the Sign up sub-tab. */
  public void openSignUpSubTab() {
    LOGGER.info("Switching to Sign up sub-tab");
    loginScreen.selectSignUpSubTab();
  }

  /** Returns {@code true} if the Confirm password field is visible. */
  public boolean isConfirmPasswordVisible() {
    return loginScreen.isConfirmPasswordDisplayed();
  }

  /** Fills all Sign up fields and taps SIGN UP. */
  public void signUpWith(Credentials credentials) {
    LOGGER.info("Submitting sign up form for {}", credentials.email());
    loginScreen.enterEmail(credentials.email());
    loginScreen.enterPassword(credentials.password());
    loginScreen.enterConfirmPassword(credentials.confirmPassword());
    loginScreen.tapSignUp();
  }

  /** Updates only the confirm password field and taps SIGN UP. */
  public void updateConfirmPasswordAndSignUp(String confirmPassword) {
    LOGGER.info("Updating confirm password and resubmitting sign up");
    loginScreen.enterConfirmPassword(confirmPassword);
    loginScreen.tapSignUp();
  }

  /** Returns {@code true} if both email and password validation errors are displayed. */
  public boolean areLoginValidationErrorsDisplayed() {
    return loginScreen.isValidationMessageDisplayed(ExpectedMessages.INVALID_EMAIL_ERROR)
        && loginScreen.isValidationMessageDisplayed(ExpectedMessages.INVALID_PASSWORD_ERROR);
  }

  /** Returns {@code true} if the password mismatch validation error is displayed. */
  public boolean isPasswordMismatchErrorDisplayed() {
    return loginScreen.isValidationMessageDisplayed(ExpectedMessages.PASSWORD_MISMATCH_ERROR);
  }

  /** Returns {@code true} if a native alert is currently displayed. */
  public boolean isAlertDisplayed() {
    return nativeAlert.isDisplayed();
  }

  /** Returns the current native alert title. */
  public String getAlertTitle() {
    return nativeAlert.getTitle();
  }

  /** Returns the current native alert message. */
  public String getAlertMessage() {
    return nativeAlert.getMessage();
  }

  /** Accepts the native alert by tapping OK and dismisses any autofill save prompt. */
  public void acceptAlert() {
    nativeAlert.accept();
    nativeAlert.dismissSavePasswordIfPresent();
  }

  /** Focuses the email input to trigger the software keyboard. */
  public void openKeyboardOnEmailField() {
    LOGGER.info("Focusing email field to open keyboard");
    loginScreen.focusEmailField();
  }

  /** Hides the software keyboard. */
  public void hideKeyboard() {
    LOGGER.info("Hiding software keyboard");
    loginScreen.hideKeyboard();
  }

  /** Returns {@code true} if the software keyboard is currently shown. */
  public boolean isKeyboardShown() {
    return loginScreen.isKeyboardShown();
  }

  /** Returns {@code true} if the bottom tab bar is currently visible. */
  public boolean isBottomTabBarVisible() {
    return bottomTabBar.isTabDisplayed(HOME_TAB_LABEL);
  }

  /** Waits for the bottom tab bar to become hidden and returns {@code true} if hidden. */
  public boolean waitForBottomTabBarToHide() {
    return bottomTabBar.waitUntilHidden(HOME_TAB_LABEL);
  }

}