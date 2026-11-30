package at.soundvault.katalog.service;

import at.soundvault.katalog.model.AlbumRecord;
import at.soundvault.katalog.model.TitelRecord;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CatalogService {
    public static void printAlbumDetails(AlbumRecord album) {
        System.out.printf("Album Details:\nTitel: %s\nInterpret: %s\nErscheinungsjahr: %d\n",
                album.title(), album.interpret(), album.publicationYear());
        for (int i = 0; i < album.titleList().size(); i++) {
            System.out.printf("%d. %s - %s\n", i + 1,
                    album.titleList().get(i).title(), album.titleList().get(i).getFormatedDuration());
        }
        System.out.printf("Die Gesamtdauer des Albums: %s.\n\n", TitelRecord.getFormatedDuration(album.getTotalDurationSecond()));
    }


    public static List<TitelRecord> findTitleWithExcessLength(AlbumRecord album, int minSeconds) {
        List<TitelRecord> newList = new ArrayList<>();
        for (TitelRecord record : album.titleList()) {
            if (record.durationSec() > minSeconds) {
                newList.add(record);
            }
        }

        newList.sort(Comparator.comparingInt(TitelRecord::durationSec).reversed());

        return newList;
    }
}
