package dev.bibikvlad.mastermind.services;

import dev.bibikvlad.mastermind.exceptions.PlayerAlreadyExistException;
import dev.bibikvlad.mastermind.localization.config.LocalizationType;
import dev.bibikvlad.mastermind.model.logo.LogoColorsBundle;
import dev.bibikvlad.mastermind.model.player.Player;
import dev.bibikvlad.mastermind.model.player.PlayerConfig;
import dev.bibikvlad.mastermind.persistence.player.repository.PlayerConfigRepository;
import dev.bibikvlad.mastermind.persistence.player.repository.PlayerLastSelectedRepository;
import dev.bibikvlad.mastermind.persistence.player.repository.PlayerRepository;
import dev.bibikvlad.utils.DefaultLogoColorsBundle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlayerServiceTest {
    @Mock
    private PlayerRepository playerRepository;

    @Mock
    private PlayerConfigRepository playerConfigRepository;

    @Mock
    private PlayerLastSelectedRepository playerLastSelectedRepository;

    private PlayerService playerService;

    @BeforeEach
    void setUp() {
        playerService = new PlayerService(playerRepository, playerConfigRepository, playerLastSelectedRepository);
    }

    @Test
    @DisplayName("Saves a new player by provided name and locale")
    void savesNewPlayerByProvidedNameAndLocale() {
        String newName = "NEW_PLAYER_NAME";
        LocalizationType localizationType = LocalizationType.ENGLISH;

        Player expectedPlayer = new Player(
                newName,
                new PlayerConfig(
                        localizationType,
                        DefaultLogoColorsBundle.INSTANCE
                )
        );

        when(playerRepository.existsByName(newName)).thenReturn(false);
        when(playerRepository.save(any(Player.class))).thenReturn(expectedPlayer);

        Player actualPlayer = playerService.createPlayer(newName, localizationType);

        assertSame(expectedPlayer, actualPlayer);

        verify(playerRepository).existsByName(newName);
        verify(playerRepository).save(any(Player.class));
    }

    @Test
    @DisplayName("Returns all saved players")
    void returnsAllPlayers() {
        PlayerConfig playerConfig = new PlayerConfig(LocalizationType.ENGLISH, DefaultLogoColorsBundle.INSTANCE);
        LocalDateTime currentTime = LocalDateTime.of(2026, 1, 1, 12, 0);

        List<Player> expectedPlayers = List.of(
                new Player(1L, "PLAYER_NAME_1", currentTime, playerConfig),
                new Player(2L, "PLAYER_NAME_2", currentTime, playerConfig),
                new Player(3L, "PLAYER_NAME_3", currentTime, playerConfig)
        );

        when(playerRepository.findAll()).thenReturn(expectedPlayers);

        List<Player> actualPlayers = playerService.getAllPlayers();

        assertEquals(expectedPlayers, actualPlayers);

        verify(playerRepository).findAll();
    }

    @Test
    @DisplayName("Loads last selected player")
    void loadsLastSelectedPlayer() {
        String playerName = "NEW_PLAYER_NAME";
        LocalizationType localizationType = LocalizationType.ENGLISH;

        Player player = new Player(
                playerName,
                new PlayerConfig(
                        localizationType,
                        DefaultLogoColorsBundle.INSTANCE
                )
        );

        Optional<Player> expectedPlayer = Optional.of(player);

        when(playerLastSelectedRepository.getLastSelectedPlayer()).thenReturn(expectedPlayer);

        Optional<Player> actualPlayer = playerService.loadLastSelectedPlayer();

        assertEquals(expectedPlayer, actualPlayer);

        verify(playerLastSelectedRepository).getLastSelectedPlayer();
    }

    @Test
    @DisplayName("Updates name by provided ID and new name string")
    void updatesNameByProvidedIdAndNewName() {
        long playerId = 1L;
        String updatedName = "NEW_PLAYER_NAME";

        when(playerRepository.existsByName(updatedName)).thenReturn(false);
        when(playerRepository.updatePlayerName(playerId, updatedName)).thenReturn(true);

        playerService.updatePlayerName(playerId, updatedName);

        verify(playerRepository).updatePlayerName(playerId, updatedName);
    }

    @Test
    @DisplayName("Updates player locale by provided ID and new locale type")
    void updatePlayerLocaleByProvidedIdAndNewLocaleType() {
        long playerId = 1L;
        LocalizationType newLocaleType = LocalizationType.RUSSIAN;

        when(playerConfigRepository.updateLocalization(playerId, newLocaleType)).thenReturn(true);

        playerService.updatePlayerLocale(playerId, newLocaleType);

        verify(playerConfigRepository).updateLocalization(playerId, newLocaleType);
    }

    @Test
    @DisplayName("Updates player logo colors bundle by provided ID and new logo color bundle")
    void updatePlayerLogoColorBundleByProvidedIdAndNewLogoColorBundle() {
        long playerId = 1L;
        LogoColorsBundle newLogoColorsBundle = DefaultLogoColorsBundle.INSTANCE;

        when(playerConfigRepository.updateLogoColors(playerId, newLogoColorsBundle)).thenReturn(true);

        playerService.updateLogoColors(playerId, newLogoColorsBundle);

        verify(playerConfigRepository).updateLogoColors(playerId, newLogoColorsBundle);
    }

    @Test
    @DisplayName("Updates last selected player by player ID")
    void updatesLastSelectedPlayerByPlayerId() {
        long playerId = 1L;

        when(playerLastSelectedRepository.saveOrUpdate(playerId)).thenReturn(true);

        playerService.updateLastSelectedPlayer(playerId);

        verify(playerLastSelectedRepository).saveOrUpdate(playerId);
    }

    @Test
    @DisplayName("Deletes player by player ID")
    void deletesPlayerByPlayerId() {
        long playerId = 1L;

        playerService.deletePlayer(playerId);

        verify(playerRepository).deleteById(playerId);
    }

    @Test
    @DisplayName("Turns compatability mode on")
    void turnsCompatabilityModeOn() {
        long playerId = 1L;

        playerService.turnCompatibilityOn(playerId);

        verify(playerConfigRepository).updateLocalization(playerId, LocalizationType.COMPATIBILITY);
    }

    @Test
    @DisplayName("Turns compatability mode off")
    void turnsCompatabilityModeOff() {
        long playerId = 1L;

        playerService.turnCompatibilityOff(playerId);

        verify(playerConfigRepository).updateLocalization(playerId, LocalizationType.ENGLISH);
    }

    @Test
    @DisplayName("Checks if there are multiple player entries in the database")
    void checksIfMultiplePlayerEntitiesRegistered() {
        when(playerRepository.count()).thenReturn(5);

        assertTrue(playerService.isMultiplePlayersRegistered());
    }

    @Test
    @DisplayName("Checks if a player is in Compatibility mode")
    void checksIfPlayerIsInCompatibilityMode() {
        LocalizationType expectedLocalizationType = LocalizationType.COMPATIBILITY;

        assertTrue(playerService.isInCompatibilityMode(expectedLocalizationType));
    }

    @Test
    @DisplayName("Throws PlayerAlreadyExistException when player with provided name already exists")
    void throwsExceptionOnSamePlayerName() {
        long playerId = 1L;
        String playerName = "PLAYER_NAME";
        LocalizationType localizationType = LocalizationType.ENGLISH;

        when(playerRepository.existsByName(playerName)).thenReturn(true);

        assertThrows(PlayerAlreadyExistException.class, () -> playerService.updatePlayerName(playerId, playerName));
        assertThrows(PlayerAlreadyExistException.class, () -> playerService.createPlayer(playerName, localizationType));

        verify(playerRepository, never()).save(any(Player.class));
    }

    @Test
    @DisplayName("Returns empty when no last selected player exists")
    void returnsEmptyWhenNoLastSelectedPlayerExists() {
        when(playerLastSelectedRepository.getLastSelectedPlayer()).thenReturn(Optional.empty());

        Optional<Player> actualPlayer = playerService.loadLastSelectedPlayer();

        assertTrue(actualPlayer.isEmpty());

        verify(playerLastSelectedRepository).getLastSelectedPlayer();
    }

    @Test
    @DisplayName("Does not update player name when name already exists")
    void doesNotUpdatePlayerNameWhenNameAlreadyExists() {
        long playerId = 1L;
        String playerName = "PLAYER_NAME";

        when(playerRepository.existsByName(playerName)).thenReturn(true);

        assertThrows(
                PlayerAlreadyExistException.class,
                () -> playerService.updatePlayerName(playerId, playerName)
        );

        verify(playerRepository, never()).updatePlayerName(anyLong(), anyString());
    }

    @Test
    @DisplayName("Turns compatibility mode on")
    void turnsCompatibilityModeOn() {
        long playerId = 1L;
        LocalizationType expectedLocalizationType = LocalizationType.COMPATIBILITY;

        LocalizationType actualLocalizationType = playerService.turnCompatibilityOn(playerId);

        assertEquals(expectedLocalizationType, actualLocalizationType);

        verify(playerConfigRepository).updateLocalization(playerId, expectedLocalizationType);
    }

    @Test
    @DisplayName("Returns false when only one player is registered")
    void returnsFalseWhenOnePlayerIsRegistered() {
        when(playerRepository.count()).thenReturn(1);

        assertFalse(playerService.isMultiplePlayersRegistered());
    }

    @Test
    @DisplayName("Returns false when no players are registered")
    void returnsFalseWhenNoPlayersAreRegistered() {
        when(playerRepository.count()).thenReturn(0);

        assertFalse(playerService.isMultiplePlayersRegistered());
    }

    @Test
    @DisplayName("Returns false when player is not in compatibility mode")
    void returnsFalseWhenPlayerIsNotInCompatibilityMode() {
        assertFalse(playerService.isInCompatibilityMode(LocalizationType.ENGLISH));
        assertFalse(playerService.isInCompatibilityMode(LocalizationType.RUSSIAN));
    }

    @Test
    @DisplayName("Returns false when localization type is null")
    void returnsFalseWhenLocalizationTypeIsNull() {
        assertFalse(playerService.isInCompatibilityMode(null));
    }
}
