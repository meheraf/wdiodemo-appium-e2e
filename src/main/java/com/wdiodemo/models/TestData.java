package com.wdiodemo.models;

import java.util.List;

/** Root immutable model mapped from {@code testdata.json}. */
public record TestData(
    Credentials invalidCredentials,
    Credentials validLoginCredentials,
    Credentials mismatchedSignUpCredentials,
    Credentials validSignUpCredentials,
    FormData formData,
    SwipeData swipeData,
    List<String> puzzlePieces) {}