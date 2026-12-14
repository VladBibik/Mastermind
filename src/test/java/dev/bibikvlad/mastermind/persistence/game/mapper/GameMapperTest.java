package dev.bibikvlad.mastermind.persistence.game.mapper;

import dev.bibikvlad.mastermind.game.data.GameResult;
import dev.bibikvlad.mastermind.model.game.Game;
import dev.bibikvlad.mastermind.persistence.sqlite.SQLiteTimestampParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class GameMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getLong("game_id")).thenReturn(7L);
        when(resultSet.getLong("player_id")).thenReturn(77L);
        when(resultSet.getInt("number_of_turns")).thenReturn(7);
        when(resultSet.getString("result")).thenReturn(GameResult.WIN.name());
        when(resultSet.getLong("duration_milliseconds")).thenReturn(777_777_777L);
        when(resultSet.getString("started_at")).thenReturn("2026-02-03 21:08:39");
    }

    @Test
    @DisplayName("Returns a Game instance")
    void mapReturnsGameEntry() throws SQLException {
        assertInstanceOf(Game.class, GameMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to Game correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        Game result = GameMapper.map(resultSet);

        assertEquals(7L, result.gameId());
        assertEquals(77L, result.playerId());
        assertEquals(7, result.gameData().gameOutcome().turnsPlayed());
        assertEquals(GameResult.WIN, result.gameData().gameOutcome().result());
        assertEquals(777_777_777L, result.gameData().gameDuration());
        assertEquals(SQLiteTimestampParser.parse("2026-02-03 21:08:39"), result.startedAt());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        GameMapper.map(resultSet);

        verify(resultSet).getLong("game_id");
        verify(resultSet).getLong("player_id");
        verify(resultSet).getInt("number_of_turns");
        verify(resultSet).getString("result");
        verify(resultSet).getLong("duration_milliseconds");
        verify(resultSet).getString("started_at");
    }
}
