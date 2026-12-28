package dev.bibikvlad.mastermind.services;

import dev.bibikvlad.mastermind.persistence.player.repository.PlayerStatisticsRepository;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class PlayerStatisticsServiceTest {
    @Mock
    private PlayerStatisticsRepository playerStatisticsRepository;

    private PlayerStatisticsService playerStatisticsService;

    @BeforeAll
    void setUp() {
        playerStatisticsService = new PlayerStatisticsService(playerStatisticsRepository);
    }
}
