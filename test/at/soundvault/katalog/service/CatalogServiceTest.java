package at.soundvault.katalog.service;

import at.soundvault.katalog.model.AlbumRecord;
import at.soundvault.katalog.model.TitelRecord;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CatalogServiceTest {
    // Valid Album record
    // 212 - number of seconds to filter songs, 2 - expected number of songs after filter
    // 246 - number of seconds to get leer list
    static Stream<Arguments> validAlbumRecord() {
        return Stream.of(
                Arguments.of(
                        new AlbumRecord("ALB-0001", "Midnight Echo", "The Neon Foxes", 2024, List.of(
                                new TitelRecord("US-S1Z-24-00001", "Midnight Echo", 213),
                                new TitelRecord("US-S1Z-24-00002", "Neon Rain", 187),
                                new TitelRecord("US-S1Z-24-00003", "Paper Wings", 245),
                                new TitelRecord("US-S1Z-24-00004", "Paper Pigs", 212),
                                new TitelRecord("US-S1Z-24-00005", "Paper Horses", 105))
                        ), 212, 2, 246
                )
        );
    }

    // Valid Album record with null instead of title record
    static Stream<Arguments> albumWithNullValueInsteadList() {
        return Stream.of(
                Arguments.of(new AlbumRecord("ALB-0001", "Midnight Echo", "The Neon Foxes", 2024, null), 105)
        );
    }

    @ParameterizedTest(name = "Die Menge des gefilterten Titles, deren Länge größer als {1} Sekunden ist, beträgt {2}.")
    @MethodSource({"validAlbumRecord"})
    public void returnNewListWithExpectedQuantityOfTracksWhoseDurationIsLongerThanDetermine(AlbumRecord albumRecord, int mimSeconds, int expectedQuantity) {
        List<TitelRecord> newList = CatalogService.findTitleWithExcessLength(albumRecord, mimSeconds);
        assertEquals(expectedQuantity, newList.size());
    }

    @ParameterizedTest(name = "Die Menge des gefilterten Titles beträgt 0.")
    @MethodSource({"validAlbumRecord"})
    public void returnEmptyListOfTracksIfDurationOfEachTrackLessThanDetermine(AlbumRecord albumRecord, int mimSeconds, int expectedQuantity, int maxSeconds) {
        List<TitelRecord> newList = CatalogService.findTitleWithExcessLength(albumRecord, maxSeconds);
        assertEquals(0, newList.size());
    }

    @ParameterizedTest(name = "Die Menge des gefilterten Titles beträgt 0.")
    @MethodSource({"albumWithNullValueInsteadList"})
    public void returnEmptyListOfTracksIfTheListIsNull(AlbumRecord albumRecord, int mimSeconds) {
        List<TitelRecord> newList = CatalogService.findTitleWithExcessLength(albumRecord, mimSeconds);
        assertEquals(0, newList.size());
    }
}
