package org.example.dao.impl;

import org.example.dao.PersonBookDetailDao;
import org.example.model.PersonBookDetail;
import org.example.util.DbConnection;

import java.sql.*;
import java.time.LocalDate;

public class PersonBookDetailDaoImpl implements PersonBookDetailDao {

    @Override
    public void borrowBook(PersonBookDetail detail) throws SQLException {
        String sql = "INSERT INTO personBookDetail(personIdentity, isbn, borrowedDate) VALUES (?, ?, ?)";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, detail.getPersonIdentity());
            ps.setInt(2, detail.getIsbn());
            ps.setDate(3, Date.valueOf(detail.getBorrowedDate()));

            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void returnBook(int personId, int isbn) throws SQLException {
        String sql = "UPDATE personBookDetail SET returnedDate = ? WHERE personIdentity=? AND isbn=?";

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(LocalDate.now()));
            ps.setInt(2, personId);
            ps.setInt(3, isbn);

            ps.executeUpdate();
        }
    }

    @Override
    public boolean isBookBorrowed(int isbn) throws SQLException {
        String sql = """
                SELECT * FROM personBookDetail 
                WHERE isbn = ? AND returnedDate IS NULL
                """;

        try (Connection con = DbConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, isbn);
            ResultSet rs = ps.executeQuery();

            return rs.next();
        }
    }
}
