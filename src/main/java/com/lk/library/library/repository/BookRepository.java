package com.lk.library.library.repository;

import com.lk.library.library.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<Book,Long> {

    // Custom query methods
    List<Book> findByAuthor(String author);

    List<Book> findByPublicationYear(Integer year);

    List<Book> findByTitleContainingIgnoreCase(String title);

    Optional<Book> findByTitleAndAuthor(String title, String author);
}
