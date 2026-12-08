package dev.bibikvlad.mastermind.app.game;

import dev.bibikvlad.mastermind.game.MastermindConsoleGame;
import dev.bibikvlad.mastermind.game.data.GameOutcome;
import dev.bibikvlad.mastermind.game.data.GameResult;
import org.junit.jupiter.api.BeforeEach;
import org.mockito.Mock;

import static org.mockito.Mockito.when;

public class TimedGameRunnerTest {
    private static final int TURNS_PLAYED = 7;

    @Mock
    private MastermindConsoleGame game;

    @BeforeEach
    void setUp() {
        when(game.play()).thenReturn(new GameOutcome(TURNS_PLAYED, GameResult.WIN));
    }
}
