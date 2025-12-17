import java.util.Scanner;

public class ContactManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Arrays to store contact names and phone numbers
        String[] names = new String[10];   // max 10 contacts
        String[] phones = new String[10];
        int count = 0; // number of contacts added

        int choice;
        do {
            System.out.println("\n=== CONTACT MANAGER ===");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    if (count < names.length) {
                        System.out.print("Enter name: ");
                        names[count] = sc.nextLine();
                        System.out.print("Enter phone number: ");
                        phones[count] = sc.nextLine();
                        count++;
                        System.out.println("Contact added successfully!");
                    } else {
                        System.out.println("Contact list is full!");
                    }
                    break;

                case 2:
                    System.out.println("\nYour Contacts:");
                    if (count == 0) {
                        System.out.println("No contacts added yet.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println((i + 1) + ". " + names[i] + " - " + phones[i]);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String searchName = sc.nextLine();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (names[i].equalsIgnoreCase(searchName)) {
                            System.out.println("Found: " + names[i] + " - " + phones[i]);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Contact not found.");
                    }
                    break;

                case 4:
                    System.out.println("Exiting... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 4);

        sc.close();
    }
}
