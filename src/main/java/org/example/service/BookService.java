package org.example.service;

import org.example.customException.IdDoesNotFoundException;
import org.example.model.Book;

import java.sql.SQLException;
import java.util.List;

public interface BookService {
    void addBook(Book book) throws SQLException;

    Book getBookById(int id) throws SQLException, IdDoesNotFoundException;

    List<Book> getAllBooks() throws SQLException;

    void deleteBook(int id) throws SQLException, IdDoesNotFoundException;
}
