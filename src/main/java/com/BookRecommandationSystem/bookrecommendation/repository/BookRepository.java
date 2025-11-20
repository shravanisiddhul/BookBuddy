package com.BookRecommandationSystem.bookrecommendation.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BookRecommandationSystem.bookrecommendation.entity.Book;

/* What is a Repository?
A Repository is the data access layer of your project.
It allows you to save, update, delete, or search books in the database.
We don’t write SQL queries — Spring Boot + JPA creates them automatically from method names */

@Repository
public interface BookRepository  extends JpaRepository<Book, Integer>{

	// Search by title or author
	Page<Book> findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(String title, String author, Pageable pageable);

	// Filter by genre
	Page<Book> findByGenreIgnoreCase(String genre, Pageable pageable);

	// Filter by genre AND (title or author)
	Page<Book> findByGenreIgnoreCaseAndTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
	    String genre, String title, String author, Pageable pageable);

}
