public class SkinCare extends Cosmetic {
    private boolean isBabySensitive;

    public SkinCare(double price, String manufacturer, String brand, boolean isOrganic, int expirationYear, double weight, boolean isBabySensitive) {
        super(price, manufacturer, brand, isOrganic, expirationYear, weight);
        this.isBabySensitive = isBabySensitive;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: SkinCare\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nOrganic: " + (isOrganic ? "Yes" : "No") + "\nExpiration Date: " + expirationYear + "\nWeight: " + weight + " g.\nBaby Sensitive: " + (isBabySensitive ? "Yes" : "No") + "\n---------------------------------";
    }
}