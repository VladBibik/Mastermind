package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.TimeLeaderboardEntry;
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
public class TimeLeaderboardEntryMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getString("player_name")).thenReturn("PLAYER_NAME");
        when(resultSet.getLong("duration_milliseconds")).thenReturn(777_777_777L);
    }

    @Test
    @DisplayName("Returns a TimeLeaderboardEntry instance")
    void mapReturnsTimeLeaderboardEntry() throws SQLException {
        assertInstanceOf(TimeLeaderboardEntry.class, TimeLeaderboardEntryMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to TimeLeaderboardEntry correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        TimeLeaderboardEntry result = TimeLeaderboardEntryMapper.map(resultSet);

        assertEquals("PLAYER_NAME", result.playerName());
        assertEquals(777_777_777L, result.gameDuration());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        TimeLeaderboardEntryMapper.map(resultSet);

        verify(resultSet).getString("player_name");
        verify(resultSet).getInt("number_of_turns");
        verify(resultSet).getLong("duration_milliseconds");
    }
}
