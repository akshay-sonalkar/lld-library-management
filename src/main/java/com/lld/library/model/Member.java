package com.lld.library.model;
import java.util.ArrayList;
import java.util.List;
public class Member {
    private static final int MAX_BOOKS = 5;
    private final String memberId;
    private final String name;
    private final String email;
    private final List<BookItem> borrowedBooks = new ArrayList<>();
    public Member(String memberId, String name, String email) {
        this.memberId = memberId; this.name = name; this.email = email;
    }
    public boolean canBorrow() { return borrowedBooks.size() < MAX_BOOKS; }
    public void addBorrowedBook(BookItem item) { borrowedBooks.add(item); }
    public void removeBorrowedBook(BookItem item) { borrowedBooks.remove(item); }
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public List<BookItem> getBorrowedBooks() { return borrowedBooks; }
    @Override public String toString() { return "Member[" + memberId + "] " + name; }
}