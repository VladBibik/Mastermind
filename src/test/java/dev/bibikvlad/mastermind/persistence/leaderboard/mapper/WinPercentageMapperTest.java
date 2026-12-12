package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.WinPercentageLeaderboardEntry;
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
public class WinPercentageMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getString("player_name")).thenReturn("PLAYER_NAME");
        when(resultSet.getDouble("win_percentage")).thenReturn(77.7);
        when(resultSet.getLong("games_played")).thenReturn(777L);
    }

    @Test
    @DisplayName("Returns a WinPercentageLeaderboardEntry instance")
    void mapReturnsWinPercentageLeaderboardEntry() throws SQLException {
        assertInstanceOf(WinPercentageLeaderboardEntry.class, WinPercentageMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to WinPercentageLeaderboardEntry correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        WinPercentageLeaderboardEntry result = WinPercentageMapper.map(resultSet);

        assertEquals("PLAYER_NAME", result.playerName());
        assertEquals(77.7, result.winPercentage());
        assertEquals(777L, result.gamesPlayed());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        WinPercentageMapper.map(resultSet);

        verify(resultSet).getString("player_name");
        verify(resultSet).getDouble("win_percentage");
        verify(resultSet).getLong("games_played");
    }
}
