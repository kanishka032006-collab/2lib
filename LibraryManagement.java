import java.util.Scanner;

public class LibraryManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] id = new String[100];
        String[] title = new String[100];
        String[] author = new String[100];
        String[] status = new String[100];

        int count = 0;
        int choice;

        do {

            System.out.println("\n--- LIBRARY MANAGEMENT SYSTEM ---");
            System.out.println("1. Add New Book");
            System.out.println("2. View All Books");
            System.out.println("3. Search Book");
            System.out.println("4. Borrow Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Enter Book ID: ");
                id[count] = sc.nextLine();

                System.out.print("Enter Book Title: ");
                title[count] = sc.nextLine();

                System.out.print("Enter Author Name: ");
                author[count] = sc.nextLine();

                status[count] = "Available";

                count++;

                System.out.println("Book Added Successfully!");

            }

            else if (choice == 2) {

                for (int i = 0; i < count; i++) {

                    System.out.println("\nBook ID: " + id[i]);
                    System.out.println("Title: " + title[i]);
                    System.out.println("Author: " + author[i]);
                    System.out.println("Status: " + status[i]);
                }

                if (count == 0) {
                    System.out.println("No Books Available");
                }

            }

            else if (choice == 3) {

                System.out.print("Enter Book ID: ");
                String search = sc.nextLine();

                boolean found = false;

                for (int i = 0; i < count; i++) {

                    if (id[i].equals(search)) {

                        System.out.println("Book Found!");
                        System.out.println("Title: " + title[i]);
                        System.out.println("Author: " + author[i]);
                        System.out.println("Status: " + status[i]);

                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Book Not Found");
                }

            }

            else if (choice == 4 || choice == 5) {

                System.out.print("Enter Book ID: ");
                String book = sc.nextLine();

                boolean found = false;

                for (int i = 0; i < count; i++) {

                    if (id[i].equals(book)) {

                        found = true;

                        if (choice == 4) {

                            if (status[i].equals("Available")) {
                                status[i] = "Borrowed";
                                System.out.println("Book Borrowed Successfully!");
                            } else {
                                System.out.println("Book Already Borrowed");
                            }

                        } else {

                            if (status[i].equals("Borrowed")) {
                                status[i] = "Available";
                                System.out.println("Book Returned Successfully!");
                            } else {
                                System.out.println("Book Already Available");
                            }
                        }
                    }
                }

                if (!found) {
                    System.out.println("Book Not Found");
                }

            }

            else if (choice == 6) {
                System.out.println("Thank You!");
            }

            else {
                System.out.println("Invalid Choice");
            }

        } while (choice != 6);

        sc.close();
    }
}
