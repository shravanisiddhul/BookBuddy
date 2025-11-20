package com.BookRecommandationSystem.bookrecommendation.services;

import com.BookRecommandationSystem.bookrecommendation.entity.Book;
import com.BookRecommandationSystem.bookrecommendation.entity.Rating;
import com.BookRecommandationSystem.bookrecommendation.repository.BookRepository;
import com.BookRecommandationSystem.bookrecommendation.repository.RatingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class RecommendationService {

    @Autowired
    private RatingRepository ratingRepository;

    @Autowired
    private BookRepository bookRepository;

    public List<Book> getRecommendationsForUser(Long userId) {
        // 1. Get all books rated 4 or 5 by the user
        List<Rating> userRatings = ratingRepository.findByUserIdAndRatingGreaterThanEqual(userId, 4);

        if (!userRatings.isEmpty()) {
            // Return books the user rated highly
        	List<Integer> bookIds = userRatings.stream()
        	        .map(rating -> rating.getBookId().intValue()) // convert Long to Integer
        	        .collect(Collectors.toList());

        	return bookRepository.findAllById(bookIds);
        }

        // 2. If no ratings, return top 5 highest-rated books overall
        return bookRepository.findAll().stream()
                .sorted((b1, b2) -> Double.compare(b2.getAverageRating(), b1.getAverageRating()))
                .limit(5)
                .collect(Collectors.toList());
    }
}
