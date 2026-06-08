package com.example.book;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) throws SQLException {
        Database.initSchema();
        BookDao bookDao = new BookDao();

        Book created = bookDao.create(new Book("The Hobbit", "J.R.R. Tolkien", 1937));
        System.out.println("Created: " + created);

        Book updated = new Book(created.getId(), "The Hobbit", "J.R.R. Tolkien", 1937);
        updated.setTitle("The Hobbit (Updated Edition)");
        bookDao.update(updated);
        System.out.println("Updated: " + bookDao.findById(created.getId()).orElseThrow());

        bookDao.create(new Book("1984", "George Orwell", 1949));
        bookDao.create(new Book("To Kill a Mockingbird", "Harper Lee", 1960));

        System.out.println("\nAll books:");
        for (Book book : bookDao.findAll()) {
            System.out.println("  " + book);
        }

        boolean deleted = bookDao.delete(created.getId());
        System.out.println("\nDeleted book id=" + created.getId() + ": " + deleted);

        System.out.println("\nRemaining books:");
        for (Book book : bookDao.findAll()) {
            System.out.println("  " + book);
        }
    }
}
