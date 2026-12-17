package com.wdiodemo.models;

import java.util.List;

/** Immutable model representing Forms screen test inputs and expected options. */
public record FormData(
    String inputText, String dropdownOptionToSelect, List<String> expectedDropdownOptions) {}