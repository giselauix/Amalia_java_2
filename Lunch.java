import java.util.Scanner;

public class Lunch {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Lunchbox[] orders = new Lunchbox[10];
        int orderCount = 0;
        int choice;

        do {
            System.out.println("\n=== Lunch Order Tracker ===");
            System.out.println("1. Add a NEW order");
            System.out.println("2. View all lunch orders");
            System.out.println("3. Add quantity to an order");
            System.out.println("4. Mark an order as delivered");
            System.out.println("5. Calculate total sales");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Invalid input. Enter a number: ");
                input.next();
            }
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    if (orderCount < orders.length) {

                        System.out.print("Enter customer name: ");
                        String customerName = input.nextLine();

                        System.out.println("\nSelect Main Item:");
                        for (int i = 0; i < Lunchbox.MENU_ITEMS.length; i++) {
                            System.out.printf("%d. %s - $%.2f%n",
                                    (i + 1),
                                    Lunchbox.MENU_ITEMS[i],
                                    Lunchbox.MENU_PRICES[i]);
                        }

                        int itemChoice;
                        do {
                            System.out.print("Enter choice (1-5): ");
                            while (!input.hasNextInt()) {
                                System.out.print("Invalid input. Enter 1 to 5: ");
                                input.next();
                            }
                            itemChoice = input.nextInt();
                        } while (itemChoice < 1 || itemChoice > 5);

                        String selectedItem = Lunchbox.MENU_ITEMS[itemChoice - 1];
                        double selectedPrice = Lunchbox.MENU_PRICES[itemChoice - 1];

                        int quantity;
                        do {
                            System.out.print("Enter quantity (1 or 2): ");
                            while (!input.hasNextInt()) {
                                System.out.print("Invalid input. Enter 1 or 2: ");
                                input.next();
                            }
                            quantity = input.nextInt();
                        } while (quantity < 1 || quantity > 2);

                        input.nextLine();

                        orders[orderCount] = new Lunchbox(customerName, selectedItem, quantity, selectedPrice);
                        System.out.println("Order added successfully at Order #" + (orderCount + 1));
                        orderCount++;

                    } else {
                        System.out.println("Order list is full.");
                    }
                    break;

                case 2:
                    if (orderCount == 0) {
                        System.out.println("No orders available.");
                    } else {
                        System.out.println("\n=== All Lunch Orders ===");
                        for (int i = 0; i < orderCount; i++) {
                            System.out.println("Order #" + (i + 1));
                            orders[i].displayOrder();
                        }
                    }
                    break;

                case 3:
                    if (orderCount == 0) {
                        System.out.println("No orders available.");
                    } else {

                        System.out.print("Enter order number (starting from 1): ");
                        while (!input.hasNextInt()) {
                            System.out.print("Invalid input. Enter a valid number: ");
                            input.next();
                        }

                        int orderNum = input.nextInt();
                        int index = orderNum - 1;

                        if (index >= 0 && index < orderCount) {

                            int currentQty = orders[index].getQuantity();

                            if (currentQty == 2) {
                                System.out.println("Max quantity reached.");
                            } else {

                                System.out.print("Enter quantity to add: ");
                                while (!input.hasNextInt()) {
                                    System.out.print("Invalid input. Enter a number: ");
                                    input.next();
                                }

                                int addQty = input.nextInt();

                                if (addQty > 0) {
                                    int newQty = currentQty + addQty;

                                    if (newQty > 2) {
                                        System.out.println("Cannot exceed max quantity of 2.");
                                    } else {
                                        orders[index].setQuantity(newQty);
                                        System.out.println("Quantity updated successfully.");
                                    }
                                } else {
                                    System.out.println("Quantity must be greater than 0.");
                                }
                            }

                        } else {
                            System.out.println("Invalid order number.");
                        }

                        input.nextLine();
                    }
                    break;

                case 4:
                    if (orderCount == 0) {
                        System.out.println("No orders available.");
                    } else {
                        System.out.print("Enter order number (starting from 1): ");
                        while (!input.hasNextInt()) {
                            System.out.print("Invalid input. Enter a valid order number: ");
                            input.next();
                        }

                        int orderNum = input.nextInt();
                        int index = orderNum - 1;

                        if (index >= 0 && index < orderCount) {
                            orders[index].markDelivered();
                            System.out.println("Order marked as delivered.");
                        } else {
                            System.out.println("Invalid order number.");
                        }
                        input.nextLine();
                    }
                    break;

                case 5:
                    double totalSales = 0;
                    for (int i = 0; i < orderCount; i++) {
                        totalSales += orders[i].calculateCost();
                    }
                    System.out.printf("Total Sales: $%.2f%n", totalSales);
                    break;

                case 6:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid menu choice.");
            }

        } while (choice != 6);

        input.close();
    } // Main
} // Class