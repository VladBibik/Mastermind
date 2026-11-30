package dev.bibikvlad.mastermind.services;

import dev.bibikvlad.mastermind.model.leaderboard.MainLeaderboardEntry;
import dev.bibikvlad.mastermind.model.leaderboard.TimeLeaderboardEntry;
import dev.bibikvlad.mastermind.persistence.leaderboard.repository.LeaderboardRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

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
        List<MainLeaderboardEntry> expectedEntries = List.of(
                new MainLeaderboardEntry("TEST_PLAYER", 7, 777_777_777L),
                new MainLeaderboardEntry("TEST_PLAYER2", 2, 222_777_777L)
        );

        when(leaderboardRepository.getOverallLeaderboard()).thenReturn(expectedEntries);

        Optional<List<MainLeaderboardEntry>> result = leaderboardService.getMainLeaderboard();

        assertEquals(Optional.of(expectedEntries), result);

        verify(leaderboardRepository).getOverallLeaderboard();
    }

    @Test
    @DisplayName("Retrieves time leaderboard")
    void retrievesTimeLeaderboard() {
        List<TimeLeaderboardEntry> expectedEntries = List.of(
                new TimeLeaderboardEntry("TEST_PLAYER", 777_777_777L),
                new TimeLeaderboardEntry("TEST_PLAYER2", 777_777_777L)
        );

        when(leaderboardRepository.getTimeLeaderboard()).thenReturn(expectedEntries);

        Optional<List<TimeLeaderboardEntry>> result = leaderboardService.getTimeLeaderboard();

        assertEquals(Optional.of(expectedEntries), result);

        verify(leaderboardRepository).getTimeLeaderboard();
    }

    @Test
    @DisplayName("Retrieves turns leaderboard")
    void retrievesTurnsLeaderboard() {
        List<TurnsLeaderboardEntry> expectedEntries = List.of(
                new TurnsLeaderboardEntry("TEST_PLAYER", 2),
                new TurnsLeaderboardEntry("TEST_PLAYER2", 4)
        );

        when(leaderboardRepository.getTurnsLeaderboard()).thenReturn(expectedEntries);

        Optional<List<TurnsLeaderboardEntry>> result = leaderboardService.getTurnsLeaderboard();

        assertEquals(Optional.of(expectedEntries), result);

        verify(leaderboardRepository).getTurnsLeaderboard();
    }
}

class test {
    public static void main(String[] args) {
        bubbleSort(getIntArray());
    }

    private static int[] getIntArray() {
        Random random = new Random();
        int[] numbers = new int[random.nextInt(100)];
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = random.nextInt(200) - 100;
        }
