package org.example.spring.model;
import jakarta.persistence.*;

@Entity
@Table(name = "books")
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private Integer yearPublished;
    private String publisher;
    private String genre;
    private Integer pages;
    private String description;
    private Integer circulation;
    private Boolean bestseller;

    public Book() {
        this.title = "Невідома назва";
        this.author = "Невідомий автор";
        this.yearPublished = 0;
        this.publisher = "Невідоме видавництво";
        this.genre = "Невизначений";
        this.pages = 0;
        this.description = "";
        this.circulation = 0;
        this.bestseller = false;
    }

    public Book(Long id, String title, String author, Integer yearPublished,
                String publisher, String genre, Integer pages,
                String description, Integer circulation, Boolean bestseller) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.yearPublished = yearPublished;
        this.publisher = publisher;
        this.genre = genre;
        this.pages = pages;
        this.description = description;
        this.circulation = circulation;
        this.bestseller = bestseller;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public Integer getYearPublished() { return yearPublished; }
    public void setYearPublished(Integer yearPublished) { this.yearPublished = yearPublished; }

    public String getPublisher() { return publisher; }
    public void setPublisher(String publisher) { this.publisher = publisher; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public Integer getPages() { return pages; }
    public void setPages(Integer pages) { this.pages = pages; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Integer getCirculation() { return circulation; }
    public void setCirculation(Integer circulation) { this.circulation = circulation; }

    public Boolean getBestseller() { return bestseller; }
    public void setBestseller(Boolean bestseller) { this.bestseller = bestseller; }
}
