import java.util.*;

class Item {
    int id;
    String name;
    int quantity;

    Item(int id, String name, int quantity) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
    }

    void display() {
        System.out.println("ID: " + id + " Name: " + name + " Quantity: " + quantity);
    }
}

public class InventorySystem {
    static ArrayList<Item> items = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Add Item\n2. View Items\n3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch(choice) {
                case 1:
                    addItem(sc);
                    break;
                case 2:
                    viewItems();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while(choice != 3);
    }

    static void addItem(Scanner sc) {
        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        items.add(new Item(id, name, qty));
        System.out.println("Item added successfully!");
    }

    static void viewItems() {
        if(items.isEmpty()) {
            System.out.println("No items available.");
            return;
        }

        for(Item i : items) {
            i.display();
        }
    }
}