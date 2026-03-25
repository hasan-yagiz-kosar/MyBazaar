public class CDDVD extends OfficeSupplies {
    private String composer;
    private String songs;

    public CDDVD(double price, String releaseYear, String coverTitle, String composer, String songs) {
        super(price, releaseYear, coverTitle);
        this.composer = composer;
        this.songs = songs;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: CDDVD\nItem ID: " + id + "\nPrice: " + price + " $\nRelease Date: " + releaseYear + "\nTitle: " + coverTitle + "\nComposer: " + composer + "\nSongs: " + songs +"\n---------------------------------";
    }
}