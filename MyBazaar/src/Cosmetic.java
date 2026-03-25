public abstract class Cosmetic extends Item {
    protected String manufacturer;
    protected String brand;
    protected int expirationYear;
    protected double weight;
    protected boolean isOrganic;

    public Cosmetic(double price, String manufacturer, String brand, boolean isOrganic, int expirationYear, double weight) {
        super(price);
        this.manufacturer = manufacturer;
        this.brand = brand;
        this.isOrganic = isOrganic;
        this.expirationYear = expirationYear;
        this.weight = weight;
    }
}