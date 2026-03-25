import java.io.*;
import java.util.*;

public class Main {
    public static List<Person> users = new ArrayList<>();
    public static List<Item> items = new ArrayList<>();
    public static List<Campaign> campaigns = new ArrayList<>();
    public static List<Order> allOrders = new ArrayList<>();

    public static void main(String[] args) {
        loadUsers(args[0]);
        loadItems(args[1]);
        loadCommands(args[2]);
    }

    public static void loadUsers(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\t");
                String type = parts[0];

                if (type.equals("ADMIN")) {
                    users.add(new Admin(parts[1], parts[2], parts[3], Double.parseDouble(parts[4]), parts[5]));
                } else if (type.equals("TECH")) {
                    users.add(new Technician(parts[1], parts[2], parts[3], Double.parseDouble(parts[4]), Integer.parseInt(parts[5]) == 1));
                } else if (type.equals("CUSTOMER")) {
                    users.add(new Customer(parts[1], parts[2], parts[3], Double.parseDouble(parts[4]), parts[5]));
                }
            }
        } catch (IOException e) {
            System.out.println("Error occured!");
        }
    }

    public static void loadItems(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\t");
                addItemToSystem(parts);
            }
        } catch (IOException e) {
            System.out.println("Error occured!");
        }
    }

    public static void loadCommands(String filePath) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split("\t");
                processCommand(parts[0], parts);
            }
        } catch (IOException e) {
            System.out.println("Error occured!");
        }
    }

    private static void processCommand(String command, String[] parts) {
        try {
            switch (command) {
                case "ADDCUSTOMER": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin) ((Admin) p).addNewCustomer(parts[2], parts[3], parts[4], Double.parseDouble(parts[5]), parts[6]);
                    else System.out.println("No admin person named " + parts[1] + " exists!");
                    break;
                }
                case "SHOWCUSTOMER": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin){
                        ((Admin) p).showCustomerInfo(Integer.parseInt(parts[2]));
                    }
                    else{
                        System.out.println("No admin person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "SHOWCUSTOMERS": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin) {
                        ((Admin) p).displayAllCustomers();
                    }
                    else{
                        System.out.println("No admin person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "SHOWADMININFO": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin){
                        p.displayPersonalData();
                    }
                    else {
                        System.out.println("No admin person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "CREATECAMPAIGN": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin) {
                        ((Admin) p).launchCampaign(parts[2], parts[3], parts[4], Double.parseDouble(parts[5]));
                    }
                    else {
                        System.out.println("No admin person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "ADDADMIN": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin) {
                        users.add(new Admin(parts[2], parts[3], parts[4], Double.parseDouble(parts[5]), parts[6]));
                    }
                    else{
                        System.out.println("No admin person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "ADDTECH": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin) {
                        users.add(new Technician(parts[2], parts[3], parts[4], Double.parseDouble(parts[5]), Integer.parseInt(parts[6]) == 1));
                    }
                    else {
                        System.out.println("No admin person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "LISTITEM": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin || p instanceof Technician) {
                        for(Item i : items) {
                            System.out.println(i.getInfo());
                            System.out.println("-----------------------");
                        }
                    }
                    else{
                        System.out.println("No admin or technician person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "SHOWITEMSLOWONSTOCK": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin || p instanceof Technician) {
                        int limit = (parts.length > 2) ? Integer.parseInt(parts[2]) : Integer.MAX_VALUE;
                        for(Item i : items) if(i.getStockCount() < limit) System.out.println(i.getClass().getSimpleName() + " : " + i.getStockCount());
                    }
                    else{
                        System.out.println("No admin or technician person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "SHOWVIP": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Admin || p instanceof Technician) {
                        for(Person u : users) if(u instanceof Customer && "GOLDEN".equals(((Customer)u).getStatus())) u.displayPersonalData();
                    }
                    else{
                        System.out.println("No admin or technician person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "ADDITEM": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Technician){
                        ((Technician) p).addNewItem(parts[2]);
                    }
                    else{
                        System.out.println("No technician person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "DISPITEMSOF": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Technician) {
                        String[] types = parts[2].split(":");
                        for(String t : types) for(Item i : items) if(i.getClass().getSimpleName().equalsIgnoreCase(t.trim())) System.out.println(i.getInfo());
                    }
                    else {
                        System.out.println("No technician person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "SHOWORDERS": {
                    Person p = findUserByName(parts[1]);
                    if (p instanceof Technician) {
                        ((Technician) p).displayOrders(((Technician) p).isSenior());
                    }
                    else{
                        System.out.println("No technician person named " + parts[1] + " exists!");
                    }
                    break;
                }
                case "CHPASS": {
                    Customer c = findCustomerById(Integer.parseInt(parts[1]));
                    if (c != null){
                        c.changePassword(parts[2], parts[3]);
                    }
                    else{
                        System.out.println("No customer with ID number " + parts[1] + " exists!");
                    }
                    break;
                }
                case "DEPOSITMONEY": {
                    Customer c = findCustomerById(Integer.parseInt(parts[1]));
                    if (c != null) {
                        c.depositMoney(Double.parseDouble(parts[2]));
                    }
                    else{
                        System.out.println("No customer with ID number " + parts[1] + " exists!");
                    }
                    break;
                }
                case "SHOWCAMPAIGNS": {
                    Customer c = findCustomerById(Integer.parseInt(parts[1]));
                    if (c != null) {
                        if(campaigns.isEmpty()){
                            System.out.println("No campaign has been created so far!");
                        }
                        else {
                            System.out.println("Active campaigns:");
                            for(Campaign cp : campaigns) System.out.println(cp.getDiscountRate() + "% sale of " + cp.getItemType() + " until " + cp.getEndDate());
                        }
                    }
                    else{
                        System.out.println("No customer with ID number " + parts[1] + " exists!");
                    }
                    break;
                }
                case "ADDTOCART": {
                    Customer c = findCustomerById(Integer.parseInt(parts[1]));
                    if (c != null){
                        c.addItemToCart(Integer.parseInt(parts[2]));
                    }
                    else{
                        System.out.println("No customer with ID number " + parts[1] + " exists!");
                    }
                    break;
                }
                case "EMPTYCART": {
                    Customer c = findCustomerById(Integer.parseInt(parts[1]));
                    if (c != null) {
                        c.clearShoppingCart();
                    }
                    else{
                        System.out.println("No customer with ID number " + parts[1] + " exists!");
                    }
                    break;
                }
                case "ORDER": {
                    Customer c = findCustomerById(Integer.parseInt(parts[1]));
                    if (c != null) {
                        c.placeOrder(parts[2]);
                    }
                    else{
                        System.out.println("No customer with ID number " + parts[1] + " exists!");
                    }
                    break;
                }
            }
        } catch (Exception e) {}
    }

    public static void addItemToSystem(String[] parts) {
        try {
            String type = parts[0];
            Item newItem = null;
            switch (type) {
                case "DESKTOP": newItem = new Desktop(Double.parseDouble(parts[1]), parts[2], parts[3], Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), parts[6], parts[7], Integer.parseInt(parts[8]), Integer.parseInt(parts[9]), parts[10]);
                break;
                case "LAPTOP": newItem = new Laptop(Double.parseDouble(parts[1]), parts[2], parts[3], Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), parts[6], parts[7], Integer.parseInt(parts[8]), Integer.parseInt(parts[9]), Integer.parseInt(parts[10]) == 1);
                break;
                case "TABLET": newItem = new Tablet(Double.parseDouble(parts[1]), parts[2], parts[3], Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), parts[6], parts[7], Integer.parseInt(parts[8]), Integer.parseInt(parts[9]), parts[10]);
                break;
                case "TV": newItem = new TV(Double.parseDouble(parts[1]), parts[2], parts[3], Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), Double.parseDouble(parts[6]));
                break;
                case "SMARTPHONE": newItem = new SmartPhone(Double.parseDouble(parts[1]), parts[2], parts[3], Double.parseDouble(parts[4]), Double.parseDouble(parts[5]), parts[6]);
                break;
                case "BOOK": newItem = new Book(Double.parseDouble(parts[1]), parts[2], parts[3], parts[4], parts[5], Integer.parseInt(parts[6]));
                break;
                case "CDDVD": newItem = new CDDVD(Double.parseDouble(parts[1]), parts[2], parts[3], parts[4], parts[5]);
                break;
                case "HAIRCARE": newItem = new HairCare(Double.parseDouble(parts[1]), parts[2], parts[3], Integer.parseInt(parts[4]) == 1, Integer.parseInt(parts[5]), Double.parseDouble(parts[6]), Integer.parseInt(parts[7]) == 1);
                break;
                case "SKINCARE": newItem = new SkinCare(Double.parseDouble(parts[1]), parts[2], parts[3], Integer.parseInt(parts[4]) == 1, Integer.parseInt(parts[5]), Double.parseDouble(parts[6]), Integer.parseInt(parts[7]) == 1);
                break;
                case "PERFUME": newItem = new Perfume(Double.parseDouble(parts[1]), parts[2], parts[3], Integer.parseInt(parts[4]) == 1, Integer.parseInt(parts[5]), Double.parseDouble(parts[6]), Integer.parseInt(parts[7]));
                break;
            }

            if (newItem != null){
                items.add(newItem);
            }

        } catch (Exception e) {}
    }

    public static Person findUserByName(String name) {
        for (Person p : users){
            if (p.getName().equals(name)){
                return p;
            }
        }
        return null;
    }

    public static Customer findCustomerById(int id) {
        for (Person p : users){
            if (p instanceof Customer && ((Customer) p).getCustomerID() == id){
                return (Customer) p;
            }
        }
        return null;
    }

    public static Item findItemById(int id) {
        for (Item i : items){
            if (i.getId() == id){
                return i;
            }
        }
        return null;
    }
}