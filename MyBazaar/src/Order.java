public class Order {
    private String orderDate;
    private double totalCost;
    private int customerID;
    private int totalItems;

    public Order(String orderDate, double totalCost, int customerID, int totalItems) {
        this.orderDate = orderDate;
        this.totalCost = totalCost;
        this.customerID = customerID;
        this.totalItems = totalItems;
    }

    public double getTotalCost() { return totalCost; }

    public void displayOrderSummary() {
        System.out.println("---------------------------------");
        System.out.println("Order date: " + orderDate + " Customer ID: " + customerID + " Total Cost: " + totalCost + " Number of purchased items: " + totalItems);
        System.out.println("---------------------------------");
    }
}