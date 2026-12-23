public class Main {
    public static void main(String[] args){
        System.out.println("Artists and songs");
        Artist nova = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo","rock",2009);
        System.out.println(nova);
        System.out.println(steppe);
        System.out.println("Aru Nova active in 2017: " + nova.isActiveIn(2017));
        System.out.println("Aru Nova active in 2020: " + nova.isActiveIn(2020));

        Song lights = new Song("City Lights", nova, 185);
        Song rain = new Song("Summer Rain", nova, 214);
        Song road = new Song("Long Road", steppe, 247);
        Song mine = new Song("Dinmukhamet", steppe, 200);
        System.out.println("Same artist object: "+(lights.getArtist()==rain.getArtist()));

        System.out.println();
        System.out.println("Invalid data");
        Artist badArtist = new Artist("  ", null, 1500);
        Song badSong = new Song(null, null, -5);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println();
        System.out.println("Two playlists sharing one song");
        Playlist morning = new Playlist("Morning",5);
        morning.add(lights);
        morning.add(rain);
        morning.add(mine);

        Playlist trip = new Playlist("Road trip",10);
        trip.add(road);
        trip.add(lights);
        System.out.println("Add the same song again: "+trip.add(lights));

        morning.playAll();
        morning.playAll();
        trip.playAll();

        lights.like();
        lights.like();
        road.like();
        System.out.println("Second like for Long Road after one play: " + road.like());

        morning.printReport();
        System.out.println();
        trip.printReport();

        System.out.println();
        System.out.println("The shared song is one object");
        System.out.println("Plays in Morning:   "+ morning.get(0).getPlays());
        System.out.println("Plays in Road trip: "+ trip.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(0) == trip.get(1)));
        System.out.println("Like rate of City Lights: " + String.format("%.2f", lights.likeRate()));

        System.out.println();
        System.out.println("mostPlayed, moveUp, remove");
        System.out.println("Most played in Road trip: " + trip.mostPlayed());
        System.out.println("moveUp(2): " +morning.moveUp(2));
        System.out.println("moveUp(0): " +morning.moveUp(0));
        morning.printReport();
        System.out.println("Removed: " + morning.remove(0));
        System.out.println("remove(99): "+morning.remove(99));
        morning.printReport();

        System.out.println();
        System.out.println("=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change: "+ copy[0]);
        System.out.println("Playlist still has: " +morning.get(0));
    }
}
