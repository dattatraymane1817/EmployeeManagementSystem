package org.example;

import org.example.customException.IdDoesNotFoundException;
import org.example.model.Book;
import org.example.model.Person;
import org.example.service.BookService;
import org.example.service.LibraryService;
import org.example.service.PersonService;
import org.example.service.impl.BookServiceImpl;
import org.example.service.impl.LibraryServiceImpl;
import org.example.service.impl.PersonServiceImpl;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PersonServiceImpl personService = new PersonServiceImpl();
        BookService bookService = new BookServiceImpl();
        LibraryService libraryService = new LibraryServiceImpl();

        while (true) {
            System.out.println("\n========== LIBRARY MANAGEMENT ==========");
            System.out.println("1. Add Person");
            System.out.println("2. View All Persons");
            System.out.println("3. Add Book");
            System.out.println("4. View All Books");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. Exit");
            System.out.println("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            try {
                switch (choice) {

                    case 1:
                        System.out.println("Enter Person ID:");
                        int pid = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter Name:");
                        String pname = sc.nextLine();

                        System.out.println("Enter Email:");
                        String email = sc.nextLine();

                        Person person = new Person(pid, pname, email);
                        personService.save(person);

                        System.out.println("Person Added Successfully!");
                        break;

                    case 2:
                        List<Person> allPersons = personService.getAll();
                        System.out.println("\n--- All Persons ---");
                        allPersons.forEach(System.out::println);
                        break;

                    case 3:
                        System.out.println("Enter Book isbn:");
                        int bookId = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter Title:");
                        String title = sc.nextLine();

                        System.out.println("Enter Author:");
                        String author = sc.nextLine();

                        System.out.println("Enter publish Year");
                        int publishYear=sc.nextInt();

                        Book b = new Book(bookId, title, author,publishYear);
                        bookService.addBook(b);

                        System.out.println("Book Added Successfully!");
                        break;

                    case 4:
                        List<Book> allBooks = bookService.getAllBooks();
                        System.out.println("\n--- All Books ---");
                        allBooks.forEach(System.out::println);
                        break;

                    case 5:
                        System.out.println("Enter Person ID:");
                        int issuePid = sc.nextInt();

                        System.out.println("Enter Book ID:");
                        int issueBid = sc.nextInt();

                        libraryService.showIssuedBooks(issuePid, issueBid);
                        System.out.println("Book Issued Successfully!");
                        break;

                    case 6:
                        System.out.println("Enter Person ID:");
                        int retPid = sc.nextInt();

                        System.out.println("Enter Book ID:");
                        int retBid = sc.nextInt();

                        libraryService.returnBook(retPid, retBid);
                        System.out.println("Book Returned Successfully!");
                        break;

                    case 7:
                        System.out.println("Exiting...");
                        return;

                    default:
                        System.out.println("Invalid Option! Try Again.");
                }
            }
            catch (SQLException | IdDoesNotFoundException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        }
    }
}
