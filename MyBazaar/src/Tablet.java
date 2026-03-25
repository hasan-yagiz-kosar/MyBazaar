public class Tablet extends Computer {
    private String dimensions;

    public Tablet(double price, String manufacturer, String brand, double maxVolt, double maxWatt, String operatingSystem, String cpuType, int ramCapacity, int hddCapacity, String dimensions) {
        super(price, manufacturer, brand, maxVolt, maxWatt, operatingSystem, cpuType, ramCapacity, hddCapacity);
        this.dimensions = dimensions;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: Tablet\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nMax Volt: " + maxVolt + " V.\nMax Watt: " + maxWatt + " W.\nOperating System: " + operatingSystem + "\nCPU Type: " + cpuType + "\nRAM Capacity: " + ramCapacity + " GB\nHDD Capacity: " + hddCapacity + " GB\nDimensions: " + dimensions + "\n---------------------------------";
    }
}