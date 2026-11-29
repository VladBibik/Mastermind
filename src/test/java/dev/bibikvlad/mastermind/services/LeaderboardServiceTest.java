package dev.bibikvlad.mastermind.services;

import dev.bibikvlad.mastermind.model.leaderboard.MainLeaderboardEntry;
import dev.bibikvlad.mastermind.persistence.leaderboard.repository.LeaderboardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class LeaderboardServiceTest {
    @Mock
    private LeaderboardRepository leaderboardRepository;

    private LeaderboardService leaderboardService;

    @BeforeEach
    void setUp() {
        leaderboardService = new LeaderboardService(leaderboardRepository);
    }

    @Test
    @DisplayName("Retrieves main leaderboard")
    void retrievesMainLeaderboard() {
        List<MainLeaderboardEntry> mainLeaderboardEntries = List.of(
                new MainLeaderboardEntry("TEST_PLAYER", 7, 777_777_777L),
                new MainLeaderboardEntry("TEST_PLAYER2", 2, 222_777_777L)
        );

        when(leaderboardRepository.getOverallLeaderboard()).thenReturn(mainLeaderboardEntries);

        assertTrue(leaderboardService.getMainLeaderboard().get().size() == 2);

        verify(leaderboardRepository, times(1)).getOverallLeaderboard();
    }
}
