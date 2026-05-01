package com.lld.library.model;
import com.lld.library.enums.BookStatus;
import java.time.LocalDate;
public class BookItem {
    private final String barcode;
    private final Book book;
    private BookStatus status;
    private LocalDate dueDate;
    private String borrowedByMemberId;
    public BookItem(String barcode, Book book) {
        this.barcode = barcode;
        this.book = book;
        this.status = BookStatus.AVAILABLE;
    }
    public boolean isAvailable() { return status == BookStatus.AVAILABLE; }
    public void checkout(String memberId, int loanDays) {
        this.status = BookStatus.LOANED;
        this.borrowedByMemberId = memberId;
        this.dueDate = LocalDate.now().plusDays(loanDays);
    }
    public void returnItem() {
        this.status = BookStatus.AVAILABLE;
        this.borrowedByMemberId = null;
        this.dueDate = null;
    }
    public double calculateFine() {
        if (dueDate == null || !LocalDate.now().isAfter(dueDate)) return 0;
        long overdueDays = java.time.temporal.ChronoUnit.DAYS.between(dueDate, LocalDate.now());
        return overdueDays * 5.0; // Rs 5 per day
    }
    public String getBarcode() { return barcode; }
    public Book getBook() { return book; }
    public BookStatus getStatus() { return status; }
    public LocalDate getDueDate() { return dueDate; }
    public String getBorrowedByMemberId() { return borrowedByMemberId; }
}