package com.wdiodemo.constants;

import java.util.List;

/** Application-level constants for contexts, deep links, and navigation labels. */
public final class AppConstants {

  public static final String NATIVE_CONTEXT = "NATIVE_APP";
  public static final String WEBVIEW_CONTEXT_PREFIX = "WEBVIEW_";

  public static final String DEEP_LINK_LOGIN = "wdio://login";
  public static final String DEEP_LINK_SWIPE = "wdio://swipe";

  public static final List<String> BOTTOM_TAB_LABELS =
      List.of("Home", "Web", "Login", "Forms", "Swipe", "Drag", "Menu");

  public static final List<String> SIDE_MENU_ITEMS =
      List.of("Home", "Webview", "Login", "Forms", "Swipe", "Drag", "Permissions", "Data");

  private AppConstants() {}
}