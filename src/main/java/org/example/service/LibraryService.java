package org.example.service;


import org.example.customException.IdDoesNotFoundException;

import java.sql.SQLException;

public interface LibraryService {


    void borrowBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException;

    void returnBook(int personId, int bookId) throws SQLException, IdDoesNotFoundException;

    void showIssuedBooks(int personId, int issueBid) throws SQLException, IdDoesNotFoundException;
}
//in my main class i want  admin and user if ohter persont and other user is not eligible for this