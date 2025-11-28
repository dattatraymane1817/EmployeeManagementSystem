package org.example.dao;


import org.example.model.Book;

import java.sql.SQLException;
import java.util.List;

public interface BookDao {
    void addBook(Book book) throws SQLException;
    Book getByIsbn(int isbn) throws SQLException;
    List<Book> getAllBooks() throws SQLException;
    void updateBookAvailability(int isbn, boolean available)throws SQLException;

    void deleteBook(int id);
}
