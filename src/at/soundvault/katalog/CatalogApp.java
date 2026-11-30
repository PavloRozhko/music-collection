package at.soundvault.katalog;

import at.soundvault.katalog.model.AlbumRecord;
import at.soundvault.katalog.model.TitelRecord;
import at.soundvault.katalog.service.CatalogService;

import java.util.ArrayList;
import java.util.List;

public class CatalogApp {
    public static void main(String[] args) {
        List<TitelRecord> titleList = new ArrayList<>();
        List <TitelRecord> filteredList = new ArrayList<>();

        titleList.add(new TitelRecord("US-S1Z-24-00001", "Midnight Echo", 213));
        titleList.add(new TitelRecord("US-S1Z-24-00002", "Neon Rain", 187));
        titleList.add(new TitelRecord("US-S1Z-24-00003", "Paper Wings", 245));
        titleList.add(new TitelRecord("US-S1Z-24-00004", "Glass Horizon", 201));
        titleList.add(new TitelRecord("US-S1Z-24-00005", "Velvet Static", 176));
        titleList.add(new TitelRecord("US-S1Z-24-00006", "Last Train Home", 268));
        titleList.add(new TitelRecord("US-S1Z-24-00007", "Golden Hour Blues", 192));
        titleList.add(new TitelRecord("US-S1Z-24-00008", "Afterglow", 290));
        titleList.add(new TitelRecord("US-S1Z-24-00009", "Silent Parade", 259));
        AlbumRecord albumRecord = new AlbumRecord("ALB-0001", "Midnight Echo", "The Neon Foxes", 2024, titleList);
        CatalogService.printAlbumDetails(albumRecord);
        filteredList = CatalogService.findTitleWithExcessLength(albumRecord, 240);

        System.out.println("Gefilterte Kompositionen:");
        for (TitelRecord record : filteredList) {
            System.out.println(record.title() + " " + record.getFormatedDuration());
        }
        System.out.println();

        try{
            new TitelRecord("US-S1Z-24-00009", "Neon sky", -1);
        } catch(IllegalArgumentException e){
            System.err.println(e.getMessage());
        }

        try{
            new AlbumRecord("ALB-0002",  "Midnight Echo", "The Neon Foxes", 2550, null);
        } catch (IllegalArgumentException e){
            System.err.println(e.getMessage());
        }
    }
}
