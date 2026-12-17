package com.wdiodemo.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.wdiodemo.models.TestData;
import java.io.IOException;
import java.io.InputStream;

/** Loads immutable test data from {@code testdata.json}. */
public final class TestDataReader {

  private static final String TEST_DATA_FILE = "testdata.json";
  private static final TestData TEST_DATA = loadTestData();

  private TestDataReader() {}

  private static TestData loadTestData() {
    ObjectMapper mapper = new ObjectMapper();
    try (InputStream input =
        TestDataReader.class.getClassLoader().getResourceAsStream(TEST_DATA_FILE)) {
      if (input == null) {
        throw new IllegalStateException("Test data file not found: " + TEST_DATA_FILE);
      }
      return mapper.readValue(input, TestData.class);
    } catch (IOException e) {
      throw new IllegalStateException("Failed to parse test data file: " + TEST_DATA_FILE, e);
    }
  }

  /** Returns the loaded {@link TestData} instance. */
  public static TestData getData() {
    return TEST_DATA;
  }
}