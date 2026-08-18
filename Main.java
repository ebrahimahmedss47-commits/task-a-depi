import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// ==================== ABSTRACT BASE CLASS ====================
abstract class Item {
    private String name;
    private double price;
    private int availableCopies;

    public Item(String name, double price, int availableCopies) {
        this.name = name;
        this.price = price;
        this.availableCopies = availableCopies;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getAvailableCopies() { return availableCopies; }

    public void sell() {
        if (availableCopies > 0) {
            availableCopies--;
        } else {
            System.out.println("Error: Out of stock!");
        }
    }

    public void returnItem() { availableCopies++; }
    public abstract String getCategory();
}

// ==================== ABSTRACT CLOTHING ====================
abstract class Clothing extends Item {
    private String size;
    private String color;

    public Clothing(String name, double price, int availableCopies, String size, String color) {
        super(name, price, availableCopies);
        this.size = size;
        this.color = color;
    }
}

// ==================== ABSTRACT DEVICE ====================
abstract class Device extends Item {
    private String brand;
    private int warrantyMonths;

    public Device(String name, double price, int availableCopies, String brand, int warrantyMonths) {
        super(name, price, availableCopies);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }
}

// ==================== CONCRETE CLOTHING ====================
class Shirt extends Clothing {
    private String material;
    public Shirt(String name, double price, int availableCopies, String size, String color, String material) {
        super(name, price, availableCopies, size, color);
        this.material = material;
    }
    @Override
    public String getCategory() { return "Clothing - Shirt"; }
}

class Socks extends Clothing {
    private int pairsInPack;
    public Socks(String name, double price, int availableCopies, String size, String color, int pairsInPack) {
        super(name, price, availableCopies, size, color);
        this.pairsInPack = pairsInPack;
    }
    @Override
    public String getCategory() { return "Clothing - Socks"; }
}

class Hat extends Clothing {
    private String style;
    public Hat(String name, double price, int availableCopies, String size, String color, String style) {
        super(name, price, availableCopies, size, color);
        this.style = style;
    }
    @Override
    public String getCategory() { return "Clothing - Hat"; }
}

// ==================== CONCRETE DEVICES ====================
class Printer extends Device {
    private boolean isColor;
    public Printer(String name, double price, int availableCopies, String brand, int warrantyMonths, boolean isColor) {
        super(name, price, availableCopies, brand, warrantyMonths);
        this.isColor = isColor;
    }
    @Override
    public String getCategory() { return "Device - Printer"; }
}

class Laptop extends Device {
    private int ramGB;
    public Laptop(String name, double price, int availableCopies, String brand, int warrantyMonths, int ramGB) {
        super(name, price, availableCopies, brand, warrantyMonths);
        this.ramGB = ramGB;
    }
    @Override
    public String getCategory() { return "Device - Laptop"; }
}

class Projector extends Device {
    private int lumens;
    public Projector(String name, double price, int availableCopies, String brand, int warrantyMonths, int lumens) {
        super(name, price, availableCopies, brand, warrantyMonths);
        this.lumens = lumens;
    }
    @Override
    public String getCategory() { return "Device - Projector"; }
}

// ==================== CART CLASS ====================
class Cart {
    private List<Item> items = new ArrayList<>();

    public void addItem(Item item) {
        if (item.getAvailableCopies() > 0) {
            items.add(item);
            System.out.println(item.getName() + " added to cart.");
        } else {
            System.out.println("Cannot add item. Out of stock!");
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (Item item : items) total += item.getPrice();
        return total;
    }

    public void checkout() {
        if (items.isEmpty()) {
            System.out.println("Cart is empty!");
            return;
        }
        System.out.println("\n--- Itemized Receipt ---");
        for (Item item : items) {
            System.out.println("- " + item.getName() + " (" + item.getCategory() + "): $" + item.getPrice());
            item.sell();
        }
        System.out.println("Total Paid: $" + calculateTotal());
        items.clear();
    }

    public List<Item> getItems() { return items; }
}

// ==================== MAIN CLASS ====================
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Item> inventory = new ArrayList<>();
        Cart cart = new Cart();

        inventory.add(new Shirt("Casual Shirt", 29.99, 5, "L", "Blue", "Cotton"));
        inventory.add(new Socks("Ankle Socks", 9.99, 10, "M", "Black", 3));
        inventory.add(new Hat("Fedora", 19.99, 3, "S", "Brown", "Classic"));
        inventory.add(new Printer("HP Laser", 150.00, 2, "HP", 12, true));
        inventory.add(new Laptop("Dell XPS", 999.99, 4, "Dell", 24, 16));
        inventory.add(new Projector("Epson HD", 350.00, 1, "Epson", 12, 3000));

        boolean running = true;
        while (running) {
            System.out.println("\n--- E-Commerce Menu ---");
            System.out.println("1. View Inventory\n2. Add to Cart\n3. View Cart\n4. Checkout\n5. Return Item\n6. Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    for (int i = 0; i < inventory.size(); i++) {
                        Item item = inventory.get(i);
                        System.out.println("[" + i + "] " + item.getName() + " | " + item.getCategory() + " | $" + item.getPrice() + " | Stock: " + item.getAvailableCopies());
                    }
                    break;
                case 2:
                    System.out.print("Enter Index: ");
                    cart.addItem(inventory.get(scanner.nextInt()));
                    break;
                case 3:
                    for (Item item : cart.getItems()) System.out.println("- " + item.getName() + " - $" + item.getPrice());
                    System.out.println("Total: $" + cart.calculateTotal());
                    break;
                case 4:
                    cart.checkout();
                    break;
                case 5:
                    System.out.print("Enter Index to Return: ");
                    inventory.get(scanner.nextInt()).returnItem();
                    System.out.println("Returned successfully!");
                    break;
                case 6:
                    running = false;
                    break;
            }
        }
        scanner.close();
    }
}