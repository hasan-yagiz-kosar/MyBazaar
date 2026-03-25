public abstract class Electronic extends Item {
    protected String manufacturer;
    protected String brand;
    protected double maxVolt;
    protected double maxWatt;

    public Electronic(double price, String manufacturer, String brand, double maxVolt, double maxWatt) {
        super(price);
        this.manufacturer = manufacturer;
        this.brand = brand;
        this.maxVolt = maxVolt;
        this.maxWatt = maxWatt;
    }
}