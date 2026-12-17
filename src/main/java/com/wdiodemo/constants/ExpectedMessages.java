package com.wdiodemo.constants;

/** Expected UI text, validation messages, and alert strings from the test specification. */
public final class ExpectedMessages {

  public static final String HOME_SUBTITLE = "Demo app for the appium-boilerplate";

  public static final String INVALID_EMAIL_ERROR = "Please enter a valid email address";
  public static final String INVALID_PASSWORD_ERROR = "Please enter at least 8 characters";
  public static final String PASSWORD_MISMATCH_ERROR = "Please enter the same password";

  public static final String LOGIN_ALERT_TITLE = "Success";
  public static final String LOGIN_ALERT_MESSAGE = "You are logged in!";
  public static final String SIGNUP_ALERT_TITLE = "Signed Up!";
  public static final String SIGNUP_ALERT_MESSAGE = "You successfully signed up!";

  public static final String SWITCH_OFF_TEXT = "Click to turn the switch ON";
  public static final String SWITCH_ON_TEXT = "Click to turn the switch OFF";

  public static final String ACTIVE_BUTTON_ALERT_TITLE = "This button is";
  public static final String ACTIVE_BUTTON_ALERT_MESSAGE = "This button is active";

  public static final String HIDDEN_SWIPE_TEXT = "You found me!!!";

  public static final String PUZZLE_CONGRATS_TITLE = "Congratulations";
  public static final String PUZZLE_CONGRATS_MESSAGE =
      "You made it, click retry if you want to try it again.";

  public static final String WEBVIEW_EXPECTED_TITLE = "WebdriverIO";

  private ExpectedMessages() {}
}