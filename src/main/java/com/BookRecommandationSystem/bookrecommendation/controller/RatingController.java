package com.BookRecommandationSystem.bookrecommendation.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.BookRecommandationSystem.bookrecommendation.entity.Rating;
import com.BookRecommandationSystem.bookrecommendation.services.RatingService;

@RestController
@RequestMapping("/ratings")
public class RatingController {

	private RatingService ratingService;
	
	public RatingController(RatingService ratingService)
	{
		this.ratingService = ratingService;
	}
	
	@GetMapping
	public List<Rating> getAllRating(){
		return ratingService.getAllRatings();
	}
	
	@PostMapping
	public Rating createRating(@RequestBody Rating rating) {
	    return ratingService.saveRating(rating);
	}
	
	@GetMapping("/book/{bookId}")
	public List<Rating> getAllRatingsByBookId(@PathVariable Long bookId)
	{
		return ratingService.getRatingsByBookId(bookId);
	}
	
	@GetMapping("/user/{userId}")
	public List<Rating> getAllRatingsByUserId(@PathVariable Long userId)
	{
		return ratingService.getRatingsByUserId(userId);
	}
}
