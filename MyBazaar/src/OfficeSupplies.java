public abstract class OfficeSupplies extends Item {
    protected String releaseYear;
    protected String coverTitle;

    public OfficeSupplies(double price, String releaseYear, String coverTitle) {
        super(price);
        this.releaseYear = releaseYear;
        this.coverTitle = coverTitle;
    }
}