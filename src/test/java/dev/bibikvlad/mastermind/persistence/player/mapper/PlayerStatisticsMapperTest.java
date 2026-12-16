package dev.bibikvlad.mastermind.persistence.player.mapper;

import dev.bibikvlad.mastermind.model.player.PlayerStatistics;
import dev.bibikvlad.utils.formatters.MillisecondsToTimeFormatter;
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
public class PlayerStatisticsMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getLong("game_count")).thenReturn(42L);
        when(resultSet.getLong("win_count")).thenReturn(23L);
        when(resultSet.getDouble("win_percentage")).thenReturn(50.5);
        when(resultSet.getLong("total_playtime")).thenReturn(777_777_777L);
        when(resultSet.getLong("average_game_duration")).thenReturn(777_7L);
        when(resultSet.getLong("fastest_win_time")).thenReturn(77L);
        when(resultSet.getInt("min_turns_win")).thenReturn(3);
    }

    @Test
    @DisplayName("Returns a PlayerStatistics instance")
    void mapReturnsPlayerStatisticsEntry() throws SQLException {
        assertInstanceOf(PlayerStatistics.class, PlayerStatisticsMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to PlayerStatistics correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        PlayerStatistics result = PlayerStatisticsMapper.map(resultSet);

        assertEquals(42L, result.gameCount());
        assertEquals(23L, result.winCount());
        assertEquals(50.5, result.winPercentage());
        assertEquals(MillisecondsToTimeFormatter.format(777_777_777L), result.totalPlayTime());
        assertEquals(777_7L, result.averageGameDuration());
        assertEquals(77L, result.fastestWinTime());
        assertEquals(3, result.minTurnsWin());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        PlayerStatisticsMapper.map(resultSet);

        verify(resultSet).getLong("game_count");
        verify(resultSet).getLong("win_count");
        verify(resultSet).getDouble("win_percentage");
        verify(resultSet).getLong("total_playtime");
        verify(resultSet).getLong("average_game_duration");
        verify(resultSet).getLong("fastest_win_time");
        verify(resultSet).getInt("min_turns_win");
    }
}
