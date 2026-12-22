public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean ok) {
        if (ok) {
            System.out.println("OK " + name);
            passed++;
        } else {
            System.out.println("FAIL " + name);
            failed++;
        }
    }

    public static void main(String[] args) {
        Artist a = new Artist("Aru Nova", "pop", 2018);
        check("active 2020", a.isActiveIn(2020));

        Song s1 = new Song("Track 1", a, 185);
        check("duration 185", s1.duration().equals("3:05"));

        s1.play();
        s1.play();
        s1.like();
        check("likeRate 0.5", Math.abs(s1.likeRate() - 0.5) < 0.0001);

        Artist aEdge = new Artist("Old", "jazz", 1900);
        check("year 1900", aEdge.getDebutYear() == 1900);

        Song sEdge = new Song("Short", a, 1);
        check("sec 1", sEdge.duration().equals("0:01"));

        Playlist pCap = new Playlist("Big", 500);
        check("cap 100", pCap.getCapacity() == 100);

        Artist aBad = new Artist("", null, 2050);
        check("bad artist", aBad.getName().equals("Unknown artist")
                && aBad.getGenre().equals("other")
                && aBad.getDebutYear() == 0);

        Song sBad = new Song(" ", null, 0);
        check("bad song", sBad.duration().equals("-:--")
                && sBad.getArtist().getName().equals("Unknown artist"));

        check("like without plays", !sBad.like());

        Playlist p = new Playlist("Test", 2);
        p.add(s1);
        check("dup song", !p.add(s1));
        check("moveUp 0", !p.moveUp(0));

        Song[] arr = p.getSongs();
        arr[0] = null;
        check("copy check", p.get(0) == s1);

        System.out.println("passed=" + passed + " failed=" + failed);
    }
}
