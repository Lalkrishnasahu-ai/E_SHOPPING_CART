import java.util.*;

// MAIN CLASS
public class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Cart cart = new Cart();

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Cart");
            System.out.println("4. Checkout");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    cart.addProduct(new Product(id, name, price, qty));
                    System.out.println("Product Added!");
                    break;

                case 2:
                    System.out.print("Enter Product ID to remove: ");
                    int removeId = sc.nextInt();
                    cart.removeProduct(removeId);
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    cart.displayCart();
                    System.out.println("Checkout Successful!");
                    break;

                case 5:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

// Product Class
class Product {
    int id;
    String name;
    double price;
    int quantity;

    Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    double getTotal() {
        return price * quantity;
    }

    void display() {
        System.out.println(id + ". " + name + " - ₹" + price + " x " + quantity + " = ₹" + getTotal());
    }
}

// Cart Class
class Cart {
    ArrayList<Product> products = new ArrayList<>();

    void addProduct(Product p) {
        products.add(p);
    }

    void removeProduct(int id) {
        for (Product p : products) {
            if (p.id == id) {
                products.remove(p);
                System.out.println("Product Removed!");
                return;
            }
        }
        System.out.println("Product not found!");
    }

    double calculateTotal() {
        double total = 0;
        for (Product p : products) {
            total += p.getTotal();
        }
        return total;
    }

    void displayCart() {
        if (products.isEmpty()) {
            System.out.println("Cart is Empty!");
            return;
        }

        System.out.println("\nProducts in Cart:");
        for (Product p : products) {
            p.display();
        }

        double total = calculateTotal();
        double discount = total * 0.10;
        double tax = (total - discount) * 0.05;
        double finalAmount = total - discount + tax;

        System.out.println("\nTotal: ₹" + total);
        System.out.println("Discount (10%): ₹" + discount);
        System.out.println("Tax (5%): ₹" + tax);
        System.out.println("Final Amount: ₹" + finalAmount);
    }
}