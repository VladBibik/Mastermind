package dev.bibikvlad.mastermind.app.game;

import dev.bibikvlad.mastermind.game.MastermindConsoleGame;
import dev.bibikvlad.mastermind.game.data.GameData;
import dev.bibikvlad.mastermind.game.data.GameOutcome;

public class TimedGameRunner {
    private TimedGameRunner() {
        throw new AssertionError("TimedGameRunner cannot be instantiated");
    }

    public static GameData launch(MastermindConsoleGame game) {
        long gameStart = System.currentTimeMillis();

        GameOutcome gameOutcome = game.play();

        long gameFinish = System.currentTimeMillis();

        long gameDuration = gameFinish - gameStart;

        return new GameData(gameOutcome, gameDuration);
    }
}
