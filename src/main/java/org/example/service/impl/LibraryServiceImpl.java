package org.example.service.impl;

import org.example.CustomException.GlobleExceptionHandler;
import org.example.comparator.BookComparator;
import org.example.comparator.BookYearComparator;
import org.example.model.Book;
import org.example.model.StudentBookTransaction;
import org.example.service.LibraryService;
import org.example.util.DbConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.*;

public class LibraryServiceImpl implements LibraryService {

    private List<Book> books = new ArrayList<>();
    private Map<Integer, List<String>> borrowedBooks = new HashMap<>();
    private List<StudentBookTransaction> transactions = new LinkedList<>();

    @Override
    public void addBook(Book book) throws GlobleExceptionHandler.InvalidBookOperationException {
        for (Book b : books) {
            if (b.getIsbn().equals(book.getIsbn())) {
                throw new GlobleExceptionHandler.InvalidBookOperationException("Duplicate ISBN not allowed!");
            }
        }
        books.add(book);
    }

    @Override
    public void borrowBook(int studentId, String isbn) throws GlobleExceptionHandler.BookNotAvailableException, GlobleExceptionHandler.InvalidBookOperationException {
        Book found = searchByIsbn(isbn);

        if (!found.isAvailable())
                    {
            throw new GlobleExceptionHandler.BookNotAvailableException("Book already borrowed!");

                    }

        found.setAvailable(false);

        borrowedBooks.computeIfAbsent(studentId, k -> new ArrayList<>()).add(isbn);

        transactions.add(new StudentBookTransaction(studentId, isbn, LocalDate.now(), null));

        System.out.println("Book borrowed successfully!");

    }

    @Override
    public void returnBook(int studentId, String isbn) throws GlobleExceptionHandler.InvalidBookOperationException {
        if (!borrowedBooks.containsKey(studentId) ||
                !borrowedBooks.get(studentId).contains(isbn)) {
            throw new GlobleExceptionHandler.InvalidBookOperationException("This student did not borrow this book!");
        }

        borrowedBooks.get(studentId).remove(isbn);

        Book found = searchByIsbn(isbn);
        found.setAvailable(true);

        // update transaction
        for (StudentBookTransaction txn : transactions) {
            if (txn.getStudentId() == studentId && txn.getIsbn().equals(isbn) && txn.getReturnedDate() == null) {
                txn.setReturnedDate(LocalDate.now());
                break;
            }
        }
    }

    @Override
    public List<Book> listBooksSortedByTitle() {
        ArrayList<Book> sorted = new ArrayList<>(books);
        Collections.sort(sorted);
        return sorted;
    }

    @Override
    public List<Book> listBooksSortedByAuthor()
    {
      List<Book> sorted=  new ArrayList<>(books);
      sorted.sort(new BookComparator());
      return sorted;
    }

    @Override
    public List<Book> listBooksSortedByYear() {
        ArrayList<Book> sortedByYear = new ArrayList<>(books);
        sortedByYear.sort(new BookYearComparator());
        return sortedByYear;
    }

    @Override
    public Book searchByIsbn(String isbn) throws GlobleExceptionHandler.InvalidBookOperationException {
        Iterator<Book> it = books.iterator();

        while (it.hasNext()) {
            Book b = it.next();
            if (b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        throw new GlobleExceptionHandler.InvalidBookOperationException("Book with this ISBN not found");
    }
}
