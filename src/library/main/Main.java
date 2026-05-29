package library.main;

import library.models.Library;
import library.models.Book;
import library.models.Member;
import library.exceptions.ItemNotAvailableException;
import library.exceptions.ItemNotFoundException;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("***************");
        System.out.println("  library management system");
        System.out.println("***************");

        Library lib = new Library("city library");

        lib.addItem(new Book("b001", "crime and punishment", "fyodor dostoevsky"));
        lib.addItem(new Book("b002", "The Brothers Karamazov", "dostoevsky"));
        lib.addItem(new Book("b003", "notes from underground", "Fyodor Dostoevsky"));

        lib.addMember(new Member("m001", "Motii"));
        lib.addMember(new Member("m002", "Roba"));

        boolean running = true;

        while (running) {
            showMenu();

            System.out.print("choice: ");
            String input = sc.nextLine().trim();

            try {
                switch (input) {
                    case "1":
                        lib.showAllItems();
                        break;

                    case "2":
                        lib.showAllMembers();
                        break;

                    case "3":
                        addBook(lib);
                        break;

                    case "4":
                        System.out.print("enter item id: ");
                        String bid = sc.nextLine().trim();
                        lib.borrowItem(bid);
                        break;

                    case "5":
                        System.out.print("enter item id: ");
                        String rid = sc.nextLine().trim();
                        lib.returnItem(rid);
                        break;

                    case "6":
                        System.out.print("search: ");
                        String kw = sc.nextLine().trim();
                        lib.searchByTitle(kw);
                        break;

                    case "7":
                        addMember(lib);
                        break;

                    case "0":
                        System.out.println("bye.");
                        running = false;
                        break;

                    default:
                        System.out.println("invalid option.");
                }

            } catch (ItemNotFoundException e) {
                System.out.println("not found: " + e.getMessage());

            } catch (ItemNotAvailableException e) {
                System.out.println("not available: " + e.getMessage());

            } catch (Exception e) {
                System.out.println("error: " + e.getMessage());
            }

            System.out.println();
        }

        sc.close();
    }

    private static void showMenu() {
        System.out.println("***************");
        System.out.println("1. view all items");
        System.out.println("2. view all members");
        System.out.println("3. add a book");
        System.out.println("4. borrow item");
        System.out.println("5. return item");
        System.out.println("6. search by title");
        System.out.println("7. register member");
        System.out.println("0. exit");
        System.out.println("***************");
    }

    private static void addBook(Library lib) {
        System.out.print("book id: ");
        String id = sc.nextLine().trim();
        System.out.print("title: ");
        String title = sc.nextLine().trim();
        System.out.print("author: ");
        String author = sc.nextLine().trim();

        if (id.isEmpty() || title.isEmpty() || author.isEmpty()) {
            throw new IllegalArgumentException("all fields are required.");
        }

        lib.addItem(new Book(id, title, author));
    }

    private static void addMember(Library lib) {
        System.out.print("member id: ");
        String id = sc.nextLine().trim();
        System.out.print("name: ");
        String name = sc.nextLine().trim();

        if (id.isEmpty() || name.isEmpty()) {
            throw new IllegalArgumentException("all fields are required.");
        }

        lib.addMember(new Member(id, name));
    }
}
