package dev.bibikvlad.mastermind.persistence.sqlite;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SQLiteTimestampParserTest {
    @Test
    @DisplayName("Should parse a valid SQLite timestamp")
    void shouldParseValidTimestamp() {
        String timestamp = "2026-12-31 23:45:30";
        LocalDateTime expected = LocalDateTime.of(2026, 12, 31, 23, 45, 30);

        LocalDateTime actual = SQLiteTimestampParser.parse(timestamp);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Should throw DateTimeParseException when timestamp has an invalid format")
    void shouldThrowExceptionWhenTimestampHasInvalidFormat() {
        String timestamp = "31-12-2026 23:45:30";

        assertThrows(DateTimeParseException.class, () -> SQLiteTimestampParser.parse(timestamp));
    }
}
