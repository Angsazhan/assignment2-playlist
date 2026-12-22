public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("[PASS] " + name);
        } else {
            failed++;
            System.out.println("[FAIL] " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Eminem", "rap", 2008);
        check("Artist normal fields",
                artist.getName().equals("Eminem")
                        && artist.getGenre().equals("rap")
                        && artist.getDebutYear() == 2008);
        check("Artist isActiveIn normal",
                artist.isActiveIn(2026) && !artist.isActiveIn(2007));

        Song song = new Song("Track One", artist, 185);
        song.play();
        check("Song duration, play and first like",
                song.duration().equals("3:05")
                        && song.getPlays() == 1
                        && song.like()
                        && song.getLikes() == 1);

        Artist minYear = new Artist("Min", "jazz", 1900);
        Artist maxYear = new Artist("Max", "rock", 2026);
        check("Artist debutYear boundaries (1900, 2026)",
                minYear.getDebutYear() == 1900 && maxYear.getDebutYear() == 2026);

        Playlist capLow = new Playlist("Low", 0);
        Playlist capHigh = new Playlist("High", 500);
        check("Playlist capacity clamping (1..100)",
                capLow.getCapacity() == 1 && capHigh.getCapacity() == 100);

        Song edgeSong = new Song("Edge", artist, 3600);
        edgeSong.play();
        edgeSong.like();
        check("Song max seconds, likeRate == 1.0, duplicate like blocked",
                edgeSong.getSeconds() == 3600
                        && edgeSong.likeRate() == 1.0
                        && !edgeSong.like());

        Artist badArtist = new Artist(null, "   ", 1899);
        check("Artist invalid fallbacks",
                badArtist.getName().equals("Unknown artist")
                        && badArtist.getGenre().equals("other")
                        && badArtist.getDebutYear() == 0
                        && !badArtist.isActiveIn(2026));

        Song badSong = new Song("", null, 0);
        check("Song invalid fallbacks",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.duration().equals("-:--")
                        && badSong.likeRate() == 0.0);

        Playlist pl = new Playlist("Test", 3);
        check("Playlist rejects null, duplicate and bad indices",
                pl.add(song)
                        && !pl.add(null)
                        && !pl.add(song)
                        && pl.get(-1) == null
                        && pl.remove(5) == null
                        && !pl.moveUp(0));

        pl.add(edgeSong);
        Song[] snapshot = pl.getSongs();
        snapshot[0] = null;
        check("getSongs() returns defensive copy", pl.get(0) == song);

        check("mostPlayed() tie-break picks first", pl.mostPlayed() == song);
        check("moveUp() and remove() keep array compact",
                pl.moveUp(1)
                        && pl.get(0) == edgeSong
                        && pl.remove(0) == edgeSong
                        && pl.getCount() == 1
                        && pl.get(0) == song);

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}