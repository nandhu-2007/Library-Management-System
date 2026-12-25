
import java.util.*;
import java.time.*;
import java.io.*;

public class Main {

    static HashMap<String, String> books = new HashMap<>();
    static ArrayList<String> members = new ArrayList<>();
    static HashMap<String, String> issued = new HashMap<>();
    static HashMap<String, LocalDate> dates = new HashMap<>();

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadData();

        while (true) {

            System.out.println("\n1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Search Book");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Display Books");
            System.out.println("7. Overdue Books");
            System.out.println("8. Sort Books");
            System.out.println("9. Exit");

            System.out.print("Enter choice: ");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    addBook();
                    break;

                case 2:
                    addMember();
                    break;

                case 3:
                    searchBook();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    displayBooks();
                    break;

                case 7:
                    overdueBooks();
                    break;

                case 8:
                    sortBooks();
                    break;

                case 9:
                    saveData();
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void addBook() {

        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        if (books.containsKey(isbn)) {
            System.out.println("Book already exists!");
            return;
        }

        System.out.print("Enter Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author: ");
        String author = sc.nextLine();

        books.put(isbn, title + "," + author);

        System.out.println("Book added!");
        saveData();
    }

    static void addMember() {

        System.out.print("Enter Member ID: ");
        String id = sc.nextLine();

        if (members.contains(id)) {
            System.out.println("Member already exists!");
            return;
        }

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        members.add(id + "," + name);

        System.out.println("Member added!");
        saveData();
    }

    static void searchBook() {

        System.out.print("Enter title or author: ");
        String key = sc.nextLine().toLowerCase();

        for (String isbn : books.keySet()) {

            String details = books.get(isbn);

            if (details.toLowerCase().contains(key)) {
                System.out.println(isbn + " : " + details);
            }
        }
    }

    static void issueBook() {

        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        System.out.print("Enter Member ID: ");
        String id = sc.nextLine();

        if (!books.containsKey(isbn)) {
            System.out.println("Book not found!");
            return;
        }

        if (!members.stream().anyMatch(m -> m.startsWith(id + ","))) {
            System.out.println("Member not found!");
            return;
        }

        if (issued.containsKey(isbn)) {
            System.out.println("Book already issued!");
            return;
        }

        issued.put(isbn, id);
        dates.put(isbn, LocalDate.now());

        System.out.println("Book issued successfully!");
        System.out.println("Due Date: " +
                LocalDate.now().plusDays(14));

        saveData();
    }

    static void returnBook() {

        System.out.print("Enter ISBN: ");
        String isbn = sc.nextLine();

        if (issued.containsKey(isbn)) {

            issued.remove(isbn);
            dates.remove(isbn);

            System.out.println("Book returned!");
            saveData();

        } else {
            System.out.println("Book is not issued!");
        }
    }

    static void displayBooks() {

        for (String isbn : books.keySet()) {

            System.out.println(isbn + " : " + books.get(isbn));

            if (issued.containsKey(isbn))
                System.out.println("Status: Issued");
            else
                System.out.println("Status: Available");
        }
    }

    static void overdueBooks() {

        for (String isbn : dates.keySet()) {

            LocalDate due = dates.get(isbn).plusDays(14);

            if (due.isBefore(LocalDate.now())) {
                System.out.println("Overdue Book: " +
                        books.get(isbn));
                System.out.println("Due Date: " + due);
            }
        }
    }

    static void sortBooks() {

        ArrayList<String> list = new ArrayList<>();

        for (String isbn : books.keySet()) {
            list.add(books.get(isbn));
        }

        list.sort(Comparator.naturalOrder());

        System.out.println("Books in sorted order:");

        for (String book : list) {
            System.out.println(book);
        }
    }

    static void saveData() {

        try {
            File folder = new File("data");
            folder.mkdir();

            PrintWriter pw = new PrintWriter("data/books.txt");

            for (String isbn : books.keySet()) {
                pw.println(isbn + "," + books.get(isbn));
            }

            pw.close();

            pw = new PrintWriter("data/members.txt");

            for (String m : members) {
                pw.println(m);
            }

            pw.close();

            pw = new PrintWriter("data/issued.txt");

            for (String isbn : issued.keySet()) {
                pw.println(isbn + "," + issued.get(isbn)
                        + "," + dates.get(isbn));
            }

            pw.close();

        } catch (Exception e) {
            System.out.println("Error saving data!");
        }
    }

    static void loadData() {

        try {
            File f = new File("data/books.txt");

            if (f.exists()) {
                Scanner file = new Scanner(f);

                while (file.hasNextLine()) {
                    String[] a = file.nextLine().split(",", 3);
                    books.put(a[0], a[1] + "," + a[2]);
                }

                file.close();
            }

            f = new File("data/members.txt");

            if (f.exists()) {
                Scanner file = new Scanner(f);

                while (file.hasNextLine()) {
                    members.add(file.nextLine());
                }

                file.close();
            }

            f = new File("data/issued.txt");

            if (f.exists()) {
                Scanner file = new Scanner(f);

                while (file.hasNextLine()) {
                    String[] a = file.nextLine().split(",");

                    issued.put(a[0], a[1]);
                    dates.put(a[0], LocalDate.parse(a[2]));
                }

                file.close();
            }

        } catch (Exception e) {
            System.out.println("Error loading data!");
        }
    }
}
