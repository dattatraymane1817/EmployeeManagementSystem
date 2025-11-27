package org.example;

import org.example.CustomException.GlobleExceptionHandler;
import org.example.model.Book;
import org.example.service.LibraryService;
import org.example.service.impl.LibraryServiceImpl;

import java.util.List;
import java.util.Scanner;
public class Main {
    static void main() throws GlobleExceptionHandler.InvalidBookOperationException {

               LibraryService Libraryservice = new LibraryServiceImpl();
                Scanner sc = new Scanner(System.in);

                while (true) {


                    System.out.println("1. Add Book");
                    System.out.println("2. Borrow Book");
                    System.out.println("3. Return Book");
                    System.out.println("4. List All Books Sorted by Title");
                    System.out.println("5. List All Books Sorted by Author");
                    System.out.println("6. List All Books Sorted by Year");
                    System.out.println("7. Search Book by ISBN");
                    System.out.println("8. Exit");

                    System.out.print("Enter choice: ");

                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) {

                        case 1:
                            System.out.print("Enter ISBN: ");
                            String isbn = sc.nextLine();

                            System.out.print("Enter Title: ");
                            String title = sc.nextLine();

                            System.out.print("Enter Author: ");
                            String author = sc.nextLine();

                            System.out.print("Enter Published Year: ");
                            int year = sc.nextInt();

                            Book book = new Book(isbn, title, author, year, true);
                            Libraryservice.addBook(book);

                            System.out.println("Book added successfully!");
                            break;

                        case 2:
                            System.out.print("Enter Student ID: ");
                            int studentId = sc.nextInt();
                            sc.nextLine();

                            System.out.print("Enter ISBN to Borrow: ");
                            String borrowIsbn = sc.nextLine();

                            try {
                                Libraryservice.borrowBook(studentId, borrowIsbn);
                            } catch (Exception e) {
                                System.out.println("Error: " + e.getMessage());
                            }
                            break;

                    }
                }
            }
        }

