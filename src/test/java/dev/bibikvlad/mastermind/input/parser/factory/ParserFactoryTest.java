package dev.bibikvlad.mastermind.input.parser.factory;

import dev.bibikvlad.mastermind.input.parser.ConsoleInputParser;
import dev.bibikvlad.mastermind.input.parser.WindowsConsoleInputParser;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertInstanceOf;

public class ParserFactoryTest {
    @Test
    @DisplayName("Returns WindowsConsoleInputParser when native console is available")
    void returnsWindowsConsoleInputParserWhenNativeConsoleIsAvailable() {
        assertInstanceOf(WindowsConsoleInputParser.class, ParserFactory.create(true));
    }

    @Test
    @DisplayName("Returns ConsoleInputParser when native console is unavailable")
    void returnsConsoleInputParserWhenNativeConsoleIsUnavailable() {
        assertInstanceOf(ConsoleInputParser.class, ParserFactory.create(false));
    }
}
