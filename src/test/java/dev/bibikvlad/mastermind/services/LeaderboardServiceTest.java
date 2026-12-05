package dev.bibikvlad.mastermind.services;

import dev.bibikvlad.mastermind.model.leaderboard.*;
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

    @Test
    @DisplayName("Retrieves win percentage leaderboard")
    void retrievesWinPercentageLeaderboard() {
        final int MIN_NUMBER_OF_GAMES = 2;

        List<WinPercentageLeaderboardEntry> expectedEntries = List.of(
                new WinPercentageLeaderboardEntry("TEST_PLAYER", 0.2, 777L),
                new WinPercentageLeaderboardEntry("TEST_PLAYER2", 0.4, 2L)
        );

        when(leaderboardRepository.getWinPercentageLeaderboard(MIN_NUMBER_OF_GAMES)).thenReturn(expectedEntries);

        Optional<List<WinPercentageLeaderboardEntry>> result =
                leaderboardService.getWinPercentageLeaderboard(MIN_NUMBER_OF_GAMES);

        assertEquals(Optional.of(expectedEntries), result);

        verify(leaderboardRepository).getWinPercentageLeaderboard(MIN_NUMBER_OF_GAMES);
    }

    @Test
    @DisplayName("Retrieves wins leaderboard")
    void retrievesWinsLeaderboard() {
        List<WinsLeaderboardEntry> expectedEntries = List.of(
                new WinsLeaderboardEntry("TEST_PLAYER", 2),
                new WinsLeaderboardEntry("TEST_PLAYER2", 4)
        );

        when(leaderboardRepository.getWinsLeaderboard()).thenReturn(expectedEntries);

        Optional<List<WinsLeaderboardEntry>> result = leaderboardService.getWinsLeaderboard();

        assertEquals(Optional.of(expectedEntries), result);

        verify(leaderboardRepository).getWinsLeaderboard();
    }

    @Test
    @DisplayName("Returns empty optional when main leaderboard is empty")
    void returnsEmptyOptionalWhenMainLeaderboardIsEmpty() {
        when(leaderboardRepository.getOverallLeaderboard())
                .thenReturn(List.of());

        Optional<List<MainLeaderboardEntry>> result =
                leaderboardService.getMainLeaderboard();

        assertEquals(Optional.empty(), result);

        verify(leaderboardRepository).getOverallLeaderboard();
    }

    @Test
    @DisplayName("Returns empty optional when time leaderboard is empty")
    void returnsEmptyOptionalWhenTimeLeaderboardIsEmpty() {
        when(leaderboardRepository.getTimeLeaderboard())
                .thenReturn(List.of());

        Optional<List<TimeLeaderboardEntry>> result =
                leaderboardService.getTimeLeaderboard();

        assertEquals(Optional.empty(), result);

        verify(leaderboardRepository).getTimeLeaderboard();
    }

    @Test
    @DisplayName("Returns empty optional when turns leaderboard is empty")
    void returnsEmptyOptionalWhenTurnsLeaderboardIsEmpty() {
        when(leaderboardRepository.getTurnsLeaderboard())
                .thenReturn(List.of());

        Optional<List<TurnsLeaderboardEntry>> result =
                leaderboardService.getTurnsLeaderboard();

        assertEquals(Optional.empty(), result);

        verify(leaderboardRepository).getTurnsLeaderboard();
    }

    @Test
    @DisplayName("Returns empty optional when win percentage leaderboard is empty")
    void returnsEmptyOptionalWhenWinPercentageLeaderboardIsEmpty() {
        final int MIN_NUMBER_OF_GAMES = 2;

        when(leaderboardRepository.getWinPercentageLeaderboard(MIN_NUMBER_OF_GAMES))
                .thenReturn(List.of());

        Optional<List<WinPercentageLeaderboardEntry>> result =
                leaderboardService.getWinPercentageLeaderboard(MIN_NUMBER_OF_GAMES);

        assertEquals(Optional.empty(), result);

        verify(leaderboardRepository).getWinPercentageLeaderboard(MIN_NUMBER_OF_GAMES);
    }

    @Test
    @DisplayName("Returns empty optional when wins leaderboard is empty")
    void returnsEmptyOptionalWhenWinsLeaderboardIsEmpty() {
        when(leaderboardRepository.getWinsLeaderboard())
                .thenReturn(List.of());

        Optional<List<WinsLeaderboardEntry>> result =
                leaderboardService.getWinsLeaderboard();

        assertEquals(Optional.empty(), result);

        verify(leaderboardRepository).getWinsLeaderboard();
    }
}
