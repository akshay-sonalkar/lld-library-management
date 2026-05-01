package com.lld.library.model;
import java.util.List;
public class Book {
    private final String isbn;
    private final String title;
    private final List<String> authors;
    private final String subject;
    public Book(String isbn, String title, List<String> authors, String subject) {
        this.isbn = isbn; this.title = title; this.authors = authors; this.subject = subject;
    }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public List<String> getAuthors() { return authors; }
    public String getSubject() { return subject; }
    @Override public String toString() { return title + " by " + authors; }
}