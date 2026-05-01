package com.lld.library;
import com.lld.library.catalog.Catalog;
import com.lld.library.model.*;
import java.util.*;
public class Library {
    private static Library instance;
    private final String name;
    private final Catalog catalog = new Catalog();
    private final Map<String, Member> members = new HashMap<>();
    private static final int LOAN_DAYS = 14;

    private Library(String name) { this.name = name; }
    public static synchronized Library getInstance(String name) {
        if (instance == null) instance = new Library(name);
        return instance;
    }

    public void registerMember(Member member) { members.put(member.getMemberId(), member); }
    public void addBook(Book book) { catalog.addBook(book); }
    public void addBookItem(BookItem item) { catalog.addBookItem(item); }

    public BookItem checkoutBook(String memberId, String isbn) {
        Member member = members.get(memberId);
        if (member == null) throw new IllegalArgumentException("Member not found: " + memberId);
        if (!member.canBorrow()) throw new IllegalStateException(member + " has reached max borrow limit");

        BookItem item = catalog.findAvailableItem(isbn)
            .orElseThrow(() -> new RuntimeException("No available copy of ISBN " + isbn));

        item.checkout(memberId, LOAN_DAYS);
        member.addBorrowedBook(item);
        System.out.println(member + " borrowed: " + item.getBook() + " (due: " + item.getDueDate() + ")");
        return item;
    }

    public double returnBook(String memberId, String barcode) {
        Member member = members.get(memberId);
        BookItem item = member.getBorrowedBooks().stream()
            .filter(b -> b.getBarcode().equals(barcode)).findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Book not found in member's loans"));
        double fine = item.calculateFine();
        item.returnItem();
        member.removeBorrowedBook(item);
        System.out.println(member + " returned: " + item.getBook() + (fine > 0 ? " | Fine: Rs " + fine : ""));
        return fine;
    }

    public List<Book> searchByTitle(String title) { return catalog.searchByTitle(title); }
    public List<Book> searchByAuthor(String author) { return catalog.searchByAuthor(author); }
}
