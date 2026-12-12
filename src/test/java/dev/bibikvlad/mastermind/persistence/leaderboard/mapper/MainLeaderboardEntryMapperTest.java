package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.ResultSet;
import java.sql.SQLException;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class MainLeaderboardEntryMapperTest {
    @Mock
    private ResultSet resultSet;

    void setUp() throws SQLException {
        when(resultSet.getString("player_name")).thenReturn("PLAYER_NAME");
        when(resultSet.getInt("number_of_turns")).thenReturn(7);
        when(resultSet.getLong("duration_milliseconds")).thenReturn(777_777_777L);
    }
}
