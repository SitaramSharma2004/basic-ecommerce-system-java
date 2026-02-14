import java.util.ArrayList;
import java.util.Scanner;
/*
    Basic E-Commerce Application
    Features:
    1. Product Catalog
    2. Add Product to Cart
    3. View Cart
    4. Payment Simulation
*/

public class E_Commerce_Application {

    // Product Class (Product Details Store Karega)
    static class Product {
        int id;
        String name;
        double price;

        Product(int id, String name, double price) {
            this.id = id;
            this.name = name;
            this.price = price;
        }
    }

    // Cart Class (Cart Items Store Karega)
    static class Cart {
        ArrayList<Product> cartItems = new ArrayList<>();

        // Add Product to Cart
        void addToCart(Product product) {
            cartItems.add(product);
            System.out.println(product.name + " added to cart ✅");
        }

        // View Cart Items
        void viewCart() {
            if (cartItems.isEmpty()) {
                System.out.println("Cart is Empty ❌");
                return;
            }

            System.out.println("\n🛒 Items in Cart:");
            double total = 0;

            for (Product p : cartItems) {
                System.out.println("- " + p.name + " : ₹" + p.price);
                total += p.price;
            }

            System.out.println("Total Amount = ₹" + total);
        }

        // Payment Simulation
        void checkout() {
            if (cartItems.isEmpty()) {
                System.out.println("Cart is Empty, Nothing to Pay ❌");
                return;
            }

            System.out.println("\nProcessing Payment...");
            System.out.println("Payment Successful ✅ Order Placed 🎉");

            cartItems.clear(); // Cart Clear After Payment
        }
    }

    // Main Method (Program Start Point)
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Product Catalog (Fixed Products)
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product(1, "Laptop", 50000));
        products.add(new Product(2, "Mobile", 20000));
        products.add(new Product(3, "Headphones", 2000));

        // Cart Object
        Cart cart = new Cart();

        // Menu Driven Program
        while (true) {

            System.out.println("\n====== E-Commerce Menu ======");
            System.out.println("1. View Products");
            System.out.println("2. Add Product to Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout Payment");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            // Option Handling
            switch (choice) {

                case 1:
                    // Display Products
                    System.out.println("\n📦 Product Catalog:");
                    for (Product p : products) {
                        System.out.println(p.id + ". " + p.name + " - ₹" + p.price);
                    }
                    break;

                case 2:
                    // Add Product to Cart
                    System.out.print("Enter Product ID to Add: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for (Product p : products) {
                        if (p.id == id) {
                            cart.addToCart(p);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Product Not Found ❌");
                    }
                    break;

                case 3:
                    // View Cart
                    cart.viewCart();
                    break;

                case 4:
                    // Checkout Payment
                    cart.checkout();
                    break;

                case 5:
                    // Exit Program
                    System.out.println("Thank You for Shopping 😊");
                    return;

                default:
                    System.out.println("Invalid Choice ❌ Try Again");
            }
        }
    }
}



