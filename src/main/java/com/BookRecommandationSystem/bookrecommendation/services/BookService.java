package com.BookRecommandationSystem.bookrecommendation.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
// used for pagination, sorting, and handling page-related queries in data repositories.
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.BookRecommandationSystem.bookrecommendation.entity.Book;
import com.BookRecommandationSystem.bookrecommendation.repository.BookRepository;

@Service
public class BookService {

	
	private BookRepository bookRepository;
	
	 @Autowired
	 public BookService(BookRepository bookRepository) {
	     this.bookRepository = bookRepository;
	 }
	
	 //Fetch all books
	public List<Book> getAllBooks(){
		return bookRepository.findAll();
	}
	
	//Fetch a book by id
	public Book getBookById(int id)
	{
		return bookRepository.findById(id).orElse(null);
	}
	
	//save a new or existing book
	public Book saveBook(Book book) {
		return bookRepository.save(book);
	}

	// Fetch books with Pagination, filteration, and sorting
	public Page<Book> getBooks(int page, int size, String genre, String search, String sortBy, String direction) {
	    Pageable pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.fromString(direction), sortBy));

	    boolean hasGenre = genre != null && !genre.trim().isEmpty();
	    boolean hasSearch = search != null && !search.trim().isEmpty();

	    if (hasGenre && hasSearch) {
	        return bookRepository.findByGenreIgnoreCaseAndTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
	            genre.trim(), search.trim(), search.trim(), pageable);
	    } else if (hasGenre) {
	        return bookRepository.findByGenreIgnoreCase(genre.trim(), pageable);
	    } else if (hasSearch) {
	        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(
	            search.trim(), search.trim(), pageable);
	    } else {
	        return bookRepository.findAll(pageable);
	    }
	}







}


