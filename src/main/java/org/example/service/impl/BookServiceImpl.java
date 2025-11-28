package org.example.service.impl;

import org.example.customException.IdDoesNotFoundException;
import org.example.dao.BookDao;
import org.example.dao.impl.BookDaoImpl;
import org.example.model.Book;
import org.example.service.BookService;

import java.sql.SQLException;
import java.util.List;

public class BookServiceImpl implements BookService {
    private final BookDao bookDao;

    public BookServiceImpl() {
        this.bookDao = new BookDaoImpl();
    }

    @Override
    public void addBook(Book book) throws SQLException {
        bookDao.addBook(book);
    }

    @Override
    public Book getBookById(int id) throws SQLException, IdDoesNotFoundException {
        return bookDao.getByIsbn(id);
    }

    @Override
    public List<Book> getAllBooks() throws SQLException {
        return bookDao.getAllBooks();
    }

    @Override
    public void deleteBook(int id) throws SQLException, IdDoesNotFoundException {
        bookDao.deleteBook(id);
    }
}
