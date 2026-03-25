import java.util.*;

public class Customer extends Person {
    private int customerID;
    private String password;
    private double balance;
    private String status;
    private ShoppingCart cart;
    private List<Order> orderHistory;
    private static int idCounter = 1;

    public static final double SILVER_LIMIT = 1000;
    public static final double GOLDEN_LIMIT = 5000;
    public static final double SILVER_DISCOUNT = 0.10;
    public static final double GOLDEN_DISCOUNT = 0.15;

    public Customer(String name, String email, String birthDate, double balance, String password) {
        super(name, email, birthDate);
        this.customerID = idCounter++;
        this.balance = balance;
        this.password = password;
        this.status = "CLASSIC";
        this.cart = new ShoppingCart();
        this.orderHistory = new ArrayList<>();
        updateStatus();
    }

    public int getCustomerID() {
        return customerID;
    }
    public String getStatus() {
        return status;
    }
    public void depositMoney(double amount) {
        this.balance += amount;
    }

    public void changePassword(String oldPw, String newPw) {
        if (this.password.equals(oldPw)) {
            this.password = newPw;
            System.out.println("The password has been successfully changed.");
        } else {
            System.out.println("The given password does not match the current password. Please try again.");
        }
    }

    public void addItemToCart(int itemId) {
        Item item = Main.findItemById(itemId);
        if (item == null) {
            System.out.println("Invalid item ID");
            return;
        }
        if (item.getStockCount() > 0) {
            cart.addItem(item);
            System.out.println("The item " + item.getClass().getSimpleName() + " has been successfully added to your cart.");
        } else {
            System.out.println("We are sorry. The item is temporarily unavailable.");
        }
    }

    public void clearShoppingCart() {
        cart.clear();
        System.out.println("The cart has been emptied.");
    }

    public void placeOrder(String providedPassword) {
        if (cart.isEmpty()) {
            System.out.println("You should add some items to your cart before order request!");
            return;
        }
        if (!this.password.equals(providedPassword)) {
            System.out.println("Order could not be placed. Invalid password.");
            return;
        }

        double totalCost = 0;
        List<Item> cartItems = cart.getItems();

        for (Item item : cartItems) {
            double itemPrice = item.getPrice();
            for (Campaign c : Main.campaigns) {
                if (c.getItemType().equalsIgnoreCase(item.getClass().getSimpleName())) {
                    itemPrice -= (itemPrice * c.getDiscountRate() / 100.0);
                }
            }
            totalCost += itemPrice;
        }

        if (status.equals("SILVER")) {
            totalCost -= (totalCost * SILVER_DISCOUNT);
        }
        if (status.equals("GOLDEN")) {
            totalCost -= (totalCost * GOLDEN_DISCOUNT);
        }

        if (balance >= totalCost) {
            balance -= totalCost;
            for (Item item : cartItems) item.decreaseStock(1);

            Order newOrder = new Order(new Date().toString(), totalCost, customerID, cartItems.size());
            orderHistory.add(newOrder);
            Main.allOrders.add(newOrder);

            cart.clear();
            System.out.println("Done! Your order will be delivered as soon as possible. Thank you!");
            updateStatus();
        }
        else {
            System.out.println("Order could not be placed. Insufficient funds.");
        }
    }

    private void updateStatus() {
        double totalSpent = 0;
        for(Order o : orderHistory) {
            totalSpent += o.getTotalCost();
        }
        if(totalSpent >= GOLDEN_LIMIT){
            status = "GOLDEN";
        }
        else if (totalSpent >= SILVER_LIMIT){
            status = "SILVER";
        }
        else{
            status = "CLASSIC";
        }
    }

    @Override
    public void displayPersonalData() {
        System.out.println("Customer name: " + getName() + " ID: " + customerID + " e-mail: " + getEmail() + " Date of Birth: " + getBirthDate() + " Status: " + status);
    }
}