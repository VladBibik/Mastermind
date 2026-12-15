package dev.bibikvlad.mastermind.persistence.player.mapper;

import dev.bibikvlad.mastermind.localization.config.LocalizationType;
import dev.bibikvlad.mastermind.model.enums.ConsoleColor;
import dev.bibikvlad.mastermind.model.logo.LogoColorsBundle;
import dev.bibikvlad.mastermind.model.player.Player;
import dev.bibikvlad.mastermind.model.player.PlayerConfig;
import dev.bibikvlad.mastermind.persistence.sqlite.SQLiteTimestampParser;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class PlayerMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getLong("player_id")).thenReturn(7L);
        when(resultSet.getString("player_name")).thenReturn("PLAYER_NAME");
        when(resultSet.getString("created_at")).thenReturn("2026-02-03 21:08:39");

        when(resultSet.getString("language")).thenReturn("ENGLISH");
        when(resultSet.getString("logo_border_color")).thenReturn(ConsoleColor.ORANGE.name());
        when(resultSet.getString("logo_main_color")).thenReturn(ConsoleColor.EXTENDED_CYAN.name());
        when(resultSet.getString("logo_accent_color")).thenReturn(ConsoleColor.LIGHT_GREY.name());
        when(resultSet.getString("logo_background_color")).thenReturn(ConsoleColor.BACKGROUND_BLACK.name());
    }

    @Test
    @DisplayName("Returns a Player instance")
    void mapReturnsPlayerEntry() throws SQLException {
        assertInstanceOf(Player.class, PlayerMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to Player correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        Player resultPlayer = PlayerMapper.map(resultSet);
        PlayerConfig resultConfig = new PlayerConfig(
                LocalizationType.ENGLISH,
                new LogoColorsBundle(
                        ConsoleColor.ORANGE,
                        ConsoleColor.EXTENDED_CYAN,
                        ConsoleColor.LIGHT_GREY,
                        ConsoleColor.BACKGROUND_BLACK
                )
        );

        assertEquals(7L, resultPlayer.getId());
        assertEquals("PLAYER_NAME", resultPlayer.getPlayerName());
        assertEquals(SQLiteTimestampParser.parse("2026-02-03 21:08:39"), resultPlayer.getCreationDate());
        assertEquals(resultConfig, resultPlayer.getPlayerConfig());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        PlayerMapper.map(resultSet);

        verify(resultSet).getLong("player_id");
        verify(resultSet).getString("player_name");
        verify(resultSet).getString("created_at");
    }
}
