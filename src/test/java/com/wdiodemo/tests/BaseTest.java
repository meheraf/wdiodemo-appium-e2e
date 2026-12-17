package com.wdiodemo.tests;

import com.wdiodemo.driver.DriverManager;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

/** Base test class managing the Appium driver lifecycle for each test class. */
public abstract class BaseTest {

  @BeforeClass(alwaysRun = true)
  public void setUp() {
    DriverManager.initDriver();
  }

  @AfterClass(alwaysRun = true)
  public void tearDown() {
    DriverManager.quitDriver();
  }
}