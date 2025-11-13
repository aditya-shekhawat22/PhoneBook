import java.util.*;

public class PhoneBook {

    static HashMap<String, String> contacts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);

    public static void addContact() {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter phone number: ");
        String number = sc.nextLine();
        contacts.put(name, number);
        System.out.println("Contact added successfully!");
    }

    public static void searchContact() {
        System.out.print("Enter name to search: ");
        String name = sc.nextLine();
        if (contacts.containsKey(name)) {
            System.out.println("Name: " + name + ", Phone: " + contacts.get(name));
        } else {
            System.out.println("Contact not found!");
        }
    }
    public static void deleteContact() {
        System.out.print("Enter name to delete: ");
        String name = sc.nextLine();
        if (contacts.containsKey(name)) {
            contacts.remove(name);
            System.out.println("Contact deleted successfully!");
        } else {
            System.out.println("Contact not found!");
        }
    }
    public static void displayContacts() {
        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
        } else {
            System.out.println("\n---- Contact List ----");
            for (Map.Entry<String, String> entry : contacts.entrySet()) {
                System.out.println("Name: " + entry.getKey() + " | Phone: " + entry.getValue());
            }
            System.out.println("----------------------\n");
        }
    }

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== PHONE BOOK MENU =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1: addContact(); break;
                case 2: searchContact(); break;
                case 3: deleteContact(); break;
                case 4: displayContacts(); break;
                case 5: System.out.println("Exiting... Goodbye!"); break;
                default: System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 5);
    }
}
