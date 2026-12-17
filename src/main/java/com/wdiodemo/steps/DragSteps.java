package com.wdiodemo.steps;

import com.wdiodemo.screens.DragScreen;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** High-level steps for solving and resetting the Drag puzzle. */
public class DragSteps {

  private static final Logger LOGGER = LoggerFactory.getLogger(DragSteps.class);

  private final DragScreen dragScreen = new DragScreen();

  /** Drags all puzzle pieces to their matching drop zones and verifies each disappears. */
  public boolean solvePuzzle(List<String> pieceSuffixes) {
    LOGGER.info("Solving {}-piece drag puzzle", pieceSuffixes.size());
    for (String suffix : pieceSuffixes) {
      dragScreen.dragPieceToDropZone(suffix);
      if (dragScreen.isPieceDisplayed(suffix)) {
        LOGGER.warn("Puzzle piece '{}' remained visible after drop", suffix);
        return false;
      }
    }
    return true;
  }

  /** Returns {@code true} if the puzzle completion message and Retry button are visible. */
  public boolean isPuzzleCompleted() {
    return dragScreen.isCongratulationsDisplayed() && dragScreen.isRetryButtonDisplayed();
  }

  /** Taps Retry to reset the puzzle. */
  public void retryPuzzle() {
    LOGGER.info("Resetting puzzle via Retry button");
    dragScreen.tapRetry();
  }

  /** Returns {@code true} if all puzzle pieces are visible again and congrats is hidden. */
  public boolean isPuzzleReset(List<String> pieceSuffixes) {
    boolean allPiecesVisible = pieceSuffixes.stream().allMatch(dragScreen::isPieceDisplayed);
    return allPiecesVisible && !dragScreen.isCongratulationsDisplayed();
  }
}