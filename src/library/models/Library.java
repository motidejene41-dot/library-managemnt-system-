package library.models;

import java.util.ArrayList;
import library.exceptions.ItemNotFoundException;
import library.exceptions.ItemNotAvailableException;

public class Library {

    private ArrayList<Member> members;
    private String name;
    private ArrayList<LibraryItem> items;

    public Library(String name) {
        this.name = name;
        items = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    public String getName() { return name; }

    public void addMember(Member m) {
        members.add(m);
        System.out.println("registered: " + m.getName());
    }

    public void showAllMembers() {
        if (members.isEmpty()) {
            System.out.println("no members yet.");
            return;
        }
        System.out.println("\n***************");
        for (Member m : members) {
            System.out.println(m);
        }
        System.out.println("***************");
    }

    public void addItem(LibraryItem item) {
        items.add(item);
        System.out.println("added: " + item.getTitle());
    }

    public void borrowItem(String id) {
        LibraryItem item = findById(id);
        if (!item.isAvailable()) {
            throw new ItemNotAvailableException("sorry, '" + item.getTitle() + "' is already borrowed.");
        }
        item.setAvailable(false);
        System.out.println("borrowed: " + item.getTitle());
    }

    public void showAllItems() {
        if (items.isEmpty()) {
            System.out.println("no items yet.");
            return;
        }

        System.out.println("\n***************");
        for (LibraryItem item : items) {
            System.out.println(item.getDetails());
        }
        System.out.println("***************");
    }

    public void returnItem(String id) {
        LibraryItem item = findById(id);

        if (item.isAvailable()) {
            System.out.println("this item was not borrowed.");
            return;
        }
        item.setAvailable(true);
        System.out.println("returned: " + item.getTitle());
    }

    public void searchByTitle(String keyword) {
        System.out.println("\nsearch results for: " + keyword);
        boolean found = false;
        for (LibraryItem item : items) {
            if (item.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(item.getDetails());
                found = true;
            }
        }
        if (!found) {
            System.out.println("nothing found.");
        }
    }

    private LibraryItem findById(String id) {
        for (LibraryItem item : items) {
            if (item.getId().equalsIgnoreCase(id)) {
                return item;
            }
        }
        throw new ItemNotFoundException("no item with id: " + id);
    }
}
