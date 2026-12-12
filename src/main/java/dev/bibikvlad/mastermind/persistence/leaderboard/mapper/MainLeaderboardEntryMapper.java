package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.MainLeaderboardEntry;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MainLeaderboardEntryMapper {

    private MainLeaderboardEntryMapper() {
        throw new AssertionError("MainLeaderboardEntryMapper cannot be instantiated");
    }

    public static MainLeaderboardEntry map(ResultSet resultSet) throws SQLException {
        return new MainLeaderboardEntry(
                resultSet.getString("player_name"),
                resultSet.getInt("number_of_turns"),
                resultSet.getLong("duration_milliseconds")
        );
    }
}
