package org.example.spring.service;


import org.example.spring.dto.BookBestsellerDTO;
import org.example.spring.dto.BookPublisherDTO;
import org.example.spring.model.Book;
import org.example.spring.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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

    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Книгу не знайдено за id=" + id));
    }

    public Book createBook(Book book) {
        if (book.getId() != null) {
            throw new IllegalArgumentException("Id не повинно бути пустим");
        }
        if (book.getPages() == null || book.getPages() <= 0) {
            throw new IllegalArgumentException("Сторінок повинно бути більше 0");
        }
        return bookRepository.save(book);
    }

    @Transactional
    public Book updateBook(Long id, String title, String author, String genre,
                           String publisher, Integer yearPublished,
                           Integer pages, String description,
                           Integer circulation, Boolean bestseller) {

        var book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Книгу не знайдено за id=" + id));

        if (title != null && !title.isEmpty()) book.setTitle(title);
        if (author != null && !author.isEmpty()) book.setAuthor(author);
        if (genre != null && !genre.isEmpty()) book.setGenre(genre);
        if (publisher != null && !publisher.isEmpty()) book.setPublisher(publisher);
        if (yearPublished != null) book.setYearPublished(yearPublished);
        if (pages != null && pages > 0) book.setPages(pages);
        if (description != null) book.setDescription(description);
        if (circulation != null) book.setCirculation(circulation);
        if (bestseller != null) book.setBestseller(bestseller);

        return book;
    }

    public void deleteBook(Long id) {
        if (bookRepository.findById(id).isEmpty()) {
            throw new IllegalArgumentException("Книгу не знайдено за id=" + id);
        }
        bookRepository.deleteById(id);
    }

    public List<Book> searchByTitle(String title) {
        return bookRepository.findByTitleContainingIgnoreCase(title);
    }

    public List<Book> searchByAuthor(String author) {
        return bookRepository.findByAuthorContainingIgnoreCase(author);
    }

    public List<Book> searchByPages(Integer pages) {
        return bookRepository.findByPages(pages);
    }

    public Optional<Book> findLatestBookByAuthor(String author) {
        return bookRepository.findLatestBookByAuthor(author);
    }

    public List<BookPublisherDTO> findByPublisher2024(String publisher) {
        return bookRepository.findByPublisherAnd2024(publisher);
    }

    public List<Book> searchByYear(Integer year) {
        return bookRepository.findByYearPublished(year);
    }

    public List<Book> searchByGenreAuthorYear(String genre, String author, Integer year) {
        return bookRepository.findByGenreAndAuthorAndYearPublished(genre, author, year);
    }

    public List<BookBestsellerDTO> findBestsellers() {
        return bookRepository.findAllBestsellers();
    }

    public List<Book> searchByDescriptionKeyword(String keyword) {
        return bookRepository.findByDescriptionContainingIgnoreCase(keyword);
    }
}
