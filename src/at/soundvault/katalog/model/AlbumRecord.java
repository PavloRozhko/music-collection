package at.soundvault.katalog.model;

import java.time.LocalDateTime;
import java.util.List;

public record AlbumRecord(String albumId, String title, String interpret, int publicationYear,
                          List<TitelRecord> titleList) {
    static int CURRENT_YEAR = LocalDateTime.now().getYear();
    static final int MIN_PUBLICATION_YEAR = 1900;

    public AlbumRecord {
        // Check that publication year not out of range
        if (publicationYear < MIN_PUBLICATION_YEAR || publicationYear > CURRENT_YEAR) {
            throw new IllegalArgumentException(String.format("Erscheinungsjahr muss zwischen %d und %d liegen!", MIN_PUBLICATION_YEAR, CURRENT_YEAR));
        }

        // If list equal null, sets an empty list
        if (titleList == null) {
            titleList = List.of();
        }

        // Makes a defensive copy of title list
        titleList = List.copyOf(titleList);
    }

    public int getTotalDurationSecond() {
        int totalDuration = 0;
        for (TitelRecord title : titleList) {
            totalDuration += title.durationSec();
        }
        return totalDuration;
    }
}
