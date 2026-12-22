public class Main {
    public static void main(String[] args) {
        Artist a1 = new Artist("Aru Nova", "pop", 2018);
        Artist a2 = new Artist("Dastan Beat", "hip-hop", 2020);
        Artist badArtist = new Artist("  ", "", 1850);

        Song s1 = new Song("Night Drive", a1, 185);
        Song s2 = new Song("Sunrise", a1, 210);
        Song s3 = new Song("Nurislam", a2, 160);
        Song s4 = new Song("Echoes", a2, 245);
        Song badSong = new Song(null, null, -50);

        System.out.println("bad artist: " + badArtist);
        System.out.println("bad song: " + badSong);
        System.out.println();

        Playlist p1 = new Playlist("Morning Chill", 5);
        p1.add(s1);
        p1.add(s2);
        p1.add(s3);

        Playlist p2 = new Playlist("Gym Mix", 5);
        p2.add(s1);
        p2.add(s4);

        p1.playAll();
        p1.playAll();
        p1.playAll();
        s1.like();
        s1.like();
        s2.like();

        p1.printReport();
        System.out.println();
        p2.printReport();
        System.out.println();

        System.out.println("s1 plays in p1: " + p1.get(0).getPlays());
        System.out.println("s1 plays in p2: " + p2.get(0).getPlays());

        p1.moveUp(2);
        System.out.println("after moveUp(2):");
        p1.printReport();

        Song removed = p1.remove(1);
        System.out.println("removed: " + removed.getTitle());
        p1.printReport();

        System.out.println("most played: " + p1.mostPlayed());

        Song[] copy = p1.getSongs();
        copy[0] = null;
        System.out.println("copy[0]=" + copy[0] + ", p1.get(0)=" + p1.get(0));
    }
}
