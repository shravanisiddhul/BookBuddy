package com.BookRecommandationSystem.bookrecommendation.entity;


import java.util.List;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Book {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String title;
	private String author;
	private String genre;
	private double averageRating;
	private String isbn;
	
	@Column(length = 1000)
	private String bookLink;
	
	@ManyToMany(mappedBy = "savedBooks")
	@JsonBackReference
	private List<User> savedByUsers;


	

	public Book() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	public Book(int id, String title, String author, String genre, double averageRating, String isbn, String bookLink,
			List<User> savedByUsers) {
		super();
		this.id = id;
		this.title = title;
		this.author = author;
		this.genre = genre;
		this.averageRating = averageRating;
		this.isbn = isbn;
		this.bookLink = bookLink;
		this.savedByUsers = savedByUsers;
	}


	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public double getAverageRating() {
		return averageRating;
	}
	public void setAverageRating(double averageRating) {
		this.averageRating = averageRating;
	}

	public String getBookLink() {
		return bookLink;
	}
	public void setBookLink(String bookLink) {
		this.bookLink = bookLink;
	}
	public String getIsbn() {
		return isbn;
	}
	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}
	
	
	public List<User> getSavedByUsers() {
		return savedByUsers;
	}


	public void setSavedByUsers(List<User> savedByUsers) {
		this.savedByUsers = savedByUsers;
	}


	@Override
	public String toString() {
		return "Book [id=" + id + ", title=" + title + ", author=" + author + ", genre=" + genre + ", averageRating="
				+ averageRating + ", isbn=" + isbn + ", bookLink=" + bookLink + ", savedByUsers=" + savedByUsers + "]";
	}


	
	
	
	
}
