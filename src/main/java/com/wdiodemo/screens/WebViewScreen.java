package com.wdiodemo.screens;

/** Screen object for interacting with the WebView page inside the WebView context. */
public class WebViewScreen extends BaseScreen {

  /** Returns the current document title in the active WebView context. */
  public String getPageTitle() {
    return driver.getTitle();
  }
}