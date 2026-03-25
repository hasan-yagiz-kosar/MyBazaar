public class Admin extends Employee {
    private String password;

    public Admin(String name, String email, String birthDate, double salary, String password) {
        super(name, email, birthDate, salary);
        this.password = password;
    }

    public void addNewCustomer(String name, String email, String birthDate, double initialBalance, String password) {
        Main.users.add(new Customer(name, email, birthDate, initialBalance, password));
    }

    public void showCustomerInfo(int customerId) {
        Customer c = Main.findCustomerById(customerId);
        if (c != null) {
            c.displayPersonalData();
        }
        else {
            System.out.println("No customer with ID number " + customerId + " exists!");
        }
    }

    public void displayAllCustomers() {
        for (Person p : Main.users){
            if (p instanceof Customer){
                p.displayPersonalData();
            }
        }
    }

    public void launchCampaign(String startDate, String endDate, String itemType, double discountRate) {
        if (discountRate > 50) {
            System.out.println("Campaign was not created. Discount rate exceeds maximum rate of 50%.");
            return;
        }
        for (Campaign c : Main.campaigns) {
            if (c.getItemType().equalsIgnoreCase(itemType)) {
                System.out.println("Campaign already exists for this item type.");
                return;
            }
        }
        Main.campaigns.add(new Campaign(startDate, endDate, itemType, discountRate));
    }

    @Override
    public void displayPersonalData() {
        System.out.println("Admin info\nAdmin name: " + getName() + "\nAdmin e-mail: " + getEmail() + "\nAdmin date of birth: " + getBirthDate());
    }

    @Override public void displayVIPCustomers() {}
    @Override public void displayStockAmount() {}
    @Override public void displayItemTypes() {}
}