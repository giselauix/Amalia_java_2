import java.security.SecureRandom;

public class Lunchbox {

    private String customerName;
    private String mainItem;
    private int quantity;
    private double price;
    private boolean isDelivered;
    private String freeDessert;

    private static final String[] DESSERTS = {
        "Cookie", "Brownie", "Cupcake", "Ice Cream", "Muffin"
    };

    public static final String[] MENU_ITEMS = {
        "Pizza", "Sandwich", "Soup", "Pasta", "Burger"
    };

    public static final double[] MENU_PRICES = {
        39.99, 24.99, 19.99, 29.99, 34.99
    };

    // Default constructor
    public Lunchbox() {
        this.customerName = "";
        this.mainItem = "";
        this.quantity = 1;
        this.price = 0.0;
        this.isDelivered = false;
        this.freeDessert = "";
    }

    // Constructor with arguments
    public Lunchbox(String customerName, String mainItem, int quantity, double price) {
        this.customerName = customerName;
        this.mainItem = mainItem;
        this.quantity = quantity;
        this.price = price;
        this.isDelivered = false;
        addRandomDessert();
    }

    // Getters
    public String getCustomerName() {
        return customerName;
    }

    public String getMainItem() {
        return mainItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public boolean getIsDelivered() {
        return isDelivered;
    }

    public String getFreeDessert() {
        return freeDessert;
    }

    // Setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setMainItem(String mainItem) {
        this.mainItem = mainItem;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0 && quantity <= 2) {
            this.quantity = quantity;
        }
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public void setIsDelivered(boolean isDelivered) {
        this.isDelivered = isDelivered;
    }

    public void setFreeDessert(String freeDessert) {
        this.freeDessert = freeDessert;
    }

    // Calculate total cost
    public double calculateCost() {
        return quantity * price;
    }

    // Mark order as delivered
    public void markDelivered() {
        isDelivered = true;
    }

    // Add random free dessert
    public void addRandomDessert() {
        SecureRandom random = new SecureRandom();
        int index = random.nextInt(DESSERTS.length);
        freeDessert = DESSERTS[index];
    }

    // Display order details
    public void displayOrder() {
        System.out.printf("Customer: %s%n", customerName);
        System.out.printf("Item: %s%n", mainItem);
        System.out.printf("Price per Lunch: $%.2f%n", price);
        System.out.printf("Quantity: %d%n", quantity);
        System.out.printf("Total Cost: $%.2f%n", calculateCost());
        System.out.printf("Delivered: %b%n", isDelivered);
        System.out.printf("Free Dessert: %s%n", freeDessert);
        System.out.println("-------------------------------");
    }
} // Class