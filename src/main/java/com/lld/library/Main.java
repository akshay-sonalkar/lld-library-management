package com.lld.library;
import com.lld.library.model.*;
import java.util.List;
public class Main {
    public static void main(String[] args) {
        Library lib = Library.getInstance("City Library");

        Book b1 = new Book("978-0-13-468599-1", "Effective Java", List.of("Joshua Bloch"), "Programming");
        Book b2 = new Book("978-0-13-110362-7", "The C Programming Language", List.of("Kernighan", "Ritchie"), "Programming");
        lib.addBook(b1); lib.addBook(b2);
        lib.addBookItem(new BookItem("BC001", b1));
        lib.addBookItem(new BookItem("BC002", b1));
        lib.addBookItem(new BookItem("BC003", b2));

        Member m1 = new Member("M001", "Alice", "alice@email.com");
        Member m2 = new Member("M002", "Bob", "bob@email.com");
        lib.registerMember(m1); lib.registerMember(m2);

        lib.checkoutBook("M001", "978-0-13-468599-1");
        lib.checkoutBook("M002", "978-0-13-468599-1");

        List<Book> results = lib.searchByTitle("Java");
        System.out.println("Search 'Java': " + results);

        lib.returnBook("M001", "BC001");
    }
}
