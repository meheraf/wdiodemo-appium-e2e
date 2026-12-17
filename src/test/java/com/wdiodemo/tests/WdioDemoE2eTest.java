package com.wdiodemo.tests;

import com.wdiodemo.config.ConfigManager;
import com.wdiodemo.config.TestDataReader;
import com.wdiodemo.constants.AppConstants;
import com.wdiodemo.constants.ExpectedMessages;
import com.wdiodemo.models.FormData;
import com.wdiodemo.models.SwipeData;
import com.wdiodemo.models.TestData;
import com.wdiodemo.steps.AppLifecycleSteps;
import com.wdiodemo.steps.DragSteps;
import com.wdiodemo.steps.FormsSteps;
import com.wdiodemo.steps.LoginSteps;
import com.wdiodemo.steps.NavigationSteps;
import com.wdiodemo.steps.SwipeSteps;
import io.appium.java_client.appmanagement.ApplicationState;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Set;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

/** End-to-end mobile UI automation suite for WebdriverIO Native Demo App v2.2.0. */
public class WdioDemoE2eTest extends BaseTest {

  private static final String HOME_SCREENSHOT_NAME = "home_screen_after_relaunch";

  private TestData testData;
  private NavigationSteps navigationSteps;
  private LoginSteps loginSteps;
  private FormsSteps formsSteps;
  private SwipeSteps swipeSteps;
  private DragSteps dragSteps;
  private AppLifecycleSteps lifecycleSteps;

  @BeforeClass(dependsOnMethods = "setUp")
  public void initSteps() {
    testData = TestDataReader.getData();
    navigationSteps = new NavigationSteps();
    loginSteps = new LoginSteps();
    formsSteps = new FormsSteps();
    swipeSteps = new SwipeSteps();
    dragSteps = new DragSteps();
    lifecycleSteps = new AppLifecycleSteps();
  }

  @Test(priority = 1, description = "Step 1: Verify Home screen and bottom tab bar")
  public void verifyHomeScreenLoaded() {
    navigationSteps.waitForHomeScreen();
    Assert.assertTrue(
        navigationSteps.isHomeScreenLoaded(), "Home screen logo or subtitle not displayed");
    Assert.assertTrue(
        navigationSteps.areBottomTabsVisible(AppConstants.BOTTOM_TAB_LABELS),
        "Not all bottom navigation tabs are visible");
  }

  @Test(priority = 2, description = "Steps 2-5: Verify Login and Sign up flows")
  public void verifyLoginAndSignUpFlows() {
    navigationSteps.openBottomTab("Login");
    Assert.assertTrue(loginSteps.isLoginScreenDisplayed(), "Login screen did not open");

    loginSteps.submitEmptyLogin();
    Assert.assertTrue(
        loginSteps.areLoginValidationErrorsDisplayed(),
        "Validation errors not shown for empty login");
    Assert.assertFalse(loginSteps.isAlertDisplayed(), "Alert should not appear on empty login");

    loginSteps.loginWith(testData.invalidCredentials());
    Assert.assertTrue(
        loginSteps.areLoginValidationErrorsDisplayed(),
        "Validation errors not shown for invalid credentials");
    Assert.assertFalse(loginSteps.isAlertDisplayed(), "Alert should not appear on invalid login");

    loginSteps.loginWith(testData.validLoginCredentials());
    Assert.assertEquals(loginSteps.getAlertTitle(), ExpectedMessages.LOGIN_ALERT_TITLE);
    Assert.assertEquals(loginSteps.getAlertMessage(), ExpectedMessages.LOGIN_ALERT_MESSAGE);
    loginSteps.acceptAlert();
    Assert.assertFalse(loginSteps.isAlertDisplayed(), "Login alert did not close");
    Assert.assertTrue(loginSteps.isLoginScreenDisplayed(), "User did not remain on Login screen");

    loginSteps.openSignUpSubTab();
    Assert.assertTrue(
        loginSteps.isConfirmPasswordVisible(), "Confirm password field did not appear");

    loginSteps.signUpWith(testData.mismatchedSignUpCredentials());
    Assert.assertTrue(
        loginSteps.isPasswordMismatchErrorDisplayed(), "Password mismatch error not displayed");
    Assert.assertFalse(
        loginSteps.isAlertDisplayed(), "Alert should not appear for mismatched passwords");

    loginSteps.updateConfirmPasswordAndSignUp(testData.validSignUpCredentials().confirmPassword());
    Assert.assertEquals(loginSteps.getAlertTitle(), ExpectedMessages.SIGNUP_ALERT_TITLE);
    Assert.assertEquals(loginSteps.getAlertMessage(), ExpectedMessages.SIGNUP_ALERT_MESSAGE);
    loginSteps.acceptAlert();
    Assert.assertFalse(loginSteps.isAlertDisplayed(), "Sign up alert did not close");
  }

  @Test(priority = 3, description = "Step 6: Verify software keyboard show and hide behavior")
  public void verifyKeyboardBehavior() {
    loginSteps.openKeyboardOnEmailField();
    try {
      Assert.assertTrue(loginSteps.isKeyboardShown(), "Software keyboard should be visible");
      Assert.assertTrue(
          loginSteps.waitForBottomTabBarToHide(),
          "Bottom tab bar should be hidden when keyboard is up");
    } finally {
      loginSteps.hideKeyboard();
    }
    Assert.assertFalse(loginSteps.isKeyboardShown(), "Software keyboard should be hidden");
    Assert.assertTrue(
        loginSteps.isBottomTabBarVisible(), "Bottom tab bar should reappear after hiding keyboard");
    Assert.assertTrue(loginSteps.isLoginScreenDisplayed(), "Login screen should still be visible");
  }

  @Test(priority = 4, description = "Steps 7-11: Verify Forms controls and background persistence")
  public void verifyFormsAndBackgroundPersistence() {
    FormData formData = testData.formData();

    navigationSteps.openBottomTab("Forms");
    Assert.assertTrue(formsSteps.isFormsScreenDisplayed(), "Forms screen did not open");

    Assert.assertEquals(formsSteps.typeAndGetResult(formData.inputText()), formData.inputText());

    Assert.assertEquals(formsSteps.getSwitchText(), ExpectedMessages.SWITCH_OFF_TEXT);
    Assert.assertEquals(formsSteps.toggleSwitchAndGetText(), ExpectedMessages.SWITCH_ON_TEXT);
    Assert.assertEquals(formsSteps.toggleSwitchAndGetText(), ExpectedMessages.SWITCH_OFF_TEXT);

    List<String> actualOptions = formsSteps.openDropdownAndGetOptions();
    Assert.assertEquals(actualOptions, formData.expectedDropdownOptions());
    String selectedValue = formsSteps.selectDropdownOption(formData.dropdownOptionToSelect());
    Assert.assertEquals(selectedValue, formData.dropdownOptionToSelect());

    formsSteps.tapActiveButton();
    Assert.assertTrue(
        formsSteps.isActiveAlertDisplayedWithAllButtons(),
        "Active alert or its buttons are missing");
    Assert.assertEquals(formsSteps.getAlertTitle(), ExpectedMessages.ACTIVE_BUTTON_ALERT_TITLE);
    Assert.assertEquals(formsSteps.getAlertMessage(), ExpectedMessages.ACTIVE_BUTTON_ALERT_MESSAGE);
    formsSteps.cancelAlert();
    Assert.assertFalse(formsSteps.isAlertDisplayed(), "Active alert did not close after Cancel");

    formsSteps.tapInactiveButton();
    Assert.assertFalse(formsSteps.isAlertDisplayed(), "Inactive button should not show an alert");

    lifecycleSteps.backgroundAndRestoreApp();
    Assert.assertTrue(
        formsSteps.isFormsScreenDisplayed(), "Forms screen should remain active after background");
    Assert.assertEquals(formsSteps.getTypedTextResult(), formData.inputText());
    Assert.assertEquals(formsSteps.getSwitchText(), ExpectedMessages.SWITCH_OFF_TEXT);
    Assert.assertEquals(formsSteps.getSelectedDropdownValue(), formData.dropdownOptionToSelect());
  }

  @Test(priority = 5, description = "Step 12: Verify Side Menu and Data management screen")
  public void verifySideMenuNavigation() {
    navigationSteps.openSideMenu();
    Assert.assertTrue(
        navigationSteps.isSideMenuDisplayedWithItems(AppConstants.SIDE_MENU_ITEMS),
        "Side menu or its expected items are not displayed");

    navigationSteps.selectSideMenuItem("Data");
    Assert.assertTrue(
        navigationSteps.isDataManagementScreenDisplayed(),
        "Data management screen did not open or side menu stayed open");
  }

  @Test(priority = 6, description = "Steps 13-14: Verify Swipe carousel and hidden element")
  public void verifySwipeScreen() {
    SwipeData swipeData = testData.swipeData();

    navigationSteps.openBottomTab("Swipe");
    Assert.assertTrue(swipeSteps.isSwipeScreenDisplayed(), "Swipe screen did not open");
    Assert.assertTrue(
        swipeSteps.isCardVisible(swipeData.firstCardTitle()), "First card should be visible");

    swipeSteps.swipeLeftToCard(swipeData.lastCardTitle(), swipeData.totalCards());
    Assert.assertTrue(
        swipeSteps.isCardVisible(swipeData.lastCardTitle()), "Last card should be visible");

    swipeSteps.swipeRightToCard(swipeData.firstCardTitle(), swipeData.totalCards());
    Assert.assertTrue(
        swipeSteps.isCardVisible(swipeData.firstCardTitle()),
        "First card should be visible after swiping back");

    swipeSteps.scrollDownToHiddenElement(swipeData.maxVerticalSwipes());
    Assert.assertTrue(
        swipeSteps.isHiddenElementRevealed(), "Hidden WebdriverIO logo or text not revealed");
  }

  @Test(priority = 7, description = "Steps 15-16: Verify Drag and Drop puzzle and Retry")
  public void verifyDragPuzzleAndRetry() {
    List<String> pieces = testData.puzzlePieces();

    navigationSteps.openBottomTab("Drag");
    Assert.assertTrue(dragSteps.solvePuzzle(pieces), "Not all puzzle pieces were dropped cleanly");
    Assert.assertTrue(dragSteps.isPuzzleCompleted(), "Congratulations message or Retry missing");

    dragSteps.retryPuzzle();
    Assert.assertTrue(dragSteps.isPuzzleReset(pieces), "Puzzle did not reset properly");
  }

  @Test(priority = 8, description = "Steps 17-18: Verify WebView context switching")
  public void verifyWebViewContextSwitch() {
    String expectedWebView =
        AppConstants.WEBVIEW_CONTEXT_PREFIX + ConfigManager.getString("app.package");

    navigationSteps.openBottomTab("Web");
    Set<String> contexts = navigationSteps.switchToWebViewAndGetContexts();
    Assert.assertTrue(contexts.contains(AppConstants.NATIVE_CONTEXT), "NATIVE_APP context missing");
    Assert.assertTrue(contexts.contains(expectedWebView), "WebView context missing");
    Assert.assertTrue(
        navigationSteps.getWebViewTitle().contains(ExpectedMessages.WEBVIEW_EXPECTED_TITLE),
        "WebView title does not contain WebdriverIO");

    String currentContext = navigationSteps.switchBackToNative();
    Assert.assertEquals(currentContext, AppConstants.NATIVE_CONTEXT);

    navigationSteps.openBottomTab("Home");
    Assert.assertTrue(navigationSteps.isHomeScreenLoaded(), "Home screen not displayed");
  }

  @Test(priority = 9, description = "Steps 19-20: Verify deep links, terminate/relaunch, screenshot")
  public void verifyDeepLinksAndAppLifecycle() {
    lifecycleSteps.openDeepLink(AppConstants.DEEP_LINK_LOGIN);
    Assert.assertTrue(loginSteps.isLoginScreenDisplayed(), "Deep link did not open Login screen");

    lifecycleSteps.openDeepLink(AppConstants.DEEP_LINK_SWIPE);
    Assert.assertTrue(swipeSteps.isSwipeScreenDisplayed(), "Deep link did not open Swipe screen");

    ApplicationState terminatedState = lifecycleSteps.terminateAndQueryState();
    Assert.assertEquals(terminatedState, ApplicationState.NOT_RUNNING);

    ApplicationState relaunchedState = lifecycleSteps.activateAndQueryState();
    Assert.assertEquals(relaunchedState, ApplicationState.RUNNING_IN_FOREGROUND);

    navigationSteps.waitForHomeScreen();
    Assert.assertTrue(
        navigationSteps.isHomeScreenLoaded(), "Home screen not displayed after relaunch");

    Path screenshotPath = lifecycleSteps.captureScreenshot(HOME_SCREENSHOT_NAME);
    Assert.assertTrue(Files.exists(screenshotPath), "Screenshot file was not created");
  }
}