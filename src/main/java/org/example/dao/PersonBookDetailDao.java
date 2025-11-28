package org.example.dao;

import org.example.model.PersonBookDetail;

import java.sql.SQLException;

public interface PersonBookDetailDao {
    void borrowBook(PersonBookDetail detail) throws SQLException;
    void returnBook(int personId, int isbn) throws SQLException;
    boolean isBookBorrowed(int isbn) throws SQLException;

}
