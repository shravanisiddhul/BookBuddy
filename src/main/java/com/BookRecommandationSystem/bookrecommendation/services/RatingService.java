package com.BookRecommandationSystem.bookrecommendation.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.BookRecommandationSystem.bookrecommendation.entity.Rating;
import com.BookRecommandationSystem.bookrecommendation.repository.RatingRepository;

@Service
public class RatingService {

	private RatingRepository ratingRepository;
	
	@Autowired
	public RatingService(RatingRepository ratingRepository)
	{
		this.ratingRepository = ratingRepository;
	}
	
	public Rating saveRating(Rating rating)
	{
		return ratingRepository.save(rating);
	}

	public List<Rating> getAllRatings(){
		return ratingRepository.findAll();
	}
	
	public List<Rating> getRatingsByBookId(Long bookId)
	{
		return ratingRepository.findByBookId(bookId);
	}
	
	public List<Rating> getRatingsByUserId(Long userId)
	{
		return ratingRepository.findByUserId(userId);
	}
	
	
}
