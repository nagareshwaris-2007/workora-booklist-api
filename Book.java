// Book.java: one book, and one row of the book table. (Done.)
//
// @Entity tells JPA (Hibernate, which Spring Data JPA brings) to keep Book objects in a table of their own,
// called book. When the app starts, Spring Boot makes that table from these fields, in the H2 database.

package com.example.booklist;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Book {
    @Id                                                   // the row's own number
    @GeneratedValue(strategy = GenerationType.IDENTITY)   // which the database gives each new row
    private Long id;

    @Column(nullable = false, length = 200)               // NOT NULL, and at most 200 characters
    private String title;

    @Column(nullable = false, length = 120)
    private String author;

    @Column(nullable = false)
    private Integer publishedYear;

    @Column(nullable = false, length = 60)
    private String genre;

    // For JPA, which makes an empty Book and then fills in its fields from a row.
    protected Book() {
    }

    public Book(String title, String author, Integer publishedYear, String genre) {
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.genre = genre;
    }

    // Takes the title, author, year and genre of other. The id stays: it is still the same row.
    public void copyFrom(Book other) {
        this.title = other.title;
        this.author = other.author;
        this.publishedYear = other.publishedYear;
        this.genre = other.genre;
    }

    // Spring makes the JSON for a book from these getters: id, title, author, publishedYear and genre.
    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public Integer getPublishedYear() {
        return publishedYear;
    }

    public String getGenre() {
        return genre;
    }
}
