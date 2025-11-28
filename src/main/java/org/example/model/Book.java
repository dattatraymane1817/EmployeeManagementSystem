package org.example.model;

public class Book implements Comparable<Book> {
    private int isbn;
    private String title;
    private String author;
    private int publishYear;
    private boolean isAvailable;

    public Book(int isbn, String title, String author, int publishYear, boolean isAvailable) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.publishYear = publishYear;
        this.isAvailable = isAvailable;
    }

    public Book() {

    }

    public Book(int isbn, String title, String author, int publishYear) {
    }

    public String getAuthor() {
        return author;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public int getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public int getPublishYear() {
        return publishYear;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public void setIsbn(int isbn) {
        this.isbn = isbn;
    }

    public void setPublishYear(int publishYear) {
        this.publishYear = publishYear;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "author='" + author + '\'' +
                ", isbn=" + isbn +
                ", title='" + title + '\'' +
                ", publishYear=" + publishYear +
                ", isAvailable=" + isAvailable +
                '}';
    }

    @Override
    public int compareTo(Book o) {
        return this.title.compareToIgnoreCase(o.title);
    }
}
