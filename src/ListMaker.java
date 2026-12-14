import java.util.ArrayList;
import java.util.Scanner;

public class ListMaker {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        ArrayList<String> list = new ArrayList<>();

        boolean done = false;

        System.out.println("Welcome to ListMaker!");

        while (!done) {

            displayList(list);
            displayMenu();

            String choice = SafeInput.getRegExString(
                    in,
                    "Enter your choice",
                    "[AaDdIiPpQq]"
            );

            switch (choice.toUpperCase()) {

                case "A":
                    addItem(in, list);
                    break;

                case "D":
                    deleteItem(in, list);
                    break;

                case "I":
                    insertItem(in, list);
                    break;

                case "P":
                    printList(list);
                    break;

                case "Q":
                    if (SafeInput.getYNConfirm(
                            in, "Are you sure you want to quit?")) {
                        done = true;
                    }
                    break;
            }
        }

        System.out.println("\nThanks for using ListMaker!");

        in.close();
    }

    // Display the menu
    private static void displayMenu() {

        System.out.println("\n=== ListMaker Menu ===");
        System.out.println("A - Add an item");
        System.out.println("D - Delete an item");
        System.out.println("I - Insert an item");
        System.out.println("P - Print the list");
        System.out.println("Q - Quit");
    }

    // Display the current list with item numbers
    private static void displayList(ArrayList<String> list) {

        System.out.println("\n=== Current List ===");

        if (list.isEmpty()) {
            System.out.println("The list is empty.");
        }
        else {
            for (int i = 0; i < list.size(); i++) {
                System.out.println((i + 1) + ". " + list.get(i));
            }
        }
    }

    // Add an item to the end
    private static void addItem(Scanner in, ArrayList<String> list) {

        String item = SafeInput.getNonZeroLenString(
                in, "Enter an item to add"
        );

        list.add(item);

        System.out.println("Item added successfully!");
    }

    // Delete an item by its number
    private static void deleteItem(Scanner in, ArrayList<String> list) {

        if (list.isEmpty()) {
            System.out.println("The list is empty. Nothing to delete.");
            return;
        }

        displayList(list);

        int itemNumber = SafeInput.getRangedInt(
                in,
                1,
                list.size(),
                "Enter the item number to delete"
        );

        String removedItem = list.remove(itemNumber - 1);

        System.out.println("Deleted: " + removedItem);
    }

    // Insert an item at a selected position
    private static void insertItem(Scanner in, ArrayList<String> list) {

        displayList(list);

        int position = SafeInput.getRangedInt(
                in,
                1,
                list.size() + 1,
                "Enter the position to insert the item"
        );

        String item = SafeInput.getNonZeroLenString(
                in, "Enter the item to insert"
        );

        list.add(position - 1, item);

        System.out.println("Item inserted successfully!");
    }

    // Print the list
    private static void printList(ArrayList<String> list) {

        displayList(list);
    }
}
