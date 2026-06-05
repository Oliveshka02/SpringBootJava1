package org.example.spring.repository;

import org.example.spring.dto.BookBestsellerDTO;
import org.example.spring.dto.BookPublisherDTO;
import org.example.spring.dto.BookSearchDTO;
import org.example.spring.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface BookRepository extends JpaRepository<Book, Long> {

    //пошук за назвою
    List<Book> findByTitleContainingIgnoreCase(String title);

    //пошук за автором
    List<Book> findByAuthorContainingIgnoreCase(String author);

    //пошук за кількістю сторінок
    List<Book> findByPages(Integer pages);

    //остання книга автора (максимальний рік)
    @Query("SELECT b FROM Book b WHERE b.author = :author AND b.yearPublished = " +
            "(SELECT MAX(b2.yearPublished) FROM Book b2 WHERE b2.author = :author)")
    Optional<Book> findLatestBookByAuthor(@Param("author") String author);

    //книги видавництва 2024
    @Query("SELECT new org.example.spring.dto.BookPublisherDTO(b.title, b.author) " +
            "FROM Book b WHERE b.publisher = :publisher AND b.yearPublished = 2024")
    List<BookPublisherDTO> findByPublisherAnd2024(@Param("publisher") String publisher);

    //пошук за роком випуску
    List<Book> findByYearPublished(Integer yearPublished);

    //пошук за жанром автором роком
    List<Book> findByGenreAndAuthorAndYearPublished(String genre, String author, Integer yearPublished);

    //пошук за кількістю сторінок
    List<BookSearchDTO> findBooksByPages(Integer pages);

    //бестселери  назва автор жанр
    @Query("SELECT new org.example.spring.dto.BookBestsellerDTO(b.title, b.author, b.genre) " +
            "FROM Book b WHERE b.bestseller = true")
    List<BookBestsellerDTO> findAllBestsellers();

    //пошук слова в описі книги
    List<Book> findByDescriptionContainingIgnoreCase(String keyword);
}