public abstract class Item {
    protected int id;
    protected double price;
    protected int stockCount;
    private static int idCounter = 1;

    public Item(double price, int stockCount) {
        this.id = idCounter++;
        this.price = price;
        this.stockCount = stockCount;
    }

    public Item(double price) { this(price, 100); }

    public int getId  ()  {
        return id;
    }
    public double getPrice() {
        return price;
    }
    public int getStockCount() {
        return stockCount;
    }
    public void decreaseStock(int amount) {
        this.stockCount -= amount;
    }
    public abstract String getInfo();


}