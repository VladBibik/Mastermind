package dev.bibikvlad.mastermind.app.game;

import dev.bibikvlad.mastermind.game.MastermindConsoleGame;
import dev.bibikvlad.mastermind.game.data.GameData;
import dev.bibikvlad.mastermind.game.data.GameOutcome;
import dev.bibikvlad.mastermind.game.data.GameResult;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TimedGameRunnerTest {
    private static final int TURNS_PLAYED = 7;

    @Mock
    private MastermindConsoleGame game;

    private GameOutcome expectedOutcome;

    @BeforeEach
    void setUp() {
        expectedOutcome = new GameOutcome(TURNS_PLAYED, GameResult.WIN);
        when(game.play()).thenReturn(new GameOutcome(TURNS_PLAYED, GameResult.WIN));
    }

    @Test
    @DisplayName("Launch should return GameData with the correct outcome")
    void launchShouldReturnGameDataWithCorrectOutcome() {
        GameData gameData = TimedGameRunner.launch(game);

        assertEquals(expectedOutcome, gameData.gameOutcome());
    }

    @Test
    @DisplayName("Launch should return a non-negative game duration")
    void launchShouldReturnNonNegativeGameDuration() {
        GameData gameData = TimedGameRunner.launch(game);

        assertTrue(gameData.gameDuration() >= 0);
    }

    @Test
    @DisplayName("Launch should call game play once")
    void launchShouldCallGamePlayOnce() {
        TimedGameRunner.launch(game);

        verify(game, times(1)).play();
    }
}
