public class Desktop extends Computer {
    private String boxColor;

    public Desktop(double price, String manufacturer, String brand, double maxVolt, double maxWatt, String operatingSystem, String cpuType, int ramCapacity, int hddCapacity, String boxColor) {
        super(price, manufacturer, brand, maxVolt, maxWatt, operatingSystem, cpuType, ramCapacity, hddCapacity);
        this.boxColor = boxColor;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: Desktop\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nMax Volt: " + maxVolt + " V.\nMax Watt: " + maxWatt + " W.\nOperating System: " + operatingSystem + "\nCPU Type: " + cpuType + "\nRAM Capacity: " + ramCapacity + " GB\nHDD Capacity: " + hddCapacity + " GB\nBox Color: " + boxColor + "\n---------------------------------";
    }
}