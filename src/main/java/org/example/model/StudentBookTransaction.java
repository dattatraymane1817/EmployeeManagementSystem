package org.example.model;

import java.time.LocalDate;

public class StudentBookTransaction {
    private int studentId;
    private String isbn;
    private LocalDate borrowedDate;
    private LocalDate returnedDate;  // null until returned

    /**
     *
     * @param studentId
     * @param isbn
     * @param borrowedDate
     * @param returnedDate
     */
    public StudentBookTransaction(int studentId, String isbn, LocalDate borrowedDate, LocalDate returnedDate) {
        this.studentId = studentId;
        this.isbn = isbn;
        this.borrowedDate = borrowedDate;
        this.returnedDate = returnedDate;
    }

    public void StudentBookTransactionDao(){

    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public String getIsbn() {
        return isbn;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setReturnedDate(LocalDate returnedDate) {
        this.returnedDate = returnedDate;
    }

    public void setBorrowedDate(LocalDate borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }
}
