package org.example.service.impl;

import org.example.customException.IdDoesNotFoundException;
import org.example.dao.impl.PersonDaoImpl;
import org.example.model.Person;
import org.example.service.PersonService;

import java.sql.SQLException;
import java.util.List;

public class PersonServiceImpl implements PersonService {
    private PersonDaoImpl personDaoImpl = new PersonDaoImpl();

    public PersonServiceImpl() {
        this.personDaoImpl = personDaoImpl;

    }

    @Override
    public void save(Person person) throws SQLException {
        personDaoImpl.save(person);
    }

    @Override
    public void addPerson(Person person) throws SQLException {
        personDaoImpl.addPerson(person);
    }

    @Override
    public Person getById(int id) throws SQLException, IdDoesNotFoundException {
        return personDaoImpl.getById(id);
    }

    @Override
    public List<Person> getAll() throws SQLException {
        return personDaoImpl.getAll();
    }
}
