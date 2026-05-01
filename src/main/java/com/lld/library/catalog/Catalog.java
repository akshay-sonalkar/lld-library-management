package com.lld.library.catalog;
import com.lld.library.model.Book;
import com.lld.library.model.BookItem;
import java.util.*;
import java.util.stream.Collectors;
public class Catalog {
    private final Map<String, Book> booksByIsbn = new HashMap<>();
    private final Map<String, List<BookItem>> itemsByIsbn = new HashMap<>();

    public void addBook(Book book) { booksByIsbn.put(book.getIsbn(), book); }

    public void addBookItem(BookItem item) {
        itemsByIsbn.computeIfAbsent(item.getBook().getIsbn(), k -> new ArrayList<>()).add(item);
    }

    public Optional<BookItem> findAvailableItem(String isbn) {
        return itemsByIsbn.getOrDefault(isbn, List.of()).stream()
            .filter(BookItem::isAvailable).findFirst();
    }

    public List<Book> searchByTitle(String title) {
        return booksByIsbn.values().stream()
            .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
            .collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String author) {
        return booksByIsbn.values().stream()
            .filter(b -> b.getAuthors().stream().anyMatch(a -> a.toLowerCase().contains(author.toLowerCase())))
            .collect(Collectors.toList());
    }
}
