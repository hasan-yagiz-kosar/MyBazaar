public class HairCare extends Cosmetic {
    private boolean isMedicated;

    public HairCare(double price, String manufacturer, String brand, boolean isOrganic, int expirationYear, double weight, boolean isMedicated) {
        super(price, manufacturer, brand, isOrganic, expirationYear, weight);
        this.isMedicated = isMedicated;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: HairCare\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nOrganic: " + (isOrganic ? "Yes" : "No") + "\nExpiration Date: " + expirationYear + "\nWeight: " + weight + " g.\nMedicated: " + (isMedicated ? "Yes" : "No") + "\n---------------------------------";
    }
}