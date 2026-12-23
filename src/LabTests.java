public class LabTests {
    private static int passed = 0;
    private static int failed = 0;
    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: "+name);
        } else {
            failed++;
            System.out.println("FAIL: "+name);
        }
    }
    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        System.out.println("Normal cases");
        check("artist toString", artist.toString().equals("Aru Nova (pop, since 2018)"));
        Song song = new Song("City Lights", artist, 185);
        check("duration of 185 seconds is 3:05", song.duration().equals("3:05"));
        song.play();
        song.play();
        song.like();
        check("likeRate is a double: 1 like / 2 plays = 0.5", song.likeRate() == 0.5);
        Song a = new Song("A", artist, 100);
        Song b = new Song("B", artist, 200);
        Song c = new Song("C", artist, 300);
        Playlist list = new Playlist("Test", 3);
        list.add(a);
        list.add(b);
        list.add(c);
        check("totalSeconds is the sum", list.totalSeconds() == 600);
        check("moveUp swaps with the previous song",
                list.moveUp(1) && list.get(0) == b && list.get(1) == a);
        Song removed = list.remove(0);
        check("remove returns the song and leaves no gap",
                removed == b && list.getCount() == 2 && list.get(0) == a
                        && list.get(1) == c && list.get(2) == null);

        c.play();
        check("mostPlayed finds the song", list.mostPlayed() == c);

        System.out.println("--- Boundary cases ---");
        check("years 1900 and 2026 are kept",
                new Artist("X", "pop", 1900).getDebutYear() == 1900
                        && new Artist("X", "pop", 2026).getDebutYear() == 2026);
        check("years 1899 and 2027 become 0",
                new Artist("X", "pop", 1899).getDebutYear() == 0
                        && new Artist("X", "pop", 2027).getDebutYear() == 0);
        check("lengths 1 and 3600 are kept, 3601 becomes 0",
                new Song("X", artist, 1).getSeconds() == 1
                        && new Song("X", artist, 3600).getSeconds() == 3600
                        && new Song("X", artist, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1, 101 becomes 100",
                new Playlist("X", 0).getCapacity() == 1
                        && new Playlist("X", 101).getCapacity() == 100);

        Playlist small = new Playlist("Small", 1);
        small.add(a);
        check("add to a full playlist is false", !small.add(b) && small.getCount() == 1);

        Playlist tie = new Playlist("Tie", 2);
        Song first = new Song("First", artist, 10);
        Song second = new Song("Second", artist, 10);
        tie.add(first);
        tie.add(second);
        check("mostPlayed returns the first on a tie", tie.mostPlayed() == first);
        check("moveUp(0) and moveUp(count) are false", !tie.moveUp(0) && !tie.moveUp(2));

        System.out.println("--- Invalid cases ---");
        Artist badArtist = new Artist(null, "  ", -1);
        check("bad artist gets unknown values",
                badArtist.toString().equals("Unknown artist (other)") && !badArtist.isActiveIn(2020));

        Song badSong = new Song("", null, -5);
        check("bad song gets unknown values",
                badSong.getTitle().equals("Untitled")
                        && badSong.getArtist().getName().equals("Unknown artist")
                        && badSong.duration().equals("-:--"));
        check("like without a play is false", !badSong.like() && badSong.getLikes() == 0);
        check("likeRate without plays is 0.0", badSong.likeRate() == 0.0);

        Playlist p = new Playlist(null, 5);
        check("null playlist name becomes New playlist", p.getName().equals("New playlist"));
        check("add(null) is false", !p.add(null) && p.getCount() == 0);
        p.add(a);
        check("adding the same object twice is false", !p.add(a) && p.getCount() == 1);
        check("bad index gives null",
                p.get(-1) == null && p.get(1) == null && p.remove(-1) == null && p.remove(1) == null);
        check("mostPlayed of an empty playlist is null", new Playlist("Empty", 3).mostPlayed() == null);

        System.out.println("--- Copy check ---");
        Song[] copy = p.getSongs();
        copy[0] = null;
        check("changing the getSongs() array does not change the playlist",
                copy.length == 1 && p.get(0) == a && p.getSongs() != p.getSongs());

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }
}
