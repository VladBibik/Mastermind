package dev.bibikvlad.mastermind.persistence.sqlite;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SQLiteTimestampParserTest {
    @Test
    @DisplayName("Should parse a valid SQLite timestamp")
    void shouldParseValidTimestamp() {
        String timestamp = "2026-12-31 23:45:30";
        LocalDateTime expected = LocalDateTime.of(2026, 12, 31, 23, 45, 30);

        LocalDateTime actual = SQLiteTimestampParser.parse(timestamp);

        assertEquals(expected, actual);
    }
}
