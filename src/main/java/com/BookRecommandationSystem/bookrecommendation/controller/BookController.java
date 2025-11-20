package com.BookRecommandationSystem.bookrecommendation.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.BookRecommandationSystem.bookrecommendation.entity.Book;
import com.BookRecommandationSystem.bookrecommendation.services.BookService;

@RestController
@RequestMapping("/books")
public class BookController {

	@Autowired
	private BookService bookService;
	
	
	@GetMapping
	public Page<Book> getBooks(
	    @RequestParam(defaultValue = "0") int page,
	    @RequestParam(defaultValue = "10") int size,
	    @RequestParam(defaultValue = "title") String sortBy,
	    @RequestParam(defaultValue = "asc") String direction,
	    @RequestParam(required = false) String genre,
	    @RequestParam(required = false) String search
	) {
	    return bookService.getBooks(page, size, genre, search, sortBy, direction);
	}

	
	@PostMapping
	public Book createBook(@RequestBody Book book)
	{
		return bookService.saveBook(book);
	}
	
	@GetMapping("/{id}")
	public Book getBookById(@PathVariable int id)
	{
		return bookService.getBookById(id);
	}
}

