package org.example.service;

import org.example.CustomException.GlobleExceptionHandler;
import org.example.dao.impl.BookDaoImpl;
import org.example.model.Book;

import java.util.List;

public interface LibraryService {

    void addBook(Book book) throws GlobleExceptionHandler.InvalidBookOperationException;
    void borrowBook(int studentId, String isbn) throws GlobleExceptionHandler.BookNotAvailableException, GlobleExceptionHandler.InvalidBookOperationException;
    void returnBook(int studentId, String isbn) throws GlobleExceptionHandler.InvalidBookOperationException;
    List<Book> listBooksSortedByTitle();
    List<Book> listBooksSortedByAuthor();
    List<Book> listBooksSortedByYear();
    Book searchByIsbn(String isbn) throws GlobleExceptionHandler.InvalidBookOperationException;

}
