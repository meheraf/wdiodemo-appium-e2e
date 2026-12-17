package com.wdiodemo.models;

/** Immutable model representing login or sign-up credentials. */
public record Credentials(String email, String password, String confirmPassword) {}