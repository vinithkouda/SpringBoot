package com.example.rest_api_maven.service;

import com.example.rest_api_maven.model.Book;
import com.example.rest_api_maven.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    private final BookRepository bookRepository;

    @Autowired
    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long id) {
        return bookRepository.findById(id);
    }

    public Book createBook(Book book) {
        if (book.getId() != null) {
            throw new IllegalArgumentException("New book must not already have an ID");
        }
        return bookRepository.save(book);
    }

    public Book UpdateBook(Long id, Book incoming){
        Book b = bookRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Book not found: " + id));

        b.setTitle(incoming.getTitle());
        b.setAuthor(incoming.getAuthor());
        b.setIsbn(incoming.getIsbn());

        // either rely on JPA dirty checking or call save(b)
        return bookRepository.save(b);
    }

    public void deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
        } else {
            throw new RuntimeException("Book not found with id: " + id);
        }
    }
}
