public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2005);
        System.out.println(aru);
        System.out.println(steppe);
        System.out.println("Aru Nova active in 2017: " + aru.isActiveIn(2017));
        System.out.println("Aru Nova active in 2020: " + aru.isActiveIn(2020));

        System.out.println();
        System.out.println("=== Songs ===");
        Song dmitry = new Song("Dmitry", aru, 185);
        Song lights = new Song("City Lights", aru, 214);
        Song wind = new Song("Wind Road", steppe, 242);
        Song night = new Song("Last Night Bus", steppe, 199);
        System.out.println(dmitry);
        System.out.println(lights);
        System.out.println(wind);
        System.out.println(night);
        System.out.println("Dmitry and City Lights have the same artist object: "
                + (dmitry.getArtist() == lights.getArtist()));

        System.out.println();
        System.out.println("=== Invalid artist and invalid song ===");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song(null, null, -10);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println();
        System.out.println("=== Two playlists with one shared song (Dmitry) ===");
        Playlist morning = new Playlist("Morning", 5);
        Playlist road = new Playlist("Road trip", 3);
        morning.add(dmitry);
        morning.add(lights);
        morning.add(wind);
        road.add(night);
        road.add(dmitry);
        System.out.println(morning);
        System.out.println(road);
        System.out.println("Add Dmitry to Morning again: " + morning.add(dmitry));

        System.out.println();
        System.out.println("=== Playing and liking ===");
        System.out.println("Like before any play: " + dmitry.like());
        morning.playAll();
        morning.playAll();
        road.playAll();
        System.out.println("Like Dmitry: " + dmitry.like());
        System.out.println("Like Dmitry: " + dmitry.like());
        System.out.println("Like Wind Road: " + wind.like());
        System.out.println("Like rate of Dmitry: " + dmitry.likeRate());
        System.out.println();
        morning.printReport();
        System.out.println();
        road.printReport();

        System.out.println();
        System.out.println("=== The shared song is one object ===");
        System.out.println("Dmitry plays in Morning: " + morning.get(0).getPlays());
        System.out.println("Dmitry plays in Road trip: " + road.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == road.get(1)));

        System.out.println();
        System.out.println("=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played in Morning: " + morning.mostPlayed());
        System.out.println("Move song 3 up: " + morning.moveUp(2));
        System.out.println("Move song 1 up: " + morning.moveUp(0));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        System.out.println("Remove with a bad index: " + morning.remove(10));
        morning.printReport();

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change: " + copy[0]);
        System.out.println("First song in Morning: " + morning.get(0));
    }
}
