package org.example.service.impl;

import org.example.customException.IdDoesNotFoundException;
import org.example.dao.PersonBookDetailDao;
import org.example.service.LibraryService;

import java.sql.SQLException;

public class LibraryServiceImpl implements LibraryService {


    private  PersonBookDetailDao personBookDetailDao;

    public LibraryServiceImpl() {
    }


    @Override
    public void borrowBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException {

    }

    @Override
    public void returnBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException {
        personBookDetailDao.returnBook(personId, bookId);
    }

    @Override
    public void showIssuedBooks(int personId, int issueBid) throws SQLException, IdDoesNotFoundException {
        personBookDetailDao.isBookBorrowed(personId);
    }
}
