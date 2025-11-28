package org.example.model;

import java.time.LocalDate;

public class PersonBookDetail {
    private Integer personIdentity;
    private int isbn;
    private LocalDate borrowedDate;
    private LocalDate returnedDate;

    public PersonBookDetail(Integer personIdentity, int isbn, LocalDate returnedDate, LocalDate borrowedDate) {
        this.personIdentity = personIdentity;
        this.isbn = isbn;
        this.returnedDate = returnedDate;
        this.borrowedDate = borrowedDate;
    }

    public LocalDate getBorrowedDate() {
        return borrowedDate;
    }

    public int getIsbn() {
        return isbn;
    }

    public Integer getPersonIdentity() {
        return personIdentity;
    }

    public LocalDate getReturnedDate() {
        return returnedDate;
    }

    public PersonBookDetail(){

    }

    public void setBorrowedDate(LocalDate borrowedDate) {
        this.borrowedDate = borrowedDate;
    }

    public void setPersonIdentity(Integer personIdentity) {
        this.personIdentity = personIdentity;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public void setReturnedDate(LocalDate returnedDate) {
        this.returnedDate = returnedDate;
    }

    @Override
    public String toString() {
        return "PersonBookDetail{" +
                "borrowedDate=" + borrowedDate +
                ", personIdentity=" + personIdentity +
                ", isbn='" + isbn + '\'' +
                ", returnedDate=" + returnedDate +
                '}';
    }
}
