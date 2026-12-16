package dev.bibikvlad.mastermind.persistence.player.mapper;

import dev.bibikvlad.mastermind.model.player.PlayerStatistics;
import dev.bibikvlad.utils.formatters.MillisecondsToTimeFormatter;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerStatisticsMapper {

    private PlayerStatisticsMapper() {
        throw new AssertionError("PlayerStatisticsMapper cannot be instantiated");
    }

    public static PlayerStatistics map(ResultSet resultSet) throws SQLException {
        return new PlayerStatistics(
                resultSet.getLong("game_count"),
                resultSet.getLong("win_count"),
                resultSet.getDouble("win_percentage"),
                MillisecondsToTimeFormatter.format(resultSet.getLong("total_playtime")),
                resultSet.getLong("average_game_duration"),
                resultSet.getLong("fastest_win_time"),
                resultSet.getInt("min_turns_win")
        );
    }
}
