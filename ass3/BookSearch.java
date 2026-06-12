import java.util.ArrayList;
import java.util.Scanner;

public class BookSearch {
    public static void main(String[] args) {

        ArrayList<String> books = new ArrayList<>();

        books.add("Introduction to Java");
        books.add("Data Structures and Algorithms");
        books.add("Operating System Concepts");
        books.add("Computer Networks");
        books.add("Database Management System");

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter word to search: ");
        String searchWord = scanner.nextLine();

        boolean found = false;

        System.out.println("\nMatching books:");

        for (String book : books) {
            if (book.toLowerCase().contains(searchWord.toLowerCase())) {
                System.out.println(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching book found.");
        }

        scanner.close();
    }
}