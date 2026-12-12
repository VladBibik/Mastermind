package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.MainLeaderboardEntry;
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
public class MainLeaderboardEntryMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getString("player_name")).thenReturn("PLAYER_NAME");
        when(resultSet.getInt("number_of_turns")).thenReturn(7);
        when(resultSet.getLong("duration_milliseconds")).thenReturn(777_777_777L);
    }

    @Test
    @DisplayName("Returns a MainLeaderboardEntry instance")
    void mapReturnsMainLeaderboardEntry() throws SQLException {
        assertInstanceOf(MainLeaderboardEntry.class, MainLeaderboardEntryMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to MainLeaderboardEntry correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        MainLeaderboardEntry result = MainLeaderboardEntryMapper.map(resultSet);

        assertEquals("PLAYER_NAME", result.playerName());
        assertEquals(7, result.numberOfTurns());
        assertEquals(777_777_777L, result.gameDuration());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        MainLeaderboardEntryMapper.map(resultSet);

        verify(resultSet).getString("player_name");
        verify(resultSet).getInt("number_of_turns");
        verify(resultSet).getLong("duration_milliseconds");
    }
}
