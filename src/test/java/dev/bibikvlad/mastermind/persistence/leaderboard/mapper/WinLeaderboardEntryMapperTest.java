package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.WinsLeaderboardEntry;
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
public class WinLeaderboardEntryMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getString("player_name")).thenReturn("PLAYER_NAME");
        when(resultSet.getLong("number_of_wins")).thenReturn(777L);
    }

    @Test
    @DisplayName("Returns a WinsLeaderboardEntry instance")
    void mapReturnsWinsLeaderboardEntry() throws SQLException {
        assertInstanceOf(WinsLeaderboardEntry.class, WinLeaderboardEntryMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to WinsLeaderboardEntry correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        WinsLeaderboardEntry result = WinLeaderboardEntryMapper.map(resultSet);

        assertEquals("PLAYER_NAME", result.playerName());
        assertEquals(777L, result.numberOfWins());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        WinLeaderboardEntryMapper.map(resultSet);

        verify(resultSet).getString("player_name");
        verify(resultSet).getLong("number_of_wins");
    }
}
