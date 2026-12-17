package com.wdiodemo.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/** Loads and exposes typed configuration values from {@code config.properties}. */
public final class ConfigManager {

  private static final String CONFIG_FILE = "config.properties";
  private static final Properties PROPERTIES = loadProperties();

  private ConfigManager() {}

  private static Properties loadProperties() {
    Properties props = new Properties();
    try (InputStream input =
        ConfigManager.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
      if (input == null) {
        throw new IllegalStateException("Configuration file not found: " + CONFIG_FILE);
      }
      props.load(input);
      return props;
    } catch (IOException e) {
      throw new IllegalStateException("Failed to load configuration file: " + CONFIG_FILE, e);
    }
  }

  /** Returns the string value for {@code key}, allowing system property overrides. */
  public static String getString(String key) {
    String systemOverride = System.getProperty(key);
    if (systemOverride != null && !systemOverride.isBlank()) {
      return systemOverride.trim();
    }
    String value = PROPERTIES.getProperty(key);
    if (value == null) {
      throw new IllegalArgumentException("Missing required config key: " + key);
    }
    return value.trim();
  }

  /** Returns the integer value for {@code key}. */
  public static int getInt(String key) {
    return Integer.parseInt(getString(key));
  }
}