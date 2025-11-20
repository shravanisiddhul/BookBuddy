package com.BookRecommandationSystem.bookrecommendation.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.BookRecommandationSystem.bookrecommendation.entity.Book;
import com.BookRecommandationSystem.bookrecommendation.services.RecommendationService;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

	@Autowired
	private RecommendationService recommendationService;
	
	@GetMapping
	public List<Book> getRecommendations(@RequestParam Long userId){
		return recommendationService.getRecommendationsForUser(userId);
	}
	
}
