package dev.bibikvlad.mastermind.persistence.leaderboard.mapper;

import dev.bibikvlad.mastermind.model.leaderboard.TurnsLeaderboardEntry;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TurnsLeaderboardEntryMapper {

    private TurnsLeaderboardEntryMapper() {
        throw new AssertionError("TurnsLeaderboardEntryMapper cannot be instantiated");
    }

    public static TurnsLeaderboardEntry map(ResultSet resultSet) throws SQLException {
        return new TurnsLeaderboardEntry(
                resultSet.getString("player_name"),
                resultSet.getInt("number_of_turns")
        );
    }
}
