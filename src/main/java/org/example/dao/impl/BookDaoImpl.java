package org.example.dao.impl;

import org.example.dao.BookDao;
import org.example.model.Book;
import org.example.util.DbConnection;


import java.util.List;

public class BookDaoImpl implements BookDao {

    public void save(Book book) {

    }

    @Override
    public Book getById(int id) {
        return null;
    }

    @Override
    public List<Book> getAll() {
        return List.of();
    }

    @Override
    public void update(Book book) {

    }

    @Override
    public void delete(int id) {

    }
}
