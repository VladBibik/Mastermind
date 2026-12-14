package dev.bibikvlad.mastermind.persistence.player.mapper;

import dev.bibikvlad.mastermind.localization.config.LocalizationType;
import dev.bibikvlad.mastermind.model.enums.ConsoleColor;
import dev.bibikvlad.mastermind.model.player.PlayerConfig;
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
public class PlayerConfigMapperTest {
    @Mock
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        when(resultSet.getString("language")).thenReturn("ENGLISH");
        when(resultSet.getString("logo_border_color")).thenReturn(ConsoleColor.ORANGE.name());
        when(resultSet.getString("logo_main_color")).thenReturn(ConsoleColor.EXTENDED_CYAN.name());
        when(resultSet.getString("logo_accent_color")).thenReturn(ConsoleColor.LIGHT_GREY.name());
        when(resultSet.getString("logo_background_color")).thenReturn(ConsoleColor.BACKGROUND_BLACK.name());
    }

    @Test
    @DisplayName("Returns a PlayerConfig instance")
    void mapReturnsPlayerConfigEntry() throws SQLException {
        assertInstanceOf(PlayerConfig.class, PlayerConfigMapper.map(resultSet));
    }

    @Test
    @DisplayName("Maps ResultSet values to PlayerConfig correctly")
    void mapMapsResultSetValuesCorrectly() throws SQLException {
        PlayerConfig result = PlayerConfigMapper.map(resultSet);

        assertEquals(LocalizationType.ENGLISH, result.localizationType());
        assertEquals(ConsoleColor.ORANGE, result.logoColorsBundle().logoBorderColor());
        assertEquals(ConsoleColor.EXTENDED_CYAN, result.logoColorsBundle().logoMainColor());
        assertEquals(ConsoleColor.LIGHT_GREY, result.logoColorsBundle().logoAccentColor());
        assertEquals(ConsoleColor.BACKGROUND_BLACK, result.logoColorsBundle().logoBackgroundColor());
    }

    @Test
    @DisplayName("Reads expected columns from ResultSet")
    void mapReadsExpectedColumnsFromResultSet() throws SQLException {
        PlayerConfigMapper.map(resultSet);

        verify(resultSet).getString("language");
        verify(resultSet).getString("logo_border_color");
        verify(resultSet).getString("logo_main_color");
        verify(resultSet).getString("logo_accent_color");
        verify(resultSet).getString("logo_background_color");
    }
}
