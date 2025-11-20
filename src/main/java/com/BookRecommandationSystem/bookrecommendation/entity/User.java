package com.BookRecommandationSystem.bookrecommendation.entity;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;

@Entity
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String name;
	private String email;
	private String password;
	private String favGenre;
	private String avatar;
	
	@ManyToMany
	@JoinTable(
	    name = "user_saved_books",
	    joinColumns = @JoinColumn(name = "saved_by_users_id"),
	    inverseJoinColumns = @JoinColumn(name = "saved_books_id")
	)
//	@JsonIgnore
	private List<Book> savedBooks;


	public User() {
		super();
		// TODO Auto-generated constructor stub
	}

	


	public User(int id, String name, String email, String password, String favGenre, String avatar,
			List<Book> savedBooks) {
		super();
		this.id = id;
		this.name = name;
		this.email = email;
		this.password = password;
		this.favGenre = favGenre;
		this.savedBooks = savedBooks;
		this.avatar = avatar;
	}




	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}



	public List<Book> getSavedBooks() {
		return savedBooks;
	}



	public void setSavedBooks(List<Book> savedBooks) {
		this.savedBooks = savedBooks;
	}



	public String getFavGenre() {
		return favGenre;
	}



	public void setFavGenre(String favGenre) {
		this.favGenre = favGenre;
	}



	public String getAvatar() {
		return avatar;
	}




	public void setAvatar(String avatar) {
		this.avatar = avatar;
	}




	@Override
	public String toString() {
		return "User [id=" + id + ", name=" + name + ", email=" + email + ", password=" + password + ", favGenre="
				+ favGenre + ", avatar=" + avatar + ", savedBooks=" + savedBooks + "]";
	}


}

