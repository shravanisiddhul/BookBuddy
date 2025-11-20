package com.BookRecommandationSystem.bookrecommendation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Rating {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long bookId;
	private Long userId;
	private int rating;
	public Rating() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Rating(Long id, Long bookId, Long userId, int rating) {
		super();
		this.id = id;
		this.bookId = bookId;
		this.userId = userId;
		this.rating = rating;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getBookId() {
		return bookId;
	}
	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public int getRating() {
		return rating;
	}
	public void setRating(int rating) {
		this.rating = rating;
	}
	@Override
	public String toString() {
		return "Rating [id=" + id + ", bookId=" + bookId + ", userId=" + userId + ", rating=" + rating + "]";
	}
	
	
}
