package org.example.dao.impl;

import org.example.customException.IdDoesNotFoundException;
import org.example.dao.PersonDao;
import org.example.model.Person;
import org.example.util.DbConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonDaoImpl implements PersonDao {


    @Override
    public void save(Person person) throws SQLException {

        String sql = "INSERT INTO \"EmployeeManagement\".person(personIdentity, name, email) VALUES (?, ?, ?)";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, person.getPersonIdentity());
            ps.setString(2, person.getName());
            ps.setString(3, person.getEmail());
            // Make sure getter exists

            int i = ps.executeUpdate();

        }
    }

    @Override
    public void addPerson(Person person) {
        try {
            save(person);
        } catch (SQLException e) {
            throw new RuntimeException("Error inserting person → " + e.getMessage());
        }
    }

    @Override
    public Person getById(int personIdentity) throws SQLException, IdDoesNotFoundException {

        String sql = "SELECT personIdentity, name, email FROM person WHERE id = ?";

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, personIdentity);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Person p = new Person();
                p.setPersonIdentity(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setEmail(rs.getString("email"));

                return p;
            }
        }

        throw new IdDoesNotFoundException("Student with personIdentity " + personIdentity+ " not found");
    }

    @Override
    public List<Person> getAll() throws SQLException {

        String sql = "SELECT personIdentity, name, email FROM student";
        List<Person> list = new ArrayList<>();

        try (Connection connection = DbConnection.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Person p = new Person();
                p.setPersonIdentity(rs.getInt("personIdentity"));
                p.setName(rs.getString("name"));
                p.setEmail(rs.getString("email"));

                list.add(p);
            }
        }

        return list;
    }
}
