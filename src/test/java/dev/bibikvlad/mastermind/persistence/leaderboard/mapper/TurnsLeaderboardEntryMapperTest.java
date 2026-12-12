package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.TurnsLeaderboardEntry;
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
public class TurnsLeaderboardEntryMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getString("player_name")).thenReturn("PLAYER_NAME");
        when(resultSet.getInt("number_of_turns")).thenReturn(7);
    }

    @Test
    @DisplayName("Returns a TurnsLeaderboardEntry instance")
    void mapReturnsTurnsLeaderboardEntry() throws SQLException {
        assertInstanceOf(TurnsLeaderboardEntry.class, TurnsLeaderboardEntryMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to TurnsLeaderboardEntry correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        TurnsLeaderboardEntry result = TurnsLeaderboardEntryMapper.map(resultSet);

        assertEquals("PLAYER_NAME", result.playerName());
        assertEquals(7, result.numberOfTurns());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        TurnsLeaderboardEntryMapper.map(resultSet);

        verify(resultSet).getString("player_name");
        verify(resultSet).getInt("number_of_turns");
    }
}
