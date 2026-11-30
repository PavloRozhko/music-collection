package at.soundvault.katalog.model;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;


public class AlbumRecordTest {
    // Valid data to crate an album record
    // 645 - expected value obtained by summing the values of each record duration TitelRecord
    static Stream<Arguments> validAlbumRecordValuees() {
        return Stream.of(
                Arguments.of(
                        "ALB-0001", "Midnight Echo", "The Neon Foxes", 2024, List.of(
                                new TitelRecord("US-S1Z-24-00001", "Midnight Echo", 213),
                                new TitelRecord("US-S1Z-24-00002", "Neon Rain", 187),
                                new TitelRecord("US-S1Z-24-00003", "Paper Wings", 245)), 645)
        );
    }

    // Data with publication year that out of range
    static Stream<Arguments> albumsWithPublicationsYearOutOfRange() {
        return Stream.of(
                Arguments.of(
                        "ALB-0001", "Midnight Echo", "The Neon Foxes", 1899, List.of(
                                new TitelRecord("US-S1Z-24-00001", "Midnight Echo", 213))),
                Arguments.of(
                        "ALB-0001", "Noon Echo", "The Blue Wolfs", 2500, List.of(
                                new TitelRecord("US-S1Z-24-00002", "The Blue Wolfs", 187)))
        );
    }

    // Data with null value instead of ArrayList
    static Stream<Arguments> albumWithNullValueInsteadList() {
        return Stream.of(
                Arguments.of("ALB-0001", "Midnight Echo", "The Neon Foxes", 2024, null));
    }

    @ParameterizedTest(name = "Der Album wurde erfolgreich hergestellt.")
    @MethodSource({"validAlbumRecordValuees"})
    public void createValidAlbumRecord(String albumId, String albumTitle, String interpret, int publicationYear, List<TitelRecord> titelRecords) {
        new AlbumRecord(albumId, albumTitle, interpret, publicationYear, titelRecords);
    }

    @ParameterizedTest(name = "Die Gesamtlaufzeit des Albums entspricht den Erwartungen.")
    @MethodSource({"validAlbumRecordValuees"})
    public void returnedTotalDurationMatchesExpectedValue(String albumId, String albumTitle, String interpret, int publicationYear,
                                                          List<TitelRecord> titelRecords, int expectedTotalDuration) {
        AlbumRecord album = new AlbumRecord(albumId, albumTitle, interpret, publicationYear, titelRecords);
        assertEquals(expectedTotalDuration, album.getTotalDurationSecond());
    }

    @ParameterizedTest(name = "Die Albums mit falsches Erscheinungsjahr wurde nicht hergestellt.")
    @MethodSource("albumsWithPublicationsYearOutOfRange")
    public void albumRecordWithPublicationYearOutOfRangeThrowsIllegalArgumentException(String albumId, String albumTitle, String interpret,
                                                                                       int publicationYear, List<TitelRecord> titelRecords) {
        assertThrows(IllegalArgumentException.class, () -> new AlbumRecord(albumId, albumTitle, interpret, publicationYear, titelRecords));
    }

    @ParameterizedTest(name = "Null-Wert wurde in eine leere Liste umgewandelt.")
    @MethodSource("albumWithNullValueInsteadList")
    public void nullConvertedToEmptyList(String albumId, String albumTitle, String interpret, int publicationYear, List<TitelRecord> titelRecords){
        AlbumRecord album = new AlbumRecord(albumId, albumTitle, interpret, publicationYear, titelRecords);
        assertNotNull(album.titleList());
        assertTrue(album.titleList().isEmpty());
    }

    @ParameterizedTest(name = "Die Spieldauer des Albums ohne Songs beträgt 0.")
    @MethodSource("albumWithNullValueInsteadList")
    public void albumDurationExcludingSongsIs0(String albumId, String albumTitle, String interpret, int publicationYear, List<TitelRecord> titelRecords){
        AlbumRecord album = new AlbumRecord(albumId, albumTitle, interpret, publicationYear, titelRecords);
        assertEquals(0, album.getTotalDurationSecond());
    }

    @ParameterizedTest(name = "Die Liste bleibt unverändert.")
    @MethodSource("albumWithNullValueInsteadList")
    public void attemptToChangeListThrowsUnsupportedOperationException(String albumId, String albumTitle, String interpret, int publicationYear, List<TitelRecord> titelRecords){
        AlbumRecord album = new AlbumRecord(albumId, albumTitle, interpret, publicationYear, titelRecords);
        assertThrows(UnsupportedOperationException.class, () -> album.titleList().add(new TitelRecord("US-S1Z-24-00001", "Midnight Echo", 213)));
    }
}
