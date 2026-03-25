public class Perfume extends Cosmetic {
    private int lastingDuration;

    public Perfume(double price, String manufacturer, String brand, boolean isOrganic, int expirationYear, double weight, int lastingDuration) {
        super(price, manufacturer, brand, isOrganic, expirationYear, weight);
        this.lastingDuration = lastingDuration;
    }

    @Override public String getInfo() {
        System.out.println("---------------------------------");
        return "Type: Perfume\nItem ID: " + id + "\nPrice: " + price + " $\nManufacturer: " + manufacturer + "\nBrand: " + brand + "\nOrganic: " + (isOrganic ? "Yes" : "No") + "\nExpiration Date: " + expirationYear + "\nWeight: " + weight + " g.\nLasting Duration: " + lastingDuration + " min." + "\n---------------------------------";
    }
}