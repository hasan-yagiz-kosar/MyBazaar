public class SmartPhone extends Electronic {
    private String screenType;

    public SmartPhone(double price, String manufacturer, String brand, double maxVolt, double maxWatt, String screenType) {
        super(price, manufacturer, brand, maxVolt, maxWatt);
        this.screenType = screenType;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: SmartPhone\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nMax Volt: " + maxVolt + " V.\nMax Watt: " + maxWatt + " W.\nScreen Type: " + screenType + "\n---------------------------------";
    }
}