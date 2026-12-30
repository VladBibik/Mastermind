package dev.bibikvlad.mastermind.services;

import dev.bibikvlad.mastermind.model.player.Player;
import dev.bibikvlad.mastermind.model.player.PlayerStatistics;
import dev.bibikvlad.mastermind.persistence.player.repository.PlayerStatisticsRepository;
import dev.bibikvlad.mastermind.values.Time;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PlayerStatisticsServiceTest {
    @Mock
    private PlayerStatisticsRepository playerStatisticsRepository;

    private PlayerStatisticsService playerStatisticsService;

    @BeforeEach
    void setUp() {
        playerStatisticsService = new PlayerStatisticsService(playerStatisticsRepository);
    }

    @Test
    @DisplayName("Returns player statistics")
    void returnsPlayerStatistics() {
        long playerId = 1L;
        PlayerStatistics expectedStatistics = new PlayerStatistics(777L, 444L, 62.68,
                new Time(4L, 34L, 33L, 999L),
                777_77L, 7L, 3);

        when(playerStatisticsRepository.getPlayerStatistics(playerId)).thenReturn(expectedStatistics);

        Optional<PlayerStatistics> actualStatistics = playerStatisticsService.getPlayerStatistics(playerId);

        assertTrue(actualStatistics.isPresent());
        assertEquals(expectedStatistics, actualStatistics.get());

        verify(playerStatisticsRepository).getPlayerStatistics(playerId);
    }

    @Test
    @DisplayName("Returns empty when no player statistics exists")
    void returnsEmptyWhenNoPlayerStatisticsExists() {
        long playerId = 1L;

        when(playerStatisticsRepository.getPlayerStatistics(playerId)).thenReturn(null);

        Optional<PlayerStatistics> actualStatistics = playerStatisticsService.getPlayerStatistics(playerId);

        assertTrue(actualStatistics.isEmpty());

        verify(playerStatisticsRepository).getPlayerStatistics(playerId);
    }
}
