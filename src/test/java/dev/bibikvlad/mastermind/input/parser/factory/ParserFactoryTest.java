package dev.bibikvlad.mastermind.input.parser.factory;

import dev.bibikvlad.mastermind.input.parser.ConsoleInputParser;
import dev.bibikvlad.mastermind.input.parser.WindowsConsoleInputParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ParserFactoryTest {
    @Test
    @DisplayName("Returns configured Windows console input parser when nativeConsoleAvailable parameter is true")
    void returnsConfiguredWindowsConsoleInputParser() {
        assertEquals(WindowsConsoleInputParser.class, ParserFactory.create(true).getClass());
    }

    @Test
    @DisplayName("Returns configured console input parser when nativeConsoleAvailable parameter is false")
    void returnsConsoleInputParserWhenNativeConsoleAvailableIsFalse() {
        assertEquals(ConsoleInputParser.class, ParserFactory.create(false).getClass());
    }
}
