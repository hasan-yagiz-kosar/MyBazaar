public class TV extends Electronic {
    private double screenSize;

    public TV(double price, String manufacturer, String brand, double maxVolt, double maxWatt, double screenSize) {
        super(price, manufacturer, brand, maxVolt, maxWatt);
        this.screenSize = screenSize;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: TV\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nMax Volt: " + maxVolt + " V.\nMax Watt: " + maxWatt + " W.\nScreen size: " + screenSize + "\n---------------------------------";
    }
}