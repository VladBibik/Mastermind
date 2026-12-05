package dev.bibikvlad.mastermind.input.parser.factory;

import dev.bibikvlad.mastermind.input.parser.ConsoleInputParser;
import dev.bibikvlad.mastermind.input.parser.WindowsConsoleInputParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ParserFactoryTest {
    @Test
    @DisplayName("Returns configured Windows console input parser when nativeConsoleAvailable parameter is true")
    void returnsConfiguredWindowsConsoleInputParser() {
        assertInstanceOf(WindowsConsoleInputParser.class, ParserFactory.create(true));
    }

    @Test
    @DisplayName("Returns configured console input parser when nativeConsoleAvailable parameter is false")
    void returnsConsoleInputParserWhenNativeConsoleAvailableIsFalse() {
        assertInstanceOf(ConsoleInputParser.class, ParserFactory.create(false));
    }
}
