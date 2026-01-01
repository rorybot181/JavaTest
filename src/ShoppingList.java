
import java.util.ArrayList;
import java.util.Scanner;

public class ShoppingList {
    private ArrayList<String> items;
    private Scanner scanner;

    public ShoppingList() {
        items = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("=== Shopping List Manager ===\n");
        
        while (true) {
            displayMenu();
            int choice = getChoice();
            
            switch (choice) {
                case 1:
                    addItem();
                    break;
                case 2:
                    removeItem();
                    break;
                case 3:
                    viewList();
                    break;
                case 4:
                    clearList();
                    break;
                case 5:
                    System.out.println("Thanks for using Shopping List Manager!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }
    }

    private void displayMenu() {
        System.out.println("What would you like to do?");
        System.out.println("1. Add item");
        System.out.println("2. Remove item");
        System.out.println("3. View list");
        System.out.println("4. Clear list");
        System.out.println("5. Exit");
        System.out.print("\nEnter your choice (1-5): ");
    }

    private int getChoice() {
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            return choice;
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void addItem() {
        System.out.print("Enter item to add: ");
        String item = scanner.nextLine().trim();
        
        if (!item.isEmpty()) {
            items.add(item);
            System.out.println("'" + item + "' added to your list.\n");
        } else {
            System.out.println("Item cannot be empty.\n");
        }
    }

    private void removeItem() {
        if (items.isEmpty()) {
            System.out.println("Your list is empty!\n");
            return;
        }
        
        viewList();
        System.out.print("Enter the number of the item to remove: ");
        
        try {
            int index = Integer.parseInt(scanner.nextLine()) - 1;
            
            if (index >= 0 && index < items.size()) {
                String removed = items.remove(index);
                System.out.println("'" + removed + "' removed from your list.\n");
            } else {
                System.out.println("Invalid item number.\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid number.\n");
        }
    }

    private void viewList() {
        if (items.isEmpty()) {
            System.out.println("Your shopping list is empty!\n");
        } else {
            System.out.println("\nYour Shopping List:");
            System.out.println("-------------------");
            for (int i = 0; i < items.size(); i++) {
                System.out.println((i + 1) + ". " + items.get(i));
            }
            System.out.println();
        }
    }

    private void clearList() {
        if (items.isEmpty()) {
            System.out.println("Your list is already empty!\n");
        } else {
            items.clear();
            System.out.println("Shopping list cleared.\n");
        }
    }

    public static void main(String[] args) {
        ShoppingList shoppingList = new ShoppingList();
        shoppingList.run();
    }
}