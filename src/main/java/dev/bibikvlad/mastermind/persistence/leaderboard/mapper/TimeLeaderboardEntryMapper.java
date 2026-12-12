package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.TimeLeaderboardEntry;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TimeLeaderboardEntryMapper {

    private TimeLeaderboardEntryMapper() {
        throw new AssertionError("TimeLeaderboardEntryMapper cannot be instantiated");
    }

    public static TimeLeaderboardEntry map(ResultSet resultSet) throws SQLException {
        return new TimeLeaderboardEntry(
                resultSet.getString("player_name"),
                resultSet.getLong("duration_milliseconds")
        );
    }
}
