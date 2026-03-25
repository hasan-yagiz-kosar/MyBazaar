public class Technician extends Employee {
    private boolean isSenior;

    public Technician(String name, String email, String birthDate, double salary, boolean isSenior) {
        super(name, email, birthDate, salary);
        this.isSenior = isSenior;
    }

    public boolean isSenior() {
        return isSenior;
    }

    public void addNewItem(String itemData) {
        String[] parts = itemData.split(":");
        boolean typeFound = false;
        String[] knownTypes = {"DESKTOP", "LAPTOP", "TABLET", "TV", "SMARTPHONE", "BOOK", "CDDVD", "HAIRCARE", "SKINCARE", "PERFUME"};
        for(String t : knownTypes){
            if(t.equalsIgnoreCase(parts[0])){
                typeFound = true;
            }
        }

        if(!typeFound) {
            System.out.println("No item type " + parts[0] + " found");
            return;
        }
        Main.addItemToSystem(parts);
    }

    public void displayOrders(boolean isSenior) {
        if(isSenior) {
            System.out.println("Order History:");
            for(Order o : Main.allOrders) {
                o.displayOrderSummary();
            }
        }
        else {
            System.out.println(getName() + " is not authorized to display orders!");
        }
    }

    @Override public void displayPersonalData() { System.out.println(getName()); }
    @Override public void displayVIPCustomers() {}
    @Override public void displayStockAmount() {}
    @Override public void displayItemTypes() {}
}