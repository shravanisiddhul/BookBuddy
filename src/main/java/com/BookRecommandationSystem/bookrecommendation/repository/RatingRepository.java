package com.BookRecommandationSystem.bookrecommendation.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.BookRecommandationSystem.bookrecommendation.entity.Rating;

@Repository
public interface RatingRepository extends JpaRepository<Rating, Long>{

	 List<Rating> findByBookId(Long bookId); 
	 List<Rating> findByUserId(Long userId); 
	 List<Rating> findByUserIdAndRatingGreaterThanEqual(Long userId, int rating);
}
