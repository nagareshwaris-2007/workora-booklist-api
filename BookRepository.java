// BookRepository.java: the database work for books. There is no class to write: when the app starts, Spring
// Data makes one that implements this interface. findAll, findById, save, existsById, deleteById and the rest
// come from JpaRepository, for Book objects whose id is a Long.

package com.example.booklist;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAuthorContainingIgnoreCase(String author, Sort sort);
}
