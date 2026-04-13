package com.sem6.dp.foodorder;

import com.sem6.dp.foodorder.menu.AddColdDrink;
import com.sem6.dp.foodorder.menu.ExtraCheese;
import com.sem6.dp.foodorder.menu.ExtraSpicy;
import com.sem6.dp.foodorder.menu.FoodItem;
import com.sem6.dp.foodorder.menu.FrenchFries;
import com.sem6.dp.foodorder.menu.MargheritaPizza;
import com.sem6.dp.foodorder.menu.VegBurger;
import com.sem6.dp.foodorder.model.Order;
import com.sem6.dp.foodorder.model.Restaurant;
import com.sem6.dp.foodorder.model.User;
import com.sem6.dp.foodorder.notification.RestaurantNotificationObserver;
import com.sem6.dp.foodorder.notification.UserNotificationObserver;
import com.sem6.dp.foodorder.payment.PaymentFactoryRegistry;
import com.sem6.dp.foodorder.payment.PaymentRequest;
import com.sem6.dp.foodorder.payment.PaymentService;
import com.sem6.dp.foodorder.service.OrderService;

import java.util.Scanner;

public final class App {
    private static final String RESET = "\033[0m";
    private static final String BOLD = "\033[1m";
    private static final String CYAN = "\033[36m";
    private static final String GREEN = "\033[32m";
    private static final String YELLOW = "\033[33m";
    private static final String RED = "\033[31m";
    private static final String MAGENTA = "\033[35m";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println(CYAN + BOLD + "========================================" + RESET);
        System.out.println(CYAN + BOLD + "        Welcome to Spice Hub!           " + RESET);
        System.out.println(CYAN + BOLD + "========================================" + RESET);
        
        System.out.print(YELLOW + "Enter your name: " + RESET);
        String name = scanner.nextLine();
        
        User user = new User(name.isEmpty() ? "Guest" : name, "+91-00000-00000", "user@example.com");
        Restaurant restaurant = new Restaurant("Spice Hub");
        
        Order order = new Order("ORD-" + (int)(Math.random() * 10000), user, restaurant);
        
        // Register observers
        order.registerObserver(new UserNotificationObserver(user));
        order.registerObserver(new RestaurantNotificationObserver(restaurant));
        
        PaymentFactoryRegistry registry = PaymentFactoryRegistry.defaultRegistry();
        PaymentService paymentService = new PaymentService(registry);
        OrderService orderService = new OrderService(paymentService);

        boolean running = true;
        while (running) {
            System.out.println(MAGENTA + BOLD + "\n--- Main Menu ---" + RESET);
            System.out.println("1. Add Margherita Pizza");
            System.out.println("2. Add Veg Burger");
            System.out.println("3. Add French Fries");
            System.out.println("4. View Order");
            System.out.println("5. Checkout");
            System.out.println("6. Exit");
            System.out.print(YELLOW + "Choose an option: " + RESET);
            
            String choice = scanner.nextLine();
            
            switch (choice) {
                case "1":
                    order.addItem(customizeItem(new MargheritaPizza(), scanner));
                    System.out.println(GREEN + "Pizza added to order!" + RESET);
                    break;
                case "2":
                    order.addItem(customizeItem(new VegBurger(), scanner));
                    System.out.println(GREEN + "Burger added to order!" + RESET);
                    break;
                case "3":
                    order.addItem(customizeItem(new FrenchFries(), scanner));
                    System.out.println(GREEN + "Fries added to order!" + RESET);
                    break;
                case "4":
                    viewOrder(order);
                    break;
                case "5":
                    if (order.getItems().isEmpty()) {
                        System.out.println(RED + "Your order is empty. Please add items first." + RESET);
                    } else {
                        checkout(order, orderService, scanner);
                        // Reset order after checkout
                        order = new Order("ORD-" + (int)(Math.random() * 10000), user, restaurant);
                        order.registerObserver(new UserNotificationObserver(user));
                        order.registerObserver(new RestaurantNotificationObserver(restaurant));
                    }
                    break;
                case "6":
                    System.out.println(CYAN + BOLD + "Thank you for visiting Spice Hub. Goodbye!" + RESET);
                    running = false;
                    break;
                default:
                    System.out.println(RED + "Invalid option. Please try again." + RESET);
            }
        }
        scanner.close();
    }
    
    private static FoodItem customizeItem(FoodItem item, Scanner scanner) {
        FoodItem customizableItem = item;
        System.out.println(CYAN + "Customize your " + item.getDescription() + ":" + RESET);
        
        System.out.print("Add Extra Cheese? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            customizableItem = new ExtraCheese(customizableItem);
        }
        
        System.out.print("Add Extra Spicy? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            customizableItem = new ExtraSpicy(customizableItem);
        }
        
        System.out.print("Add Cold Drink? (y/n): ");
        if (scanner.nextLine().trim().equalsIgnoreCase("y")) {
            customizableItem = new AddColdDrink(customizableItem);
        }
        
        return customizableItem;
    }
    
    private static void viewOrder(Order order) {
        System.out.println(CYAN + BOLD + "\n--- Your Current Order ---" + RESET);
        if (order.getItems().isEmpty()) {
            System.out.println(YELLOW + "Empty." + RESET);
            return;
        }
        
        int i = 1;
        for (FoodItem item : order.getItems()) {
            System.out.println(i++ + ". " + item.getDescription() + " - INR " + String.format("%.2f", item.getCost()));
        }
        System.out.println(GREEN + BOLD + "Total: INR " + String.format("%.2f", order.getTotalCost()) + RESET);
    }
    
    private static void checkout(Order order, OrderService orderService, Scanner scanner) {
        System.out.println(MAGENTA + BOLD + "\n--- Checkout ---" + RESET);
        viewOrder(order);
        System.out.println(CYAN + "\nSelect Payment Method:" + RESET);
        System.out.println("1. Credit/Debit Card");
        System.out.println("2. UPI");
        System.out.println("3. Cash on Delivery");
        System.out.print(YELLOW + "Choice: " + RESET);
        
        String pChoice = scanner.nextLine();
        PaymentRequest request = null;
        
        switch (pChoice) {
            case "1":
                System.out.print("Enter Last 4 digits of Card: ");
                String card = scanner.nextLine();
                request = PaymentRequest.forCard(card.isEmpty() ? "0000" : card);
                break;
            case "2":
                System.out.print("Enter UPI ID: ");
                String upi = scanner.nextLine();
                request = PaymentRequest.forUpi(upi.isEmpty() ? "user@upi" : upi);
                break;
            case "3":
            default:
                request = PaymentRequest.forCashOnDelivery();
                break;
        }
        System.out.println();
        orderService.checkout(order, request);
    }
}
