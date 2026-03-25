public class Laptop extends Computer {
    private boolean hdmiSupport;

    public Laptop(double price, String manufacturer, String brand, double maxVolt, double maxWatt, String operatingSystem, String cpuType, int ramCapacity, int hddCapacity, boolean hdmiSupport) {
        super(price, manufacturer, brand, maxVolt, maxWatt, operatingSystem, cpuType, ramCapacity, hddCapacity);
        this.hdmiSupport = hdmiSupport;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: Laptop\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nMax Volt: " + maxVolt + " V.\nMax Watt: " + maxWatt + " W.\nOperating System: " + operatingSystem + "\nCPU Type: " + cpuType + "\nRAM Capacity: " + ramCapacity + " GB\nHDD Capacity: " + hddCapacity + " GB\nHDMI Support: " + (hdmiSupport ? "Yes" : "No") +"\n---------------------------------";
    }
}