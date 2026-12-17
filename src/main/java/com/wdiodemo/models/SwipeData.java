package com.wdiodemo.models;

/** Immutable model representing Swipe screen carousel expectations and scroll limits. */
public record SwipeData(
    String firstCardTitle, String lastCardTitle, int totalCards, int maxVerticalSwipes) {}