package org.example.dao.impl;

import org.example.dao.BookDao;
import org.example.model.Book;
import org.example.util.DbConnection;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDaoImpl implements BookDao {

    @Override
    public void addBook(Book book) throws SQLException {
        String sql = "INSERT INTO Book(isbn, title, author, publishYear, isAvailable) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, book.getIsbn());
            ps.setString(2, book.getTitle());
            ps.setString(3, book.getAuthor());
            ps.setInt(4, book.getPublishYear());
            ps.setBoolean(5, book.isAvailable());

            ps.executeUpdate();
        }
    }

    @Override
    public Book getByIsbn(int isbn) throws SQLException {
        String sql = "SELECT * FROM book WHERE isbn=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, isbn);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Book book = new Book();
                book.setIsbn(rs.getInt("isbn"));
                book.setTitle(rs.getString("title"));
                book.setAuthor(rs.getString("author"));
                book.setPublishYear(rs.getInt("publishYear"));
                book.setAvailable(rs.getBoolean("isAvailable"));
                return book;
            }
        }
        return null;
    }

    @Override
    public void updateBookAvailability(int isbn, boolean available) throws SQLException {
        String sql = "update book SET isAvailable=? WHERE isbn=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBoolean(1, available);
            ps.setInt(2, isbn);

            ps.executeUpdate();
        }
    }

    @Override
    public void deleteBook(int id) {

    }

    @Override
    public List<Book> getAllBooks() throws SQLException {
        String sql = "SELECT * FROM book";
        List<Book> list = new ArrayList<>();

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Book b = new Book();
                b.setIsbn(rs.getInt("isbn"));
                b.setTitle(rs.getString("title"));
                b.setAuthor(rs.getString("author"));
                b.setPublishYear(rs.getInt("publishYear"));
                b.setAvailable(rs.getBoolean("isAvailable"));
                list.add(b);
            }
        }
        return list;
    }

}
