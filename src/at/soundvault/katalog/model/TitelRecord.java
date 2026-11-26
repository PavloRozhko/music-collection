package at.soundvault.katalog.model;

public record TitelRecord (String isrc, String title, int durationSec) {
    public static final int SECONDS_PER_MINUTE = 60;

    public TitelRecord {
        // Check that isrc is not null and is not an empty string
        if(isrc == null || isrc.isEmpty()){
            throw new IllegalArgumentException("ISRC darf weder leer noch null sein.\n");
        }

        // Check that titel is not null and is not an empty string
        if(title == null || title.isEmpty()){
            throw new IllegalArgumentException("Titel darf weder leer noch null sein.\n");
        }

        // Check that duration time is not 0 or less
        if (durationSec <= 0) {
            throw new IllegalArgumentException("Dauer darf nicht 0 oder weniger sein.\n");
        }
    }
}
