package com.example.edumarket.utils;

import com.example.edumarket.models.Book;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    private static BookRepository instance;
    private List<Book> books;

    private BookRepository() {
        books = new ArrayList<>();
        // Adding some sample data
        books.add(new Book("Android Development", "John Doe", "john@example.com", 25.0, 5, "FNB", null, null, false));
        books.add(new Book("Java Programming", "Jane Smith", "jane@example.com", 30.0, 2, "Standard Bank", null, null, true));
    }

    public static BookRepository getInstance() {
        if (instance == null) instance = new BookRepository();
        return instance;
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void updateBook(Book updatedBook) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getId().equals(updatedBook.getId())) {
                books.set(i, updatedBook);
                return;
            }
        }
    }

    public void deleteBook(String id) {
        books.removeIf(book -> book.getId().equals(id));
    }

    public List<Book> getBooks() {
        return books;
    }
    
    public Book getBookById(String id) {
        for (Book book : books) {
            if (book.getId().equals(id)) return book;
        }
        return null;
    }
}