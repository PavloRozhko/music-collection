package at.soundvault.katalog.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.Arguments;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class TitelRecordTest {
    static Stream<Arguments> validTitelValuees() {
        return Stream.of(
                Arguments.of("US-S1Z-24-00001", "Midnight Echo", 213),
                Arguments.of("DE-A2B-23-00417", "Neon Rain", 187),
                Arguments.of("GB-K9X-22-03052", "Paper Wings", 245)
        );
    }

    static Stream<Arguments> titelRecordWithInvalidISRCValue() {
        return Stream.of(
                Arguments.of("", "Midnight Echo", 213),
                Arguments.of(null, "Neon Rain", 187)
        );
    }

    static Stream<Arguments> titelRecordWithoutValidTitelValue() {
        return Stream.of(
                Arguments.of("US-S1Z-24-00001", null, 213),
                Arguments.of("DE-A2B-23-00417", "", 187)
        );
    }

    static Stream<Arguments> titelRecordWithoutValidDurationValue() {
        return Stream.of(
                Arguments.of("US-S1Z-24-00001", "Midnight Echo", 0),
                Arguments.of("DE-A2B-23-00417", "Neon Rain", -100),
                Arguments.of("GB-K9X-22-03052", "Paper Wings", -3)
        );
    }

    static Stream<Arguments> titelRecordWithExpectedFormatedTime() {
        return Stream.of(
                Arguments.of("US-S1Z-24-00001", "Midnight Echo", 213, "03:33"),
                Arguments.of("DE-A2B-23-00417", "Neon Rain", 187, "03:07"),
                Arguments.of("GB-K9X-22-03052", "Paper Wings", 245, "04:05")
        );
    }

    @ParameterizedTest(name = "Der Titel wurde erfolgreich hergestellt")
    @MethodSource("validTitelValuees")
    public void createValidTitel(String isrc, String title, int durationSec) {
        new TitelRecord(isrc, title, durationSec);
    }

    @ParameterizedTest(name = "Der Titel ohne valide ISRC Wert wurde nicht hergestellt")
    @MethodSource("titelRecordWithInvalidISRCValue")
    public void titelRecordThrowsIllegalArgumentExceptionInvalidISRC(String isrc, String title, int durationSec) {
        assertThrows(IllegalArgumentException.class, () -> new TitelRecord(isrc, title, durationSec));
    }

    @ParameterizedTest(name = "Der Titel ohne valide Title Wert wurde nicht hergestellt")
    @MethodSource("titelRecordWithoutValidTitelValue")
    public void titelRecordThrowsIllegalArgumentExceptionInvalidTitel(String isrc, String title, int durationSec) {
        assertThrows(IllegalArgumentException.class, () -> new TitelRecord(isrc, title, durationSec));
    }

    @ParameterizedTest(name = "Der Titel ohne valide Dauer Wert wurde nicht hergestellt")
    @MethodSource("titelRecordWithoutValidDurationValue")
    public void titelRecordThrowsIllegalArgumentExceptionInvalidDuration(String isrc, String title, int durationSec) {
        assertThrows(IllegalArgumentException.class, () -> new TitelRecord(isrc, title, durationSec));
    }

    @ParameterizedTest(name = "Die zurückgegebene formatierte Dauer entspricht der erwarteten")
    @MethodSource("titelRecordWithExpectedFormatedTime")
    public void returnedFormattedDurationMatchesExpectedValue(String isrc, String title, int durationSec, String expectedTime) {
        TitelRecord record = new TitelRecord(isrc, title, durationSec);
        assertEquals(expectedTime, record.getFormatedDuration());
    }
}
