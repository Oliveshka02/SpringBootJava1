package org.example.spring.controller;


import org.example.spring.dto.BookBestsellerDTO;
import org.example.spring.dto.BookPublisherDTO;
import org.example.spring.model.Book;
import org.example.spring.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    @Autowired
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return bookService.getBookById(id);
    }

    @PostMapping
    public Book createBook(@RequestBody Book book) {
        return bookService.createBook(book);
    }

    @PutMapping("/{id}")
    public Book updateBook(
            @PathVariable Long id,
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String author,
            @RequestParam(required = false) String genre,
            @RequestParam(required = false) String publisher,
            @RequestParam(required = false) Integer yearPublished,
            @RequestParam(required = false) Integer pages,
            @RequestParam(required = false) String description,
            @RequestParam(required = false) Integer circulation,
            @RequestParam(required = false) Boolean bestseller) {

        return bookService.updateBook(id, title, author, genre, publisher,
                yearPublished, pages, description, circulation, bestseller);
    }

    @DeleteMapping("/{id}")
    public void deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
    }


    @GetMapping("/search/title")
    public List<Book> searchByTitle(@RequestParam String title) {
        return bookService.searchByTitle(title);
    }

    @GetMapping("/search/author")
    public List<Book> searchByAuthor(@RequestParam String author) {
        return bookService.searchByAuthor(author);
    }

    @GetMapping("/search/pages")
    public List<Book> searchByPages(@RequestParam Integer pages) {
        return bookService.searchByPages(pages);
    }

    @GetMapping("/search/latest")
    public Optional<Book> findLatestByAuthor(@RequestParam String author) {
        return bookService.findLatestBookByAuthor(author);
    }

    @GetMapping("/search/publisher2024")
    public List<BookPublisherDTO> findByPublisher2024(@RequestParam String publisher) {
        return bookService.findByPublisher2024(publisher);
    }

    @GetMapping("/search/year")
    public List<Book> searchByYear(@RequestParam Integer year) {
        return bookService.searchByYear(year);
    }

    @GetMapping("/search/filter")
    public List<Book> searchByGenreAuthorYear(
            @RequestParam String genre,
            @RequestParam String author,
            @RequestParam Integer year) {
        return bookService.searchByGenreAuthorYear(genre, author, year);
    }

    @GetMapping("/search/bestsellers")
    public List<BookBestsellerDTO> findBestsellers() {
        return bookService.findBestsellers();
    }

    @GetMapping("/search/description")
    public List<Book> searchByDescription(@RequestParam String keyword) {
        return bookService.searchByDescriptionKeyword(keyword);
    }
}