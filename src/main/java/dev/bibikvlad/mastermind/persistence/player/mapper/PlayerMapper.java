package dev.bibikvlad.mastermind.persistence.player.mapper;

import dev.bibikvlad.mastermind.model.player.Player;
import dev.bibikvlad.mastermind.model.player.PlayerConfig;
import dev.bibikvlad.mastermind.persistence.sqlite.SQLiteTimestampParser;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerMapper {

    private PlayerMapper() {
        throw new AssertionError("PlayerMapper cannot be instantiated");
    }

    public static Player map(ResultSet resultSet) throws SQLException {
        PlayerConfig playerConfig = PlayerConfigMapper.map(resultSet);

        return new Player(
                resultSet.getLong("player_id"),
                resultSet.getString("player_name"),
                SQLiteTimestampParser.parse(resultSet.getString("created_at")),
                playerConfig
        );
    }
}
