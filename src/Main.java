public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Ed Sheeren", "pop", 2018);
        Artist a2 = new Artist("Eminem", "rap", 2021);
        Artist invalidArtist = new Artist("   ", "", 1800);

        Song s1 = new Song("Shape of You", a1, 185);
        Song s2 = new Song("Without Me", a2, 200);
        Song s3 = new Song("ansodisco(Angsazhan)", a2, 180);
        Song s4 = new Song("Godzilla", a2, 200);
        Song invalidSong = new Song("", null, 99999);

        System.out.println("Invalid artist: " + invalidArtist);
        System.out.println("Invalid song:   " + invalidSong);
        System.out.println();

        Playlist p1 = new Playlist("Bump", 10);
        Playlist p2 = new Playlist("Dump", 5);

        p1.add(s1);
        p1.add(s2);
        p1.add(s3);
        p1.add(invalidSong);

        p2.add(s3);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();

        s1.like();
        s3.like();
        s3.like();
        s3.play();
        s3.like();

        p1.printReport();
        System.out.println();
        p2.printReport();
        System.out.println();

        int playsInP1 = p1.get(2).getPlays();
        int playsInP2 = p2.get(0).getPlays();
        System.out.println("Shared song plays in p1: " + playsInP1 + ", in p2: " + playsInP2);

        System.out.println("Most played in p1: " + p1.mostPlayed());
        System.out.println("moveUp(2) in p1: " + p1.moveUp(2));
        Song removed = p1.remove(3);
        System.out.println("Removed from p1: " + removed);
        p1.printReport();
        System.out.println();

        Song[] copy = p1.getSongs();
        Song expectedFirst = p1.get(0);
        copy[0] = null;
        System.out.println("getSongs() copy check (p1.get(0) unchanged): " + (p1.get(0) == expectedFirst));
    }
}
