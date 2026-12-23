public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        testNormal();
        testBoundary();
        testInvalid();
        testCopy();

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    private static void testNormal() {
        System.out.println("--- Normal cases ---");
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        check("artist toString with a year", artist.toString().equals("Aru Nova (pop, since 2018)"));

        Song a = new Song("A", artist, 185);
        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 100);
        check("duration of 185 seconds is 3:05", a.duration().equals("3:05"));

        a.play();
        a.play();
        a.like();
        check("likeRate is 0.5 for 1 like and 2 plays", a.likeRate() == 0.5);

        Playlist p = new Playlist("Test", 5);
        p.add(a);
        p.add(b);
        p.add(c);
        check("totalSeconds adds all lengths", p.totalSeconds() == 345);
        check("moveUp swaps two songs", p.moveUp(2) && p.get(1) == c && p.get(2) == b);

        Song removed = p.remove(0);
        check("remove returns the song and leaves no gap",
                removed == a && p.getCount() == 2 && p.get(0) == c && p.get(1) == b);

        Playlist other = new Playlist("Other", 5);
        other.add(b);
        other.playAll();
        check("a shared song has the same plays in both playlists",
                p.get(1).getPlays() == 1 && other.get(0).getPlays() == 1);
    }

    private static void testBoundary() {
        System.out.println("--- Boundary cases ---");
        check("years 1900 and 2026 are kept",
                new Artist("A", "pop", 1900).getDebutYear() == 1900
                        && new Artist("A", "pop", 2026).getDebutYear() == 2026);
        check("years 1899 and 2027 become 0",
                new Artist("A", "pop", 1899).getDebutYear() == 0
                        && new Artist("A", "pop", 2027).getDebutYear() == 0);
        check("lengths 1 and 3600 are kept",
                new Song("A", null, 1).getSeconds() == 1 && new Song("A", null, 3600).getSeconds() == 3600);
        check("lengths 0 and 3601 become 0",
                new Song("A", null, 0).getSeconds() == 0 && new Song("A", null, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1 and 101 becomes 100",
                new Playlist("A", 0).getCapacity() == 1 && new Playlist("A", 101).getCapacity() == 100);

        Song first = new Song("First", null, 10);
        Song second = new Song("Second", null, 20);
        Playlist p = new Playlist("Small", 2);
        check("mostPlayed is null in an empty playlist", p.mostPlayed() == null);
        p.add(first);
        p.add(second);
        check("add to a full playlist returns false", !p.add(new Song("Third", null, 30)) && p.getCount() == 2);
        check("mostPlayed returns the first song on a tie", p.mostPlayed() == first);
        check("remove works on the last song of a full playlist",
                p.remove(1) == second && p.getCount() == 1 && p.get(1) == null);

        Song liked = new Song("Liked", null, 10);
        liked.play();
        check("only one like per play", liked.like() && !liked.like() && liked.getLikes() == 1);
    }

    private static void testInvalid() {
        System.out.println("--- Invalid cases ---");
        Artist unknown = new Artist(null, "  ", 0);
        check("bad artist values become unknown", unknown.toString().equals("Unknown artist (other)"));
        check("isActiveIn is false for an unknown year", !unknown.isActiveIn(2020));

        Song bad = new Song("", null, -5);
        check("bad song values become unknown",
                bad.getTitle().equals("Untitled")
                        && bad.getArtist().getName().equals("Unknown artist")
                        && bad.duration().equals("-:--"));
        check("like without plays returns false and likeRate is 0.0", !bad.like() && bad.likeRate() == 0.0);

        Playlist p = new Playlist(null, 3);
        check("null playlist name becomes New playlist", p.getName().equals("New playlist"));
        check("add null returns false", !p.add(null));
        p.add(bad);
        check("add the same song twice returns false", !p.add(bad) && p.getCount() == 1);
        check("get and remove with a bad index return null",
                p.get(-1) == null && p.get(1) == null && p.remove(-1) == null && p.remove(1) == null);
        check("moveUp with a bad index returns false", !p.moveUp(0) && !p.moveUp(1) && !p.moveUp(-1));
    }

    private static void testCopy() {
        System.out.println("--- Copy of the array ---");
        Song a = new Song("A", null, 10);
        Playlist p = new Playlist("Copy", 5);
        p.add(a);
        Song[] copy = p.getSongs();
        check("getSongs has length count and the same objects", copy.length == 1 && copy[0] == a);
        copy[0] = null;
        check("changing the getSongs array does not change the playlist", p.get(0) == a);
    }
}
