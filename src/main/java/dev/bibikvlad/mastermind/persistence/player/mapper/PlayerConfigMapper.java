package dev.bibikvlad.mastermind.persistence.player.mapper;

import dev.bibikvlad.mastermind.localization.config.LocalizationType;
import dev.bibikvlad.mastermind.model.enums.ConsoleColor;
import dev.bibikvlad.mastermind.model.logo.LogoColorsBundle;
import dev.bibikvlad.mastermind.model.player.PlayerConfig;

import java.sql.ResultSet;
import java.sql.SQLException;

public class PlayerConfigMapper {

    private PlayerConfigMapper() {
        throw new AssertionError("PlayerConfigMapper cannot be instantiated");
    }

    public static PlayerConfig map(ResultSet resultSet) throws SQLException {
        return new PlayerConfig(LocalizationType.valueOf(
                resultSet.getString("language")),
                new LogoColorsBundle(
                        ConsoleColor.valueOf(resultSet.getString("logo_border_color")),
                        ConsoleColor.valueOf(resultSet.getString("logo_main_color")),
                        ConsoleColor.valueOf(resultSet.getString("logo_accent_color")),
                        ConsoleColor.valueOf(resultSet.getString("logo_background_color")))
        );
    }
}
