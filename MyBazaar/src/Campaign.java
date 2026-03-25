public class Campaign {
    private String startDate;
    private String endDate;
    private String itemType;
    private double discountRate;

    public Campaign(String startDate, String endDate, String itemType, double discountRate) {
        this.startDate = startDate;
        this.endDate = endDate;
        this.itemType = itemType;
        this.discountRate = discountRate;
    }

    public String getItemType() { return itemType; }
    public double getDiscountRate() { return discountRate; }
    public String getEndDate() { return endDate; }
}