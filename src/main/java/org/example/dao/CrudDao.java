package org.example.dao;

import org.example.CustomException.GlobleExceptionHandler;

import java.sql.SQLException;
import java.util.List;

public interface CrudDao<T> {
    void save(T t) throws SQLException;
    T getById(int id) throws SQLException, GlobleExceptionHandler.IdDoesNotFoundException;
    List<T> getAll() throws SQLException;
    void update(T t);
    void delete(int id);
}
