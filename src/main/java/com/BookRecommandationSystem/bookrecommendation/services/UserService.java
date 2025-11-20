package com.BookRecommandationSystem.bookrecommendation.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BookRecommandationSystem.bookrecommendation.entity.Book;
import com.BookRecommandationSystem.bookrecommendation.entity.User;
import com.BookRecommandationSystem.bookrecommendation.repository.BookRepository;
import com.BookRecommandationSystem.bookrecommendation.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	public UserRepository userRepository;
	
	@Autowired
	private BookRepository bookRepository;
	
	
	
	public List<User> getAllUsers(){
		return userRepository.findAll();
	}
	
	public User getUserById(int id) {
		return userRepository.findById(id).orElse(null);
	}
	
	public User saveUser(User user)
	{
		return userRepository.save(user);
	}
	
	public User getUserByEmail(String email) {
	    return userRepository.findByEmail(email).orElse(null);
	}


	 public void addBookToUser(int userId, int bookId) {
	        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
	        Book book = bookRepository.findById(bookId).orElseThrow(() -> new RuntimeException("Book not found"));

	        user.getSavedBooks().add(book);
	        userRepository.save(user);
	    }
}
