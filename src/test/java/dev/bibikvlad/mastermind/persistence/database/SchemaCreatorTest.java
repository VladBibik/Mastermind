package dev.bibikvlad.mastermind.persistence.database;

import dev.bibikvlad.mastermind.game.data.GameResult;
import dev.bibikvlad.mastermind.localization.config.LocalizationType;
import dev.bibikvlad.mastermind.model.enums.ConsoleColor;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;

public class SchemaCreatorTest {
    private String playerName;
    private Connection connection;

    @BeforeEach
    void setUp() throws SQLException {
        playerName = "TEST_PLAYER";

        connection = DriverManager.getConnection("jdbc:sqlite::memory:");

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
        }

        SchemaCreator.create(connection);
    }

    @AfterEach
    void tearDown() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    @Test
    @DisplayName("Creates the 'players' table")
    void createsPlayersTable() throws SQLException {
        String insertQuery = """
                INSERT INTO players (player_name)
                VALUES (?)
                """;

        String selectQuery = """
                SELECT player_name, created_at
                FROM players
                WHERE player_name = ?
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertQuery)) {
            statement.setString(1, playerName);
            statement.executeUpdate();
        }

        try (PreparedStatement statement = connection.prepareStatement(selectQuery)) {
            statement.setString(1, playerName);

            try (ResultSet resultSet = statement.executeQuery()) {
                assertTrue(resultSet.next());
                assertEquals(playerName, resultSet.getString("player_name"));
                assertNotNull(resultSet.getString("created_at"));
                assertFalse(resultSet.next());
            }
        }
    }

    @Test
    @DisplayName("Creates the 'player_configurations' table")
    void createsPlayerConfigurationsTable() throws SQLException {
        String insertPlayerConfigQuery = """
                INSERT INTO player_configurations (player_id, language, logo_border_color, logo_main_color,
                logo_accent_color, logo_background_color)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        String selectPlayerConfigQuery = """
                SELECT player_id, language, logo_border_color, logo_main_color, logo_accent_color, logo_background_color
                FROM player_configurations
                WHERE player_id = ?
                """;

        long playerId = insertPlayer();

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerConfigQuery)) {
            statement.setLong(1, playerId);
            statement.setString(2, LocalizationType.ENGLISH.getNativeDisplayName());
            statement.setString(3, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(4, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(5, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(6, ConsoleColor.BACKGROUND_BLACK.getDisplayName());

            statement.executeUpdate();
        }

        try (PreparedStatement statement = connection.prepareStatement(selectPlayerConfigQuery)) {
            statement.setLong(1, playerId);

            try (ResultSet resultSet = statement.executeQuery()) {
                assertTrue(resultSet.next());
                assertEquals(LocalizationType.ENGLISH.getNativeDisplayName(),
                        resultSet.getString("language"));
                assertEquals(ConsoleColor.ORANGE.getDisplayName(),
                        resultSet.getString("logo_border_color"));
                assertEquals(ConsoleColor.ORANGE.getDisplayName(),
                        resultSet.getString("logo_main_color"));
                assertEquals(ConsoleColor.ORANGE.getDisplayName(),
                        resultSet.getString("logo_accent_color"));
                assertEquals(ConsoleColor.BACKGROUND_BLACK.getDisplayName(),
                        resultSet.getString("logo_background_color"));
                assertFalse(resultSet.next());
            }
        }
    }

    @Test
    @DisplayName("Creates the 'player_last_selected' table")
    void createsPlayerLastSelectedTable() throws SQLException {
        String insertPlayerLastSelectedQuery = """
                INSERT INTO player_last_selected (player_id)
                VALUES (?)
                """;

        String selectPlayerLastSelected = """
                SELECT player_id, last_selected_at
                FROM player_last_selected
                """;

        long playerId = insertPlayer();

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerLastSelectedQuery)) {
            statement.setLong(1, playerId);
            statement.executeUpdate();
        }

        try (PreparedStatement statement = connection.prepareStatement(selectPlayerLastSelected)) {
            try (ResultSet resultSet = statement.executeQuery()) {
                assertTrue(resultSet.next());
                assertEquals(playerId, resultSet.getLong("player_id"));
                assertNotNull(resultSet.getString("last_selected_at"));
                assertFalse(resultSet.next());
            }
        }
    }

    @Test
    @DisplayName("Creates the 'games' table")
    void createsGamesTable() throws SQLException {
        String insertGames = """
                INSERT INTO games (player_id, duration_milliseconds, result, number_of_turns)
                VALUES (?, ?, ?, ?)
                """;

        String selectGames = """
                SELECT game_id, player_id, duration_milliseconds, result, number_of_turns, started_at
                FROM games
                """;

        long playerId = insertPlayer();

        try (PreparedStatement statement = connection.prepareStatement(insertGames)) {
            statement.setLong(1, playerId);
            statement.setLong(2, 777_777_777L);
            statement.setString(3, GameResult.WIN.name());
            statement.setInt(4, 7);

            statement.executeUpdate();
        }

        try (PreparedStatement statement = connection.prepareStatement(selectGames)) {
            try (ResultSet resultSet = statement.executeQuery()) {
                assertTrue(resultSet.next());
                assertEquals(playerId, resultSet.getLong("player_id"));
                assertEquals(777_777_777L, resultSet.getLong("duration_milliseconds"));
                assertEquals(GameResult.WIN.name(), resultSet.getString("result"));
                assertEquals(7, resultSet.getLong("number_of_turns"));
                assertNotNull(resultSet.getString("started_at"));

                assertFalse(resultSet.next());
            }
        }
    }

    @Test
    @DisplayName("Rejects duplicate player names")
    void rejectsDuplicatePlayerNames() throws SQLException {
        String query = """
                INSERT INTO players (player_name)
                VALUES (?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, playerName);
            statement.executeUpdate();

            statement.setString(1, playerName);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects null player names")
    void rejectsNullPlayerNames() throws SQLException {
        String query = """
                INSERT INTO players (player_name)
                VALUES (?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, null);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects player names that contains more than 100 symbols")
    void rejectsPlayerNamesLongerThan100Characters() throws SQLException {
        String query = """
                INSERT INTO players (player_name)
                VALUES (?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, "A".repeat(101));

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects nonexistent player IDs in configurations")
    void rejectsNonexistentPlayerIdsInConfigurations() throws SQLException {
        String insertPlayerConfigQuery = """
                INSERT INTO player_configurations (player_id, language, logo_border_color, logo_main_color,
                logo_accent_color, logo_background_color)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerConfigQuery)) {
            statement.setLong(1, 1L);
            statement.setString(2, LocalizationType.ENGLISH.getNativeDisplayName());
            statement.setString(3, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(4, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(5, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(6, ConsoleColor.BACKGROUND_BLACK.getDisplayName());

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects nonexistent player IDs in player last selected")
    void rejectsNonexistentPlayerIdsInPlayerLastSelected() throws SQLException {
        String insertPlayerLastSelectedQuery = """
                INSERT INTO player_last_selected (player_id)
                VALUES (?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerLastSelectedQuery)) {
            statement.setLong(1, 1L);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects nonexistent player IDs in games")
    void rejectsNonexistentPlayerIdsInGames() throws SQLException {
        String insertPlayerConfigQuery = """
                INSERT INTO games (player_id, duration_milliseconds, result, number_of_turns)
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerConfigQuery)) {
            statement.setLong(1, 1L);
            statement.setLong(2, 777_777_777L);
            statement.setString(3, GameResult.LOSE.name());
            statement.setInt(4, 7);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects negative game duration")
    void rejectsNegativeGameDuration() throws SQLException {
        String insertPlayerConfigQuery = """
                INSERT INTO games (player_id, duration_milliseconds, result, number_of_turns)
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerConfigQuery)) {
            statement.setLong(1, insertPlayer());
            statement.setLong(2, -777_777_777L);
            statement.setString(3, GameResult.LOSE.name());
            statement.setInt(4, 7);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects negative turn count")
    void rejectsNegativeTurnCount() throws SQLException {
        String insertPlayerConfigQuery = """
                INSERT INTO games (player_id, duration_milliseconds, result, number_of_turns)
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerConfigQuery)) {
            statement.setLong(1, insertPlayer());
            statement.setLong(2, 777_777_777L);
            statement.setString(3, GameResult.LOSE.name());
            statement.setInt(4, -7);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Deletes 'player_configurations' entry on cascade delete")
    void deletesPlayerConfigurationsOnCascadeDelete() throws SQLException {
        String insertPlayerConfigQuery = """
                INSERT INTO player_configurations (player_id, language, logo_border_color, logo_main_color,
                logo_accent_color, logo_background_color)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        String selectPlayerConfigQuery = """
                SELECT player_id, language, logo_border_color, logo_main_color, logo_accent_color, logo_background_color
                FROM player_configurations
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerConfigQuery)) {
            statement.setLong(1, insertPlayer());
            statement.setString(2, LocalizationType.ENGLISH.getNativeDisplayName());
            statement.setString(3, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(4, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(5, ConsoleColor.ORANGE.getDisplayName());
            statement.setString(6, ConsoleColor.BACKGROUND_BLACK.getDisplayName());

            statement.executeUpdate();
        }

        deletePlayer();

        try (PreparedStatement statement = connection.prepareStatement(selectPlayerConfigQuery)) {
            try (ResultSet resultSet = statement.executeQuery()) {
                assertFalse(resultSet.next());
            }
        }
    }

    @Test
    @DisplayName("Deletes 'player_last_selected' entry on cascade delete")
    void deletesPlayerLastSelectedOnCascadeDelete() throws SQLException {
        String insertPlayerLastSelected = """
                INSERT INTO player_last_selected (player_id)
                VALUES (?)
                """;

        String selectPlayerLastSelected = """
                SELECT player_id, last_selected_at
                FROM player_last_selected
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerLastSelected)) {
            statement.setLong(1, insertPlayer());
            statement.executeUpdate();
        }

        deletePlayer();

        try (PreparedStatement statement = connection.prepareStatement(selectPlayerLastSelected)) {
            try (ResultSet resultSet = statement.executeQuery()) {
                assertFalse(resultSet.next());
            }
        }
    }

    @Test
    @DisplayName("Deletes 'games' entry on cascade delete")
    void deletesGamesOnCascadeDelete() throws SQLException {
        String insertGamesQuery = """
                INSERT INTO games (player_id, duration_milliseconds, result, number_of_turns)
                VALUES (?, ?, ?, ?)
                """;

        String selectGamesQuery = """
                SELECT game_id, player_id, duration_milliseconds, result, number_of_turns, started_at
                FROM games
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertGamesQuery)) {
            statement.setLong(1, insertPlayer());
            statement.setLong(2, 777_777_777L);
            statement.setString(3, GameResult.WIN.name());
            statement.setInt(4, 7);

            statement.executeUpdate();
        }

        deletePlayer();

        try (PreparedStatement statement = connection.prepareStatement(selectGamesQuery)) {
            try (ResultSet resultSet = statement.executeQuery()) {
                assertFalse(resultSet.next());
            }
        }
    }

    @Test
    @DisplayName("Rejects unspecified entry for 'result'")
    void rejectsInvalidGameResult() throws SQLException {
        String insertGamesQuery = """
                INSERT INTO games (player_id, duration_milliseconds, result, number_of_turns)
                VALUES (?, ?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertGamesQuery)) {
            statement.setLong(1, insertPlayer());
            statement.setLong(2, 777_777_777L);
            statement.setString(3, "UNSPECIFIED_STRING");
            statement.setInt(4, 7);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects null value for created_at column of players table")
    void rejectsNullValueForCreatedAtColumnOfPlayersTable() throws SQLException {
        String insertPlayerQuery = """
                INSERT INTO players (player_name, created_at)
                VALUES (?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerQuery)) {
            statement.setString(1, playerName);
            statement.setTimestamp(2, null);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects null value for last_selected_at column of player_last_selected table")
    void rejectsNullValueForLastSelectedAtColumnOfPlayerLastSelectedTable() throws SQLException {
        String insertPlayerLastSelectedQuery = """
                INSERT INTO player_last_selected (player_id, last_selected_at)
                VALUES (?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerLastSelectedQuery)) {
            statement.setLong(1, insertPlayer());
            statement.setTimestamp(2, null);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    @Test
    @DisplayName("Rejects null value for started_at column of games table")
    void rejectsNullValueForStartedAtColumnOfGamesTable() throws SQLException {
        String insertGamesQuery = """
                INSERT INTO games (player_id, duration_milliseconds, result, number_of_turns, started_at)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertGamesQuery)) {
            statement.setLong(1, insertPlayer());
            statement.setLong(2, 777_777_777L);
            statement.setString(3, GameResult.CANCELED.name());
            statement.setInt(4, 1);
            statement.setTimestamp(5, null);

            assertThrows(SQLException.class, statement::executeUpdate);
        }
    }

    private long insertPlayer() throws SQLException {
        String insertPlayerQuery = """
                INSERT INTO players (player_name)
                VALUES (?)
                """;

        try (PreparedStatement statement = connection.prepareStatement(insertPlayerQuery)) {
            statement.setString(1, playerName);
            statement.executeUpdate();
        }

        String selectPlayerQuery = """
                SELECT player_id
                FROM players
                WHERE player_name = ?
                """;

        try (PreparedStatement statement = connection.prepareStatement(selectPlayerQuery)) {
            statement.setString(1, playerName);

            try (ResultSet resultSet = statement.executeQuery()) {
                assertTrue(resultSet.next());

                return resultSet.getLong("player_id");
            }
        }
    }

    private void deletePlayer() throws SQLException {
        String deletePlayerQuery = """
                DELETE
                FROM players
                WHERE player_name = ?
                """;

        try (PreparedStatement statement = connection.prepareStatement(deletePlayerQuery)) {
            statement.setString(1, playerName);

            assertEquals(1, statement.executeUpdate());
        }
    }
}
